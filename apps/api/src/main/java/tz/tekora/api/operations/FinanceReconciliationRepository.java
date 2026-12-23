package tz.tekora.api.operations;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Finance reconciliation repository for reconciling billing against expected amounts.
 * Tenant-scoped via organization_id. No payment processing or control numbers stored.
 */
@Repository
public class FinanceReconciliationRepository {

    private final JdbcTemplate jdbc;

    public FinanceReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public FinanceReconciliation createReconciliation(FinanceReconciliationInput input) {
        UUID id = UUID.randomUUID();
        BigDecimal expected = new BigDecimal(input.expectedAmount());
        BigDecimal actual = new BigDecimal(input.actualAmount());
        BigDecimal difference = expected.subtract(actual);
        jdbc.update(
                "INSERT INTO finance_reconciliation (id, organization_id, invoice_id, " +
                        "period_start, period_end, expected_amount, actual_amount, difference, " +
                        "currency, status, notes, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.invoiceId(), input.periodStart(),
                input.periodEnd(), input.expectedAmount(), input.actualAmount(),
                difference.toString(), input.currency(), input.status(), input.notes());
        return findReconciliation(id);
    }

    public FinanceReconciliation findReconciliation(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, invoice_id, period_start, period_end, " +
                            "expected_amount, actual_amount, difference, currency, status, " +
                            "notes, created_at, updated_at " +
                            "FROM finance_reconciliation WHERE id = ?",
                    reconciliationRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int updateReconciliationStatus(UUID id, String status) {
        return jdbc.update(
                "UPDATE finance_reconciliation SET status = ?, updated_at = now() WHERE id = ?",
                status, id);
    }

    public java.util.List<FinanceReconciliation> findReconciliationsByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, invoice_id, period_start, period_end, " +
                        "expected_amount, actual_amount, difference, currency, status, " +
                        "notes, created_at, updated_at " +
                        "FROM finance_reconciliation WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY period_start DESC, id DESC LIMIT ?");
        params.add(limit + 1);

        return jdbc.query(sql.toString(), reconciliationRowMapper, params.toArray());
    }

    private static final RowMapper<FinanceReconciliation> reconciliationRowMapper = (rs, rowNum) -> new FinanceReconciliation(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("invoice_id") != null ? UUID.fromString(rs.getString("invoice_id")) : null,
            rs.getTimestamp("period_start").toInstant(),
            rs.getTimestamp("period_end").toInstant(),
            rs.getString("expected_amount"),
            rs.getString("actual_amount"),
            rs.getString("difference"),
            rs.getString("currency"),
            rs.getString("status"),
            rs.getString("notes"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    public record FinanceReconciliation(UUID id, UUID organizationId, UUID invoiceId,
                                        java.time.Instant periodStart, java.time.Instant periodEnd,
                                        String expectedAmount, String actualAmount, String difference,
                                        String currency, String status, String notes,
                                        java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record FinanceReconciliationInput(
            @NotNull UUID organizationId,
            UUID invoiceId,
            @NotNull java.time.Instant periodStart,
            @NotNull java.time.Instant periodEnd,
            @NotBlank String expectedAmount,
            @NotBlank String actualAmount,
            @NotBlank String currency,
            @NotBlank String status,
            String notes) {}
}
