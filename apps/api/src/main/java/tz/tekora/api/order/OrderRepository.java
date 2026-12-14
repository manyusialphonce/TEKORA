package tz.tekora.api.order;

import org.springframework.dao.EmptyResultDataAccessException;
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
import java.util.List;
import java.util.UUID;

/**
 * Order and quote repository.
 * Immutable quote snapshots and order lifecycle states.
 * No payment initiation in this package.
 */
@Repository
public class OrderRepository {

    private final JdbcTemplate jdbc;

    public OrderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public Quote createQuote(QuoteInput input) {
        // Validate quote total against line items (H-01: business integrity)
        BigDecimal expectedTotal = BigDecimal.ZERO;
        for (QuoteLineInput line : input.lines()) {
            BigDecimal unitPrice = new BigDecimal(line.unitPrice());
            BigDecimal lineTotal = new BigDecimal(line.lineTotal());
            // Validate line total matches unit price * quantity
            BigDecimal calculatedLineTotal = unitPrice
                    .multiply(BigDecimal.valueOf(line.quantity()))
                    .setScale(2, RoundingMode.HALF_UP);
            if (lineTotal.compareTo(calculatedLineTotal) != 0) {
                throw new IllegalArgumentException(
                        "Line total '" + line.lineTotal() + "' does not match unit price '"
                                + line.unitPrice() + "' x quantity " + line.quantity()
                                + " (expected " + calculatedLineTotal + ")");
            }
            expectedTotal = expectedTotal.add(lineTotal);
        }

        BigDecimal inputTotal = new BigDecimal(input.totalAmount());
        if (inputTotal.compareTo(expectedTotal.setScale(2, RoundingMode.HALF_UP)) != 0) {
            throw new IllegalArgumentException(
                    "Quote total '" + input.totalAmount() + "' does not match sum of line totals '"
                            + expectedTotal.setScale(2, RoundingMode.HALF_UP) + "'");
        }

        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO quote (id, organization_id, price_version_ref, total_amount, " +
                        "currency, status, expires_at, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, now(), now())",
                id, input.organizationId(), input.priceVersionRef(), input.totalAmount(),
                input.currency(), "pending", input.expiresAt());

        for (QuoteLineInput line : input.lines()) {
            jdbc.update(
                    "INSERT INTO quote_line (id, quote_id, sku_version_id, quantity, " +
                            "unit_price, line_total, created_at) " +
                            "VALUES (?, ?, ?, ?, ?, ?, now())",
                    UUID.randomUUID(), id, line.skuVersionId(), line.quantity(),
                    line.unitPrice(), line.lineTotal());
        }

        return findQuote(id);
    }

    public Quote findQuote(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, organization_id, price_version_ref, total_amount, currency, " +
                            "status, expires_at, created_at, updated_at FROM quote WHERE id = ?",
                    quoteRowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public OrderEntity createOrder(UUID quoteId, UUID organizationId) {
        // Verify quote exists and is accepted
        Quote quote = findQuote(quoteId);
        if (quote == null) {
            return null;
        }
        if (!"accepted".equals(quote.status())) {
            throw new IllegalStateException("Quote " + quoteId + " is not accepted (status: " + quote.status() + ")");
        }

        UUID orderId = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO order_entity (id, quote_id, organization_id, status, " +
                        "total_amount, currency, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, now(), now())",
                orderId, quoteId, organizationId, "pending", quote.totalAmount(), quote.currency());

        // Copy quote lines to order lines
        List<QuoteLine> lines = jdbc.query(
                "SELECT id, quote_id, sku_version_id, quantity, unit_price, line_total, created_at " +
                        "FROM quote_line WHERE quote_id = ?",
                quoteLineRowMapper, quoteId);
        for (QuoteLine line : lines) {
            jdbc.update(
                    "INSERT INTO order_line (id, order_id, sku_version_id, quantity, " +
                            "unit_price, line_total, created_at) " +
                            "VALUES (?, ?, ?, ?, ?, ?, now())",
                    UUID.randomUUID(), orderId, line.skuVersionId(), line.quantity(),
                    line.unitPrice(), line.lineTotal());
        }

        return findOrder(orderId);
    }

    public OrderEntity findOrder(UUID id) {
        try {
            return jdbc.queryForObject(
                    "SELECT id, quote_id, organization_id, status, total_amount, currency, " +
                            "created_at, updated_at FROM order_entity WHERE id = ?",
                    orderRowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Transactional
    public int acceptQuote(UUID quoteId) {
        return jdbc.update(
                "UPDATE quote SET status = 'accepted', updated_at = now() WHERE id = ? AND status = 'pending'",
                quoteId);
    }

    @Transactional
    public int rejectQuote(UUID quoteId) {
        return jdbc.update(
                "UPDATE quote SET status = 'rejected', updated_at = now() WHERE id = ? AND status = 'pending'",
                quoteId);
    }

    // --- RowMappers ---

    private static final RowMapper<Quote> quoteRowMapper = (rs, rowNum) -> new Quote(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("price_version_ref"),
            rs.getString("total_amount"),
            rs.getString("currency"),
            rs.getString("status"),
            rs.getTimestamp("expires_at").toInstant(),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    private static final RowMapper<OrderEntity> orderRowMapper = (rs, rowNum) -> new OrderEntity(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("quote_id")),
            UUID.fromString(rs.getString("organization_id")),
            rs.getString("status"),
            rs.getString("total_amount"),
            rs.getString("currency"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getTimestamp("updated_at").toInstant()
    );

    private static final RowMapper<QuoteLine> quoteLineRowMapper = (rs, rowNum) -> new QuoteLine(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("quote_id")),
            UUID.fromString(rs.getString("sku_version_id")),
            rs.getInt("quantity"),
            rs.getString("unit_price"),
            rs.getString("line_total"),
            rs.getTimestamp("created_at").toInstant()
    );

    // --- Domain objects ---

    public record Quote(UUID id, UUID organizationId, String priceVersionRef,
                        String totalAmount, String currency, String status,
                        java.time.Instant expiresAt, java.time.Instant createdAt,
                        java.time.Instant updatedAt) {}

    public record QuoteInput(
            @NotNull UUID organizationId,
            @NotBlank String priceVersionRef,
            @NotBlank String totalAmount,
            @NotNull @Size(min = 3, max = 3) String currency,
            @NotNull @FutureOrPresent java.time.Instant expiresAt,
            @NotEmpty List<QuoteLineInput> lines) {}

    public record QuoteLineInput(
            @NotNull UUID skuVersionId,
            @NotNull @Positive int quantity,
            @NotBlank String unitPrice,
            @NotBlank String lineTotal) {}

    public record QuoteLine(UUID id, UUID quoteId, UUID skuVersionId, int quantity,
                            String unitPrice, String lineTotal, java.time.Instant createdAt) {}

    public record OrderEntity(UUID id, UUID quoteId, UUID organizationId, String status,
                              String totalAmount, String currency,
                              java.time.Instant createdAt, java.time.Instant updatedAt) {}
}
