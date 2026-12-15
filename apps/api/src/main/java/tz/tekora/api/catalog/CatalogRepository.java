package tz.tekora.api.catalog;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Read-only catalog repository for service discovery with cursor-based pagination.
 * No write operations - catalog data is managed through migrations/admin tools.
 */
@Repository
public class CatalogRepository {

    private final JdbcTemplate jdbc;

    public CatalogRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public PaginatedResponse<Category> findCategories(Integer pageSize, String cursor) {
        Integer limit = validatePageSize(pageSize);
        String sql = "SELECT id, name, slug, description, created_at FROM category";
        List<Object> params = new ArrayList<>();

        if (cursor != null && !cursor.isBlank()) {
            sql += " WHERE id > ?";
            params.add(parseCursor(cursor));
        }

        sql += " ORDER BY id LIMIT ?";
        params.add(limit + 1);

        List<Category> results = jdbc.query(sql, categoryRowMapper, params.toArray());

        boolean hasNext = results.size() > limit;
        String nextCursor = null;
        if (hasNext) {
            results = results.subList(0, limit);
            nextCursor = results.get(results.size() - 1).id().toString();
        }

        return new PaginatedResponse<>(results, hasNext, nextCursor);
    }

    public PaginatedResponse<Product> findProducts(Integer pageSize, String cursor, String categorySlug) {
        Integer limit = validatePageSize(pageSize);
        StringBuilder sql = new StringBuilder(
                "SELECT p.id, p.category_id, p.name, p.slug, p.description, " +
                        "p.delivery_model, p.is_published, p.created_at " +
                        "FROM product p");
        List<Object> params = new ArrayList<>();

        if (categorySlug != null && !categorySlug.isBlank()) {
            sql.append(" JOIN category c ON p.category_id = c.id WHERE c.slug = ? AND p.is_published = true");
            params.add(categorySlug);
        } else {
            sql.append(" WHERE p.is_published = true");
        }

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND p.id > ?");
            params.add(parseCursor(cursor));
        }

        sql.append(" ORDER BY p.id LIMIT ?");
        params.add(limit + 1);

        List<Product> results = jdbc.query(sql.toString(), productRowMapper, params.toArray());

        boolean hasNext = results.size() > limit;
        String nextCursor = null;
        if (hasNext) {
            results = results.subList(0, limit);
            nextCursor = results.get(results.size() - 1).id().toString();
        }

        return new PaginatedResponse<>(results, hasNext, nextCursor);
    }

    public PaginatedResponse<Offer> findOffers(Integer pageSize, String cursor, String productSlug) {
        Integer limit = validatePageSize(pageSize);
        StringBuilder sql = new StringBuilder(
                "SELECT o.id, o.product_version_id, o.name, o.slug, o.description, " +
                        "o.pricing_unit, o.is_published, o.created_at, " +
                        "o.auth_type, o.sandbox_support, o.api_version " +
                        "FROM offer o ");
        List<Object> params = new ArrayList<>();

        // Require the parent product to be published — never leak offers through
        // an unpublished product.
        sql.append("JOIN product_version pv ON o.product_version_id = pv.id ");
        sql.append("JOIN product p ON pv.product_id = p.id ");
        if (productSlug != null && !productSlug.isBlank()) {
            sql.append("WHERE p.slug = ? AND p.is_published = true AND o.is_published = true");
            params.add(productSlug);
        } else {
            sql.append("WHERE p.is_published = true AND o.is_published = true");
        }

        if (cursor != null && !cursor.isBlank()) {
            sql.append(" AND o.id > ?");
            params.add(parseCursor(cursor));
        }

        sql.append(" ORDER BY o.id LIMIT ?");
        params.add(limit + 1);

        List<Offer> results = jdbc.query(sql.toString(), offerRowMapper, params.toArray());

        boolean hasNext = results.size() > limit;
        String nextCursor = null;
        if (hasNext) {
            results = results.subList(0, limit);
            nextCursor = results.get(results.size() - 1).id().toString();
        }

        return new PaginatedResponse<>(results, hasNext, nextCursor);
    }

    // --- Validation helpers ---

    /**
     * Validates and clamps the requested page size.
     * Rejects null, zero, negative and oversized values with a clear IllegalArgumentException.
     * Upper bound is 100; default is 20.
     */
    private static Integer validatePageSize(Integer pageSize) {
        if (pageSize == null) {
            return 20;
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("page size must be a positive integer");
        }
        return Math.min(pageSize, 100);
    }

    /**
     * Parses a cursor value as a UUID. Rejects malformed cursors with IllegalArgumentException.
     */
    private static UUID parseCursor(String cursor) {
        try {
            return UUID.fromString(cursor);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("invalid cursor: '" + cursor + "'");
        }
    }

    // --- RowMappers ---

    private static final RowMapper<Category> categoryRowMapper = (rs, rowNum) -> new Category(
            UUID.fromString(rs.getString("id")),
            rs.getString("name"),
            rs.getString("slug"),
            rs.getString("description"),
            rs.getTimestamp("created_at").toInstant()
    );

    private static final RowMapper<Product> productRowMapper = (rs, rowNum) -> new Product(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("category_id")),
            rs.getString("name"),
            rs.getString("slug"),
            rs.getString("description"),
            rs.getString("delivery_model"),
            rs.getBoolean("is_published"),
            rs.getTimestamp("created_at").toInstant()
    );

    private static final RowMapper<Offer> offerRowMapper = (rs, rowNum) -> new Offer(
            UUID.fromString(rs.getString("id")),
            UUID.fromString(rs.getString("product_version_id")),
            rs.getString("name"),
            rs.getString("slug"),
            rs.getString("description"),
            rs.getString("pricing_unit"),
            rs.getBoolean("is_published"),
            rs.getTimestamp("created_at").toInstant(),
            rs.getString("auth_type"),
            rs.getBoolean("sandbox_support"),
            rs.getString("api_version")
    );

    // --- Domain objects ---

    public record Category(UUID id, String name, String slug, String description, java.time.Instant createdAt) {}
    public record Product(UUID id, UUID categoryId, String name, String slug, String description,
                          String deliveryModel, boolean isPublished, java.time.Instant createdAt) {}
    public record Offer(UUID id, UUID productVersionId, String name, String slug, String description,
                        String pricingUnit, boolean isPublished, java.time.Instant createdAt,
                        String authType, boolean sandboxSupport, String apiVersion) {}
}
