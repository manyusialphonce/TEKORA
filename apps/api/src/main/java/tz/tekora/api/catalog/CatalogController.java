package tz.tekora.api.catalog;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Read-only catalog API for service discovery.
 * Endpoints: GET /api/v1/catalog/categories, /products, /offers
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
    public ResponseEntity<List<CatalogRepository.Category>> categories() {
        return ResponseEntity.ok(catalog.findCategories());
    }

    @GetMapping("/products")
    public ResponseEntity<List<CatalogRepository.Product>> products(
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(catalog.findProducts(category));
    }

    @GetMapping("/offers")
    public ResponseEntity<List<CatalogRepository.Offer>> offers(
            @RequestParam(required = false) String product) {
        return ResponseEntity.ok(catalog.findOffers(product));
    }
}
