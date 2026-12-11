package tz.tekora.api.order;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

/**
 * Order and quote API.
 * Endpoints: POST/GET /api/v1/quotes, POST/GET /api/v1/orders
 * Immutable quote snapshots. Order lifecycle: pending/accepted/rejected/cancelled/fulfilled.
 */
@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private final OrderRepository order;

    public OrderController(OrderRepository order) {
        this.order = order;
    }

    @PostMapping("/quotes")
    public ResponseEntity<OrderRepository.Quote> createQuote(@RequestBody @Valid OrderRepository.QuoteInput input) {
        OrderRepository.Quote quote = order.createQuote(input);
        return ResponseEntity.created(URI.create("/api/v1/quotes/" + quote.id())).body(quote);
    }

    @GetMapping("/quotes/{id}")
    public ResponseEntity<OrderRepository.Quote> getQuote(@PathVariable String id) {
        OrderRepository.Quote quote = order.findQuote(java.util.UUID.fromString(id));
        if (quote == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(quote);
    }

    @PostMapping("/quotes/{id}/accept")
    public ResponseEntity<OrderRepository.Quote> acceptQuote(@PathVariable String id) {
        int updated = order.acceptQuote(java.util.UUID.fromString(id));
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order.findQuote(java.util.UUID.fromString(id)));
    }

    @PostMapping("/quotes/{id}/reject")
    public ResponseEntity<OrderRepository.Quote> rejectQuote(@PathVariable String id) {
        int updated = order.rejectQuote(java.util.UUID.fromString(id));
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order.findQuote(java.util.UUID.fromString(id)));
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderRepository.OrderEntity> createOrder(
            @RequestParam String quoteId,
            @RequestParam String organizationId) {
        OrderRepository.OrderEntity orderEntity = order.createOrder(
                java.util.UUID.fromString(quoteId),
                java.util.UUID.fromString(organizationId));
        if (orderEntity == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.created(URI.create("/api/v1/orders/" + orderEntity.id())).body(orderEntity);
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderRepository.OrderEntity> getOrder(@PathVariable String id) {
        OrderRepository.OrderEntity orderEntity = order.findOrder(java.util.UUID.fromString(id));
        if (orderEntity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orderEntity);
    }
}
