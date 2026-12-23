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
 * Operation queue repository for internal operations work items.
 * Tenant-scoped via organization_id. No live provider credentials stored.
 */
@Repository
public class OperationQueueRepository {

    private final JdbcTemplate jdbc;

    public OperationQueueRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public QueueItem createItem(QueueItemInput input) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO operation_queue (id, organization_id, queue_type, priority, status, " +
                        "title, description, resource_id, correlation_id, assigned_to, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.queueType(), input.priority(), input.status(),
                input.title(), input.description(), input.resourceId(), input.correlationId(),
                input.assignedTo());
        return findItem(id);
    }

    public QueueItem findItem(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, queue_type, priority, status, title, description, " +
                            "resource_id, correlation_id, assigned_to, created_at, updated_at, completed_at " +
                            "FROM operation_queue WHERE id = ?",
                    queueItemRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int updateItemStatus(UUID id, String status) {
        return jdbc.update(
                "UPDATE operation_queue SET status = ?, updated_at = now() WHERE id = ?",
                status, id);
    }

    @Transactional
    public int assignItem(UUID id, String assignedTo) {
        return jdbc.update(
                "UPDATE operation_queue SET assigned_to = ?, updated_at = now() WHERE id = ?",
                assignedTo, id);
    }

    @Transactional
    public int completeItem(UUID id) {
        return jdbc.update(
                "UPDATE operation_queue SET status = 'completed', completed_at = now(), updated_at = now() WHERE id = ?",
                id);
    }

    public java.util.List<QueueItem> findItemsByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, queue_type, priority, status, title, description, " +
                        "resource_id, correlation_id, assigned_to, created_at, updated_at, completed_at " +
                        "FROM operation_queue WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY id LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), queueItemRowMapper, params.toArray());
    }

    private static final RowMapper<QueueItem> queueItemRowMapper = (rs, rowNum) -> new QueueItem(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("queue_type"),
            rs.getString("priority"),
            rs.getString("status"),
            rs.getString("title"),
            rs.getString("description"),
            rs.getString("resource_id") != null ? UUID.fromString(rs.getString("resource_id")) : null,
            rs.getString("correlation_id"),
            rs.getString("assigned_to"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant(),
            rs.getTimestamp("completed_at") != null ? rs.getTimestamp("completed_at").toInstant() : null
    );

    public record QueueItem(UUID id, UUID organizationId, String queueType, String priority,
                            String status, String title, String description, UUID resourceId,
                            String correlationId, String assignedTo,
                            java.time.Instant createdAt, java.time.Instant updatedAt,
                            java.time.Instant completedAt) {}

    public record QueueItemInput(
            @NotNull UUID organizationId,
            @NotBlank String queueType,
            @NotBlank String priority,
            @NotBlank String status,
            @NotBlank String title,
            String description,
            UUID resourceId,
            String correlationId,
            String assignedTo) {}
}
