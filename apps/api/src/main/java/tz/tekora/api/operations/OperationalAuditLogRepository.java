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
 * Operational audit log repository for append-only audit records of internal operations.
 * Tenant-scoped via organization_id. Append-only: no update or delete operations.
 */
@Repository
public class OperationalAuditLogRepository {

    private final JdbcTemplate jdbc;

    public OperationalAuditLogRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public AuditLogEntry createEntry(AuditLogEntryInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO operational_audit_log (id, organization_id, actor_id, actor_role, " +
                        "action, target_type, target_id, details, ip_address, created_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, now())",
                id, input.organizationId(), input.actorId(), input.actorRole(),
                input.action(), input.targetType(), input.targetId(), input.details(),
                input.ipAddress());
        return findEntry(id);
    }

    public AuditLogEntry findEntry(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, actor_id, actor_role, action, " +
                            "target_type, target_id, details, ip_address, created_at " +
                            "FROM operational_audit_log WHERE id = ?",
                    auditLogRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    public java.util.List<AuditLogEntry> findEntriesByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, actor_id, actor_role, action, " +
                        "target_type, target_id, details, ip_address, created_at " +
                        "FROM operational_audit_log WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY created_at DESC, id DESC LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), auditLogRowMapper, params.toArray());
    }

    private static final RowMapper<AuditLogEntry> auditLogRowMapper = (rs, rowNum) -> new AuditLogEntry(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("actor_id"),
            rs.getString("actor_role"),
            rs.getString("action"),
            rs.getString("target_type"),
            rs.getString("target_id"),
            rs.getString("details"),
            rs.getString("ip_address"),
            rs.getTimestamp("created_at").toInstant()
    );

    public record AuditLogEntry(UUID id, UUID organizationId, String actorId,
                                String actorRole, String action, String targetType,
                                String targetId, String details, String ipAddress,
                                java.time.Instant createdAt) {}

    public record AuditLogEntryInput(
            @NotNull UUID organizationId,
            @NotBlank String actorId,
            String actorRole,
            @NotBlank String action,
            @NotBlank String targetType,
            String targetId,
            String details,
            String ipAddress) {}
}
