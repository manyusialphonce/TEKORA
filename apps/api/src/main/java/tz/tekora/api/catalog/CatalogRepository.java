package tz.tekora.api.catalog;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Read-only catalog repository for service discovery.
 * No write operations - catalog data is managed through migrations/admin tools.
 */
@Repository
public class CatalogRepository {

    private final JdbcTemplate jdbc;

    public CatalogRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Category> findCategories() {
        return jdbc.query(
                "SELECT id, name, slug, description, created_at FROM category ORDER BY name",
                categoryRowMapper);
    }

    public List<Product> findProducts(String categorySlug) {
        if (categorySlug != null && !categorySlug.isBlank()) {
            return jdbc.query(
                    "SELECT p.id, p.category_id, p.name, p.slug, p.description, " +
                            "p.delivery_model, p.is_published, p.created_at " +
                            "FROM product p JOIN category c ON p.category_id = c.id " +
                            "WHERE c.slug = ? AND p.is_published = true ORDER BY p.name",
                    productRowMapper, categorySlug);
        }
        return jdbc.query(
                "SELECT p.id, p.category_id, p.name, p.slug, p.description, " +
                        "p.delivery_model, p.is_published, p.created_at " +
                        "FROM product p WHERE p.is_published = true ORDER BY p.name",
                productRowMapper);
    }

    public List<Offer> findOffers(String productSlug) {
        if (productSlug != null && !productSlug.isBlank()) {
            return jdbc.query(
                    "SELECT o.id, o.product_version_id, o.name, o.slug, o.description, " +
                            "o.pricing_unit, o.is_published, o.created_at " +
                            "FROM offer o JOIN product_version pv ON o.product_version_id = pv.id " +
                            "JOIN product p ON pv.product_id = p.id " +
                            "WHERE p.slug = ? AND o.is_published = true ORDER BY o.name",
                    offerRowMapper, productSlug);
        }
        return jdbc.query(
                "SELECT o.id, o.product_version_id, o.name, o.slug, o.description, " +
                        "o.pricing_unit, o.is_published, o.created_at " +
                        "FROM offer o WHERE o.is_published = true ORDER BY o.name",
                offerRowMapper);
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
            rs.getTimestamp("created_at").toInstant()
    );

    // --- Domain objects ---

    public record Category(UUID id, String name, String slug, String description, java.time.Instant createdAt) {}
    public record Product(UUID id, UUID categoryId, String name, String slug, String description,
                          String deliveryModel, boolean isPublished, java.time.Instant createdAt) {}
    public record Offer(UUID id, UUID productVersionId, String name, String slug, String description,
                        String pricingUnit, boolean isPublished, java.time.Instant createdAt) {}
}
