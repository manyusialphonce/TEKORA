package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Finance reconciliation API.
 * Endpoints: POST/GET /api/v1/finance/reconciliation
 * Tenant-scoped reconciliation between billing and expected amounts.
 * No payment processing, control numbers, or settlement stored.
 */
@RestController
@RequestMapping("/api/v1/finance/reconciliation")
public class FinanceReconciliationController {

    private final FinanceReconciliationRepository reconciliation;

    public FinanceReconciliationController(FinanceReconciliationRepository reconciliation) {
        this.reconciliation = reconciliation;
    }

    @PostMapping
    public ResponseEntity<FinanceReconciliationRepository.FinanceReconciliation> createReconciliation(
            @RequestBody @Valid FinanceReconciliationRepository.FinanceReconciliationInput input) {
        FinanceReconciliationRepository.FinanceReconciliation rec = reconciliation.createReconciliation(input);
        return ResponseEntity.created(URI.create("/api/v1/finance/reconciliation/" + rec.id())).body(rec);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FinanceReconciliationRepository.FinanceReconciliation> getReconciliation(
            @PathVariable String id) {
        FinanceReconciliationRepository.FinanceReconciliation rec =
                reconciliation.findReconciliation(UUID.fromString(id));
        if (rec == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(rec);
    }

    @GetMapping
    public ResponseEntity<java.util.List<FinanceReconciliationRepository.FinanceReconciliation>> listReconciliations(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<FinanceReconciliationRepository.FinanceReconciliation> recs =
                reconciliation.findReconciliationsByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(recs);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateReconciliationStatus(@PathVariable String id,
                                                           @RequestParam String status) {
        int updated = reconciliation.updateReconciliationStatus(UUID.fromString(id), status);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
