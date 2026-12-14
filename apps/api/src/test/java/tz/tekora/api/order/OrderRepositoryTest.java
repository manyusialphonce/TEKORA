package tz.tekora.api.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

/**
 * Verifies order and quote repository against H2 test database.
 * Immutable quote snapshots and order lifecycle states.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class OrderRepositoryTest {

    @Autowired
    private OrderRepository order;

    @Autowired
    private JdbcTemplate jdbc;

    private UUID createOrganization() {
        UUID orgId = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));
        return orgId;
    }

    private UUID createSkuVersion() {
        UUID orgId = createOrganization();
        UUID categoryId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        UUID productVersionId = UUID.randomUUID();
        UUID offerId = UUID.randomUUID();
        UUID skuVersionId = UUID.randomUUID();
        String catSlug = "test-category-" + categoryId.toString().substring(0, 8);
        String prodSlug = "test-product-" + productId.toString().substring(0, 8);
        String offerSlug = "test-offer-" + offerId.toString().substring(0, 8);

        jdbc.update(
                "INSERT INTO category (id, name, slug, description, created_at) " +
                        "VALUES (?, ?, ?, ?, now())",
                categoryId, "Test Category", catSlug, "A test category");

        jdbc.update(
                "INSERT INTO product (id, category_id, name, slug, description, delivery_model, is_published, created_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, now())",
                productId, categoryId, "Test Product", prodSlug, "A test product", "owned", true);

        jdbc.update(
                "INSERT INTO product_version (id, product_id, version, description, effective_from, created_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                productVersionId, productId, "1.0", "First version");

        jdbc.update(
                "INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, created_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, now())",
                offerId, productVersionId, "Test Offer", offerSlug, "A test offer", "seat/month", true);

        jdbc.update(
                "INSERT INTO sku_version (id, offer_id, sku_id, version, chargeable_unit, free_entry, created_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?, now())",
                skuVersionId, offerId, "SKU-001", "1.0", "seat/month", false);

        return skuVersionId;
    }

    @Test
    void createQuoteAndAccept() {
        UUID orgId = createOrganization();
        Instant now = Instant.now();
        Instant expires = now.plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "100.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        createSkuVersion(), 2, "50.00", "100.00"))));

        assertNotNull(quote.id());
        assertEquals("pending", quote.status());
        assertEquals("100.00", quote.totalAmount());

        // Accept the quote
        int accepted = order.acceptQuote(quote.id());
        assertEquals(1, accepted);

        OrderRepository.Quote acceptedQuote = order.findQuote(quote.id());
        assertEquals("accepted", acceptedQuote.status());
    }

    @Test
    void createOrderFromAcceptedQuote() {
        UUID orgId = createOrganization();
        Instant now = Instant.now();
        Instant expires = now.plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "200.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        createSkuVersion(), 1, "200.00", "200.00"))));
        order.acceptQuote(quote.id());

        OrderRepository.OrderEntity orderEntity = order.createOrder(quote.id(), orgId);
        assertNotNull(orderEntity.id());
        assertEquals("pending", orderEntity.status());
        assertEquals("200.00", orderEntity.totalAmount());

        OrderRepository.OrderEntity fetched = order.findOrder(orderEntity.id());
        assertNotNull(fetched);
        assertEquals(orderEntity.id(), fetched.id());
    }

    @Test
    void rejectQuote() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "50.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        createSkuVersion(), 1, "50.00", "50.00"))));

        int rejected = order.rejectQuote(quote.id());
        assertEquals(1, rejected);

        OrderRepository.Quote rejectedQuote = order.findQuote(quote.id());
        assertEquals("rejected", rejectedQuote.status());
    }

    @Test
    void createQuoteWithCorrectTotals() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        // Two line items: 2 x 50.00 = 100.00, 1 x 75.50 = 75.50, total = 175.50
        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "175.50", "TZS", expires,
                List.of(
                        new OrderRepository.QuoteLineInput(createSkuVersion(), 2, "50.00", "100.00"),
                        new OrderRepository.QuoteLineInput(createSkuVersion(), 1, "75.50", "75.50"))));

        assertNotNull(quote.id());
        assertEquals("175.50", quote.totalAmount());
    }

    @Test
    void createQuoteWithMismatchedLineTotal() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        // Unit price 50.00 x quantity 2 = 100.00, but line total says 150.00
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                order.createQuote(new OrderRepository.QuoteInput(
                        orgId, "price-v1", "150.00", "TZS", expires,
                        List.of(new OrderRepository.QuoteLineInput(
                                createSkuVersion(), 2, "50.00", "150.00")))));

        assertTrue(ex.getMessage().contains("Line total"));
        assertTrue(ex.getMessage().contains("does not match"));
    }

    @Test
    void createQuoteWithMismatchedQuoteTotal() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        // Line total sum = 100.00, but quote total says 200.00
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                order.createQuote(new OrderRepository.QuoteInput(
                        orgId, "price-v1", "200.00", "TZS", expires,
                        List.of(new OrderRepository.QuoteLineInput(
                                createSkuVersion(), 2, "50.00", "100.00")))));

        assertTrue(ex.getMessage().contains("Quote total"));
        assertTrue(ex.getMessage().contains("does not match"));
    }

    @Test
    void createQuoteWithRounding() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        // 3 x 33.33 = 99.99, rounding to 2 decimal places
        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "99.99", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        createSkuVersion(), 3, "33.33", "99.99"))));

        assertNotNull(quote.id());
        assertEquals("99.99", quote.totalAmount());
    }

    @Test
    void createQuoteWithEmptyLineItems() {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        // Empty line items should be rejected by @NotEmpty validation
        // This is tested at the controller level via @Valid
        // At the repository level, empty list means total = 0
        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "0.00", "TZS", expires, List.of()));

        assertNotNull(quote.id());
        assertEquals("0.00", quote.totalAmount());
    }

    @Test
    void findMissingQuoteReturnsNull() {
        assertNull(order.findQuote(UUID.randomUUID()));
    }

    @Test
    void findMissingOrderReturnsNull() {
        assertNull(order.findOrder(UUID.randomUUID()));
    }

    @Test
    void concurrentQuoteAcceptance() throws Exception {
        UUID orgId = createOrganization();
        Instant expires = Instant.now().plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "100.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        createSkuVersion(), 1, "100.00", "100.00"))));

        int threadCount = 10;
        CountDownLatch latch = new CountDownLatch(threadCount);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        AtomicReference<Exception> error = new AtomicReference<>(null);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failureCount = new AtomicInteger(0);

        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    int updated = order.acceptQuote(quote.id());
                    if (updated == 1) {
                        successCount.incrementAndGet();
                    } else {
                        failureCount.incrementAndGet();
                    }
                } catch (Exception e) {
                    error.set(e);
                    failureCount.incrementAndGet();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        // Only one acceptance should succeed
        assertEquals(1, successCount.get(), "Only one thread should succeed in accepting the quote");
        assertEquals(threadCount - 1, failureCount.get(), "Remaining threads should fail");
        assertNull(error.get(), "No unexpected errors: " + (error.get() != null ? error.get().getMessage() : ""));

        OrderRepository.Quote finalQuote = order.findQuote(quote.id());
        assertEquals("accepted", finalQuote.status());
    }
}
