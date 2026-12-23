package tz.tekora.api.operations;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Provider capability repository for tracking capabilities offered by registered providers.
 * Tenant-scoped via provider's organization_id. No credentials or live integrations stored.
 */
@Repository
public class ProviderCapabilityRepository {

    private final JdbcTemplate jdbc;

    public ProviderCapabilityRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public ProviderCapability createCapability(ProviderCapabilityInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO provider_capability (id, provider_id, capability_name, capability_type, " +
                        "supported, region, notes, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.providerId(), input.capabilityName(), input.capabilityType(),
                input.supported(), input.region(), input.notes());
        return findCapability(id);
    }

    public ProviderCapability findCapability(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, provider_id, capability_name, capability_type, supported, " +
                            "region, notes, created_at, updated_at " +
                            "FROM provider_capability WHERE id = ?",
                    capabilityRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int updateCapability(UUID id, Boolean supported, String notes) {
        return jdbc.update(
                "UPDATE provider_capability SET supported = ?, notes = ?, updated_at = now() WHERE id = ?",
                supported, notes, id);
    }

    public java.util.List<ProviderCapability> findCapabilitiesByProvider(UUID providerId) {
        return jdbc.query(
                "SELECT id, provider_id, capability_name, capability_type, supported, " +
                        "region, notes, created_at, updated_at " +
                        "FROM provider_capability WHERE provider_id = ? ORDER BY capability_name",
                capabilityRowMapper, providerId);
    }

    private static final RowMapper<ProviderCapability> capabilityRowMapper = (rs, rowNum) -> new ProviderCapability(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("provider_id")),
            rs.getString("capability_name"),
            rs.getString("capability_type"),
            rs.getBoolean("supported"),
            rs.getString("region"),
            rs.getString("notes"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    public record ProviderCapability(UUID id, UUID providerId, String capabilityName,
                                     String capabilityType, Boolean supported, String region,
                                     String notes,
                                     java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record ProviderCapabilityInput(
            @NotNull UUID providerId,
            @NotBlank String capabilityName,
            @NotBlank String capabilityType,
            Boolean supported,
            String region,
            String notes) {}
}
