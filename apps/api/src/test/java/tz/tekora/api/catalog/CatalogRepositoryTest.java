package tz.tekora.api.catalog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

/**
 * Verifies catalog repository read-only discovery against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class CatalogRepositoryTest {

    @Autowired
    private CatalogRepository catalog;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void findCategoriesReturnsPublished() {
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Test Category', 'test-category-1', 'A test category', now())");
        var result = catalog.findCategories(null, null);
        assertFalse(result.getContent().isEmpty());
        assertNotNull(result.getContent().get(0).id());
    }

    @Test
    void findProductsFiltersByCategory() {
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Compute', 'compute-1', 'Compute services', now())");
        jdbc.execute("INSERT INTO product (id, category_id, name, slug, description, " +
                "delivery_model, is_published, created_at) " +
                "SELECT random_uuid(), id, 'Test VM', 'test-vm-1', 'A test VM', 'owned', true, now() " +
                "FROM category WHERE slug = 'compute-1'");
        var result = catalog.findProducts(null, null, "compute-1");
        assertEquals(1, result.getContent().size());
        assertEquals("test-vm-1", result.getContent().get(0).slug());
    }

    @Test
    void findOffersFiltersByProduct() {
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Compute', 'compute-2', 'Compute services', now())");
        jdbc.execute("INSERT INTO product (id, category_id, name, slug, description, " +
                "delivery_model, is_published, created_at) " +
                "SELECT random_uuid(), id, 'Test VM', 'test-vm-2', 'A test VM', 'owned', true, now() " +
                "FROM category WHERE slug = 'compute-2'");
        jdbc.execute("INSERT INTO product_version (id, product_id, version, description, " +
                "effective_from, created_at) " +
                "SELECT random_uuid(), id, '1.0', 'First version', now(), now() " +
                "FROM product WHERE slug = 'test-vm-2'");
        jdbc.execute("INSERT INTO offer (id, product_version_id, name, slug, description, " +
                "pricing_unit, is_published, created_at) " +
                "SELECT random_uuid(), pv.id, 'Small VM', 'small-vm-2', 'A small VM', 'seat/month', true, now() " +
                "FROM product_version pv JOIN product p ON pv.product_id = p.id " +
                "WHERE p.slug = 'test-vm-2'");
        var result = catalog.findOffers(null, null, "test-vm-2");
        assertEquals(1, result.getContent().size());
        assertEquals("small-vm-2", result.getContent().get(0).slug());
    }

    @Test
    void findOffersReturnsNewV7Columns() {
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Compute', 'compute-3', 'Compute services', now())");
        jdbc.execute("INSERT INTO product (id, category_id, name, slug, description, " +
                "delivery_model, is_published, created_at) " +
                "SELECT random_uuid(), id, 'Test VM', 'test-vm-3', 'A test VM', 'owned', true, now() " +
                "FROM category WHERE slug = 'compute-3'");
        jdbc.execute("INSERT INTO product_version (id, product_id, version, description, " +
                "effective_from, created_at) " +
                "SELECT random_uuid(), id, '1.0', 'First version', now(), now() " +
                "FROM product WHERE slug = 'test-vm-3'");
        jdbc.execute("INSERT INTO offer (id, product_version_id, name, slug, description, " +
                "pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at) " +
                "SELECT random_uuid(), pv.id, 'Small VM', 'small-vm-3', 'A small VM', 'seat/month', true, " +
                "'api_key', true, 'v1', now() " +
                "FROM product_version pv JOIN product p ON pv.product_id = p.id " +
                "WHERE p.slug = 'test-vm-3'");
        var result = catalog.findOffers(null, null, "test-vm-3");
        assertEquals(1, result.getContent().size());
        var offer = result.getContent().get(0);
        assertEquals("api_key", offer.authType());
        assertTrue(offer.sandboxSupport());
        assertEquals("v1", offer.apiVersion());
    }

    @Test
    void findOffersExcludesUnpublishedParentProduct() {
        // Unpublished product — its offers must not leak through
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Hidden', 'hidden-1', 'Hidden category', now())");
        jdbc.execute("INSERT INTO product (id, category_id, name, slug, description, " +
                "delivery_model, is_published, created_at) " +
                "SELECT random_uuid(), id, 'Hidden VM', 'hidden-vm-1', 'Hidden VM', 'owned', false, now() " +
                "FROM category WHERE slug = 'hidden-1'");
        jdbc.execute("INSERT INTO product_version (id, product_id, version, description, " +
                "effective_from, created_at) " +
                "SELECT random_uuid(), id, '1.0', 'First version', now(), now() " +
                "FROM product WHERE slug = 'hidden-vm-1'");
        jdbc.execute("INSERT INTO offer (id, product_version_id, name, slug, description, " +
                "pricing_unit, is_published, created_at) " +
                "SELECT random_uuid(), pv.id, 'Hidden Offer', 'hidden-offer-1', 'Hidden offer', " +
                "'seat/month', true, now() " +
                "FROM product_version pv JOIN product p ON pv.product_id = p.id " +
                "WHERE p.slug = 'hidden-vm-1'");
        var result = catalog.findOffers(null, null, "hidden-vm-1");
        assertTrue(result.getContent().isEmpty(),
                "Offers from an unpublished parent product must not be returned");
    }

    @Test
    void findCategoriesRejectsZeroPageSize() {
        assertThrows(IllegalArgumentException.class,
                () -> catalog.findCategories(0, null));
    }

    @Test
    void findCategoriesRejectsNegativePageSize() {
        assertThrows(IllegalArgumentException.class,
                () -> catalog.findCategories(-5, null));
    }

    @Test
    void findProductsRejectsOversizedPageSizeClamps() {
        // Oversized page size is clamped to 100, not rejected
        jdbc.execute("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (random_uuid(), 'Compute', 'compute-clamp', 'Compute services', now())");
        jdbc.execute("INSERT INTO product (id, category_id, name, slug, description, " +
                "delivery_model, is_published, created_at) " +
                "SELECT random_uuid(), id, 'Test VM', 'test-vm-clamp', 'A test VM', 'owned', true, now() " +
                "FROM category WHERE slug = 'compute-clamp'");
        var result = catalog.findProducts(9999, null, "compute-clamp");
        assertEquals(1, result.getContent().size());
        assertEquals("test-vm-clamp", result.getContent().get(0).slug());
    }

    @Test
    void findOffersRejectsInvalidCursor() {
        assertThrows(IllegalArgumentException.class,
                () -> catalog.findOffers(null, "not-a-uuid", null));
    }
}
