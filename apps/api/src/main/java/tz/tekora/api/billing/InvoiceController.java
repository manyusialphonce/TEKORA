package tz.tekora.api.billing;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;
import java.util.UUID;

/**
 * Billing & Finance API.
 * Endpoints: POST/GET /api/v1/invoices
 * Immutable invoice line snapshots. No payment attempts or control numbers.
 */
@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    private final BillingRepository billing;

    public InvoiceController(BillingRepository billing) {
        this.billing = billing;
    }

    @PostMapping
    public ResponseEntity<BillingRepository.Invoice> createInvoice(
            @RequestBody @Valid BillingRepository.InvoiceInput input) {
        BillingRepository.Invoice invoice = billing.createInvoice(input);
        return ResponseEntity.created(URI.create("/api/v1/invoices/" + invoice.id())).body(invoice);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillingRepository.Invoice> getInvoice(@PathVariable String id) {
        BillingRepository.Invoice invoice = billing.findInvoice(UUID.fromString(id));
        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(invoice);
    }

    @GetMapping
    public ResponseEntity<List<BillingRepository.Invoice>> listInvoices(
            @RequestParam String organizationId) {
        return ResponseEntity.ok(billing.findInvoicesByOrganization(UUID.fromString(organizationId)));
    }

    @PostMapping("/{id}/suspend")
    public ResponseEntity<BillingRepository.Invoice> suspendInvoice(@PathVariable String id) {
        int updated = billing.suspendInvoice(UUID.fromString(id));
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(billing.findInvoice(UUID.fromString(id)));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<BillingRepository.Invoice> cancelInvoice(@PathVariable String id) {
        int updated = billing.cancelInvoice(UUID.fromString(id));
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(billing.findInvoice(UUID.fromString(id)));
    }
}
