package tz.tekora.api.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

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

    @Test
    void createQuoteAndAccept() {
        UUID orgId = UUID.randomUUID();
        Instant now = Instant.now();
        Instant expires = now.plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "100.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        UUID.randomUUID(), 2, "50.00", "100.00"))));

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
        UUID orgId = UUID.randomUUID();
        Instant now = Instant.now();
        Instant expires = now.plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "200.00", "TZS", expires,
                List.of(new OrderRepository.QuoteLineInput(
                        UUID.randomUUID(), 1, "200.00", "200.00"))));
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
        UUID orgId = UUID.randomUUID();
        Instant expires = Instant.now().plusSeconds(86400);

        OrderRepository.Quote quote = order.createQuote(new OrderRepository.QuoteInput(
                orgId, "price-v1", "50.00", "TZS", expires, List.of()));

        int rejected = order.rejectQuote(quote.id());
        assertEquals(1, rejected);

        OrderRepository.Quote rejectedQuote = order.findQuote(quote.id());
        assertEquals("rejected", rejectedQuote.status());
    }

    @Test
    void findMissingQuoteReturnsNull() {
        assertNull(order.findQuote(UUID.randomUUID()));
    }

    @Test
    void findMissingOrderReturnsNull() {
        assertNull(order.findOrder(UUID.randomUUID()));
    }
}
