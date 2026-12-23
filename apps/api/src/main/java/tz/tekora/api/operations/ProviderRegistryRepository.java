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
 * Provider registry repository for internal operations provider metadata.
 * Tenant-scoped via organization_id. No credentials or live provider integrations stored.
 */
@Repository
public class ProviderRegistryRepository {

    private final JdbcTemplate jdbc;

    public ProviderRegistryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public Provider createProvider(ProviderInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO provider_registry (id, organization_id, provider_name, provider_type, " +
                        "status, region, contact_email, notes, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.providerName(), input.providerType(),
                input.status(), input.region(), input.contactEmail(), input.notes());
        return findProvider(id);
    }

    public Provider findProvider(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, provider_name, provider_type, status, " +
                            "region, contact_email, notes, created_at, updated_at " +
                            "FROM provider_registry WHERE id = ?",
                    providerRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int updateProviderStatus(UUID id, String status) {
        return jdbc.update(
                "UPDATE provider_registry SET status = ?, updated_at = now() WHERE id = ?",
                status, id);
    }

    public java.util.List<Provider> findProvidersByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, provider_name, provider_type, status, " +
                        "region, contact_email, notes, created_at, updated_at " +
                        "FROM provider_registry WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY id LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), providerRowMapper, params.toArray());
    }

    private static final RowMapper<Provider> providerRowMapper = (rs, rowNum) -> new Provider(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("provider_name"),
            rs.getString("provider_type"),
            rs.getString("status"),
            rs.getString("region"),
            rs.getString("contact_email"),
            rs.getString("notes"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    public record Provider(UUID id, UUID organizationId, String providerName,
                           String providerType, String status, String region,
                           String contactEmail, String notes,
                           java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record ProviderInput(
            @NotNull UUID organizationId,
            @NotBlank String providerName,
            @NotBlank String providerType,
            @NotBlank String status,
            String region,
            String contactEmail,
            String notes) {}
}
