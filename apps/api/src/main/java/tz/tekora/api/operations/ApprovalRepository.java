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
 * Approval request repository for internal operations approval workflows.
 * Tenant-scoped via organization_id. No live provider credentials stored.
 */
@Repository
public class ApprovalRepository {

    private final JdbcTemplate jdbc;

    public ApprovalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public ApprovalRequest createRequest(ApprovalRequestInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO approval_request (id, organization_id, requester_id, approver_id, " +
                        "request_type, title, description, status, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.requesterId(), input.approverId(),
                input.requestType(), input.title(), input.description(), input.status());
        return findRequest(id);
    }

    public ApprovalRequest findRequest(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, requester_id, approver_id, request_type, " +
                            "title, description, status, decision_reason, decided_at, created_at, updated_at " +
                            "FROM approval_request WHERE id = ?",
                    approvalRequestRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int decideRequest(UUID id, String approverId, String status, String reason) {
        return jdbc.update(
                "UPDATE approval_request SET approver_id = ?, status = ?, decision_reason = ?, " +
                        "decided_at = now(), updated_at = now() WHERE id = ? AND status = 'pending'",
                approverId, status, reason, id);
    }

    public java.util.List<ApprovalRequest> findRequestsByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, requester_id, approver_id, request_type, " +
                        "title, description, status, decision_reason, decided_at, created_at, updated_at " +
                        "FROM approval_request WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY id LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), approvalRequestRowMapper, params.toArray());
    }

    private static final RowMapper<ApprovalRequest> approvalRequestRowMapper = (rs, rowNum) -> new ApprovalRequest(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("requester_id"),
            rs.getString("approver_id"),
            rs.getString("request_type"),
            rs.getString("title"),
            rs.getString("description"),
            rs.getString("status"),
            rs.getString("decision_reason"),
            rs.getTimestamp("decided_at") != null ? rs.getTimestamp("decided_at").toInstant() : null,
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    public record ApprovalRequest(UUID id, UUID organizationId, String requesterId,
                                  String approverId, String requestType, String title,
                                  String description, String status, String decisionReason,
                                  java.time.Instant decidedAt,
                                  java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record ApprovalRequestInput(
            @NotNull UUID organizationId,
            @NotBlank String requesterId,
            String approverId,
            @NotBlank String requestType,
            @NotBlank String title,
            String description,
            String status) {}
}
