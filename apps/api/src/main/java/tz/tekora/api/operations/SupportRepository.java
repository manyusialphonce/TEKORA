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
 * Support case repository for internal operations support tickets.
 * Tenant-scoped via organization_id. No live provider credentials stored.
 */
@Repository
public class SupportRepository {

    private final JdbcTemplate jdbc;

    public SupportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public SupportCase createCase(SupportCaseInput input) {
        UUID id = UUID.randomUUID();
        String caseNumber = "TCK-" + id.toString().substring(0, 8).toUpperCase();
        jdbc.update(
                "INSERT INTO support_case (id, organization_id, case_number, subject, description, " +
                        "priority, status, category, assigned_to, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), caseNumber, input.subject(), input.description(),
                input.priority(), input.status(), input.category(), input.assignedTo());
        return findCase(id);
    }

    public SupportCase findCase(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, case_number, subject, description, priority, " +
                            "status, category, assigned_to, created_at, updated_at, resolved_at " +
                            "FROM support_case WHERE id = ?",
                    supportCaseRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int updateCaseStatus(UUID id, String status) {
        String resolvedAt = "resolved".equals(status) || "closed".equals(status) ? ", resolved_at = now()" : "";
        return jdbc.update(
                "UPDATE support_case SET status = ?, updated_at = now()" + resolvedAt + " WHERE id = ?",
                status, id);
    }

    @Transactional
    public int assignCase(UUID id, String assignedTo) {
        return jdbc.update(
                "UPDATE support_case SET assigned_to = ?, updated_at = now() WHERE id = ?",
                assignedTo, id);
    }

    public java.util.List<SupportCase> findCasesByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, case_number, subject, description, priority, " +
                        "status, category, assigned_to, created_at, updated_at, resolved_at " +
                        "FROM support_case WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY id LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), supportCaseRowMapper, params.toArray());
    }

    private static final RowMapper<SupportCase> supportCaseRowMapper = (rs, rowNum) -> new SupportCase(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("case_number"),
            rs.getString("subject"),
            rs.getString("description"),
            rs.getString("priority"),
            rs.getString("status"),
            rs.getString("category"),
            rs.getString("assigned_to"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant(),
            rs.getTimestamp("resolved_at") != null ? rs.getTimestamp("resolved_at").toInstant() : null
    );

    public record SupportCase(UUID id, UUID organizationId, String caseNumber,
                              String subject, String description, String priority,
                              String status, String category, String assignedTo,
                              java.time.Instant createdAt, java.time.Instant updatedAt,
                              java.time.Instant resolvedAt) {}

    public record SupportCaseInput(
            @NotNull UUID organizationId,
            @NotBlank String subject,
            String description,
            @NotBlank String priority,
            @NotBlank String status,
            String category,
            String assignedTo) {}
}
