package tz.tekora.api.catalog;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

/**
 * Read-only catalog API for service discovery.
 * Endpoints: GET /api/v1/catalog/categories, /products, /offers
 * Supports cursor-based pagination via 'size' and 'cursor' query parameters.
 * No write operations - catalog data is managed through migrations/admin tools.
 */
@RestController
@RequestMapping("/api/v1/catalog")
public class CatalogController {

    private final CatalogRepository catalog;

    public CatalogController(CatalogRepository catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/categories")
    public ResponseEntity<PaginatedResponse<CatalogRepository.Category>> categories(
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        PaginatedResponse<CatalogRepository.Category> result = catalog.findCategories(size, cursor);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/products")
    public ResponseEntity<PaginatedResponse<CatalogRepository.Product>> products(
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor,
            @RequestParam(required = false) String category) {
        PaginatedResponse<CatalogRepository.Product> result = catalog.findProducts(size, cursor, category);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/offers")
    public ResponseEntity<PaginatedResponse<CatalogRepository.Offer>> offers(
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor,
            @RequestParam(required = false) String product) {
        PaginatedResponse<CatalogRepository.Offer> result = catalog.findOffers(size, cursor, product);
        return ResponseEntity.ok(result);
    }
}
