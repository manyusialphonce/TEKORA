package tz.tekora.api.billing;

import tz.tekora.api.catalog.PaginatedResponse;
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

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Billing & Finance skeleton repository.
 * Invoice, credit note, receivables ledger with immutable line snapshots.
 * No payment attempts, control numbers, or settlement (separate contexts).
 */
@Repository
public class BillingRepository {

    private final JdbcTemplate jdbc;

    public BillingRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public Invoice createInvoice(InvoiceInput input) {
        UUID id = UUID.randomUUID();
        String invoiceNumber = "INV-" + id.toString().substring(0, 8).toUpperCase();
        jdbc.update(
                "INSERT INTO invoice (id, organization_id, invoice_number, total_amount, " +
                        "currency, status, due_date, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), invoiceNumber, input.totalAmount(),
                input.currency(), "issued", input.dueDate());

        for (InvoiceLineInput line : input.lines()) {
            jdbc.update(
                    "INSERT INTO invoice_line (id, invoice_id, description, quantity, " +
                            "unit_price, line_total, price_version_ref, created_at) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, now())",
                    UUID.randomUUID(), id, line.description(), line.quantity(),
                    line.unitPrice(), line.lineTotal(), line.priceVersionRef());
        }

        // Create receivable
        jdbc.update(
                "INSERT INTO receivable (id, invoice_id, amount_due, amount_paid, status, updated_at) " +
                        "VALUES (?, ?, ?, ?, 'open', now())",
                UUID.randomUUID(), id, input.totalAmount(), "0");

        return findInvoice(id);
    }

    public Invoice findInvoice(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, invoice_number, total_amount, currency, " +
                            "status, issued_at, due_date, created_at, updated_at " +
                            "FROM invoice WHERE id = ?",
                    invoiceRowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    public Invoice findInvoiceByNumber(String invoiceNumber) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, invoice_number, total_amount, currency, " +
                            "status, issued_at, due_date, created_at, updated_at " +
                            "FROM invoice WHERE invoice_number = ?",
                    invoiceRowMapper, invoiceNumber);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int suspendInvoice(UUID invoiceId) {
        return jdbc.update(
                "UPDATE invoice SET status = 'suspended', updated_at = now() WHERE id = ? AND status = 'issued'",
                invoiceId);
    }

    @Transactional
    public int cancelInvoice(UUID invoiceId) {
        return jdbc.update(
                "UPDATE invoice SET status = 'cancelled', updated_at = now() WHERE id = ? AND status IN ('issued', 'overdue')",
                invoiceId);
    }

    public PaginatedResponse<Invoice> findInvoicesByOrganization(UUID organizationId, Integer pageSize, String cursor) {
        Integer limit = pageSize != null ? Math.min(pageSize, 100) : 20;
        StringBuilder sql = new StringBuilder(
                "SELECT id, organization_id, invoice_number, total_amount, currency, " +
                        "status, issued_at, due_date, created_at, updated_at " +
                        "FROM invoice WHERE organization_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(organizationId);

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND id > ?");
            params.add(UUID.fromString(cursor));
        }

        sql.append(" ORDER BY id LIMIT ?");
        params.add(limit + 1);

        List<Invoice> results = jdbc.query(sql.toString(), invoiceRowMapper, params.toArray());

        boolean hasNext = results.size() > limit;
        String nextCursor = null;
        if (hasNext) {
            results = results.subList(0, limit);
            nextCursor = results.get(results.size() - 1).id().toString();
        }

        return new PaginatedResponse<>(results, hasNext, nextCursor);
    }

    // --- RowMappers ---

    private static final RowMapper<Invoice> invoiceRowMapper = (rs, rowNum) -> new Invoice(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("invoice_number"),
            rs.getString("total_amount"),
            rs.getString("currency"),
            rs.getString("status"),
            rs.getTimestamp("issued_at").toInstant(),
            rs.getTimestamp("due_date") != null ? rs.getTimestamp("due_date").toInstant() : null,
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    // --- Domain objects ---

    public record Invoice(UUID id, UUID organizationId, String invoiceNumber,
                          String totalAmount, String currency, String status,
                          java.time.Instant issuedAt, java.time.Instant dueDate,
                          java.time.Instant createdAt, java.time.Instant updatedAt) {}

    public record InvoiceInput(
            @NotNull UUID organizationId,
            @NotBlank String totalAmount,
            @NotNull @Size(min = 3, max = 3) String currency,
            @NotNull @FutureOrPresent java.time.Instant dueDate,
            @NotEmpty List<InvoiceLineInput> lines) {}

    public record InvoiceLineInput(
            @NotBlank String description,
            @NotNull @Positive int quantity,
            @NotBlank String unitPrice,
            @NotBlank String lineTotal,
            String priceVersionRef) {}
}
