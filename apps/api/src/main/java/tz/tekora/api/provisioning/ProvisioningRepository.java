package tz.tekora.api.provisioning;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.UUID;

/**
 * Provisioning operation repository.
 * Desired/observed resource state, idempotent operations, UNKNOWN state handling.
 * No live external provider execution.
 */
@Repository
public class ProvisioningRepository {

    private final JdbcTemplate jdbc;

    public ProvisioningRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public Resource createResource(ResourceInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO resource (id, organization_id, project_id, resource_type, " +
                        "desired_state, observed_state, region, config_json, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.projectId(), input.resourceType(),
                "pending", "pending", input.region(), input.configJson());
        return findResource(id);
    }

    public Resource findResource(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, project_id, resource_type, provider_ref, " +
                            "desired_state, observed_state, region, config_json, created_at, updated_at " +
                            "FROM resource WHERE id = ?",
                    resourceRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public ProvisioningOperation createOperation(OperationInput input) {
        // Idempotency is scoped to (resource_id, idempotency_key): the same key
        // may be reused on a different resource or for a different operation type.
        // First check for an existing operation on this resource with this key.
        ProvisioningOperation existing = findOperationByIdempotencyKey(input.resourceId(), input.idempotencyKey());
        if (existing != null) {
            String existingPayload = canonicalizePayload(existing.providerRequest());
            String newPayload = canonicalizePayload(input.providerRequest());
            if (existingPayload.equals(newPayload)) {
                // Same key, same payload: return the existing operation (idempotent replay).
                return existing;
            }
            // Same key, different payload: reject to prevent conflicting provisioning.
            throw new IllegalStateException(
                    "Idempotency key '" + input.idempotencyKey() + "' already used on resource "
                            + input.resourceId() + " with a different request payload");
        }

        UUID id = UUID.randomUUID();
        try {
            jdbc.update(
                    "INSERT INTO provisioning_operation (id, resource_id, operation_type, " +
                            "status, correlation_id, idempotency_key, provider_request, " +
                            "created_at) VALUES (?, ?, ?, ?, ?, ?, ?, now())",
                    id, input.resourceId(), input.operationType(), "pending",
                    input.correlationId(), input.idempotencyKey(), input.providerRequest());
        } catch (org.springframework.dao.DuplicateKeyException e) {
            // Concurrent insert: another transaction committed the same (resource_id, idempotency_key) first.
            // NOTE: After a unique-constraint violation in PostgreSQL, the current transaction is aborted.
            // We cannot query within this transaction. Surface the conflict so the caller can retry
            // in a fresh transaction, which will find the existing operation via the idempotency read path.
            throw new IllegalStateException(
                    "Concurrent provisioning operation for resource " + input.resourceId()
                            + " with idempotency key '" + input.idempotencyKey() + "'", e);
        }

        // Mark resource as provisioning
        jdbc.update(
                "UPDATE resource SET desired_state = 'provisioning', updated_at = now() WHERE id = ?",
                input.resourceId());

        return findOperation(id);
    }

    /**
     * Canonicalizes a provider request payload for idempotency comparison.
     * Trims whitespace and normalizes line endings so that semantically identical
     * requests produce the same canonical form.
     */
    private String canonicalizePayload(String payload) {
        if (payload == null) {
            return null;
        }
        return payload.trim().replaceAll("\\r\\n|\\r", "\\n");
    }

    @Transactional
    public int updateOperationStatus(UUID operationId, String status, String providerResponse, String errorMessage) {
        return jdbc.update(
                "UPDATE provisioning_operation SET status = ?, provider_response = ?, " +
                        "error_message = ?, completed_at = now() WHERE id = ?",
                status, providerResponse, errorMessage, operationId);
    }

    @Transactional
    public int updateResourceObservedState(UUID resourceId, String observedState) {
        return jdbc.update(
                "UPDATE resource SET observed_state = ?, updated_at = now() WHERE id = ?",
                observedState, resourceId);
    }

    public ProvisioningOperation findOperation(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, resource_id, operation_type, status, correlation_id, " +
                            "idempotency_key, provider_request, provider_response, " +
                            "error_message, created_at, completed_at " +
                            "FROM provisioning_operation WHERE id = ?",
                    operationRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    private ProvisioningOperation findOperationByIdempotencyKey(UUID resourceId, String idempotencyKey) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, resource_id, operation_type, status, correlation_id, " +
                            "idempotency_key, provider_request, provider_response, " +
                            "error_message, created_at, completed_at " +
                            "FROM provisioning_operation WHERE resource_id = ? AND idempotency_key = ?",
                    operationRowMapper, resourceId, idempotencyKey);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    // --- RowMappers ---

    private static final RowMapper<Resource> resourceRowMapper = (rs, rowNum) -> new Resource(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            UUID.fromString(rs.getString("project_id")),
            rs.getString("resource_type"),
            rs.getString("provider_ref"),
            rs.getString("desired_state"),
            rs.getString("observed_state"),
            rs.getString("region"),
            rs.getString("config_json"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    private static final RowMapper<ProvisioningOperation> operationRowMapper = (rs, rowNum) -> new ProvisioningOperation(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("resource_id")),
            rs.getString("operation_type"),
            rs.getString("status"),
            rs.getString("correlation_id"),
            rs.getString("idempotency_key"),
            rs.getString("provider_request"),
            rs.getString("provider_response"),
            rs.getString("error_message"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("completed_at") != null ? rs.getTimestamp("completed_at").toInstant() : null
    );

    // --- Domain objects ---

    public record Resource(UUID id, UUID organizationId, UUID projectId, String resourceType,
                           String providerRef, String desiredState, String observedState,
                           String region, String configJson,
                           java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record ResourceInput(
            @NotNull UUID organizationId,
            @NotNull UUID projectId,
            @NotBlank String resourceType,
            @NotBlank String region,
            @NotBlank String configJson) {}

    public record ProvisioningOperation(UUID id, UUID resourceId, String operationType,
                                        String status, String correlationId, String idempotencyKey,
                                        String providerRequest, String providerResponse,
                                        String errorMessage, java.time.Instant createdAt,
                                        java.time.Instant completedAt) {}

    public record OperationInput(
            @NotNull UUID resourceId,
            @NotBlank String operationType,
            @NotBlank String correlationId,
            @NotBlank String idempotencyKey,
            @NotBlank String providerRequest) {}
}
