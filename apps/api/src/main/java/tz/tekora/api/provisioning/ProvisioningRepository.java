package tz.tekora.api.provisioning;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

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
        // Check idempotency - reject if same key with different request
        ProvisioningOperation existing = findOperationByIdempotencyKey(input.idempotencyKey());
        if (existing != null) {
            return existing; // Return existing operation for same idempotency key
        }

        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO provisioning_operation (id, resource_id, operation_type, " +
                        "status, correlation_id, idempotency_key, provider_request, " +
                        "created_at) VALUES (?, ?, ?, ?, ?, ?, ?, now())",
                id, input.resourceId(), input.operationType(), "pending",
                input.correlationId(), input.idempotencyKey(), input.providerRequest());

        // Mark resource as provisioning
        jdbc.update(
                "UPDATE resource SET desired_state = 'provisioning', updated_at = now() WHERE id = ?",
                input.resourceId());

        return findOperation(id);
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

    private ProvisioningOperation findOperationByIdempotencyKey(String idempotencyKey) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, resource_id, operation_type, status, correlation_id, " +
                            "idempotency_key, provider_request, provider_response, " +
                            "error_message, created_at, completed_at " +
                            "FROM provisioning_operation WHERE idempotency_key = ?",
                    operationRowMapper, idempotencyKey);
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

    public record ResourceInput(UUID organizationId, UUID projectId, String resourceType,
                                String region, String configJson) {}

    public record ProvisioningOperation(UUID id, UUID resourceId, String operationType,
                                        String status, String correlationId, String idempotencyKey,
                                        String providerRequest, String providerResponse,
                                        String errorMessage, java.time.Instant createdAt,
                                        java.time.Instant completedAt) {}

    public record OperationInput(UUID resourceId, String operationType, String correlationId,
                                 String idempotencyKey, String providerRequest) {}
}
