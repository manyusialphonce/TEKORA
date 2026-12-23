package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Support case API.
 * Endpoints: POST/GET /api/v1/support/cases
 * Tenant-scoped support ticket management for internal operations.
 */
@RestController
@RequestMapping("/api/v1/support/cases")
public class SupportController {

    private final SupportRepository support;

    public SupportController(SupportRepository support) {
        this.support = support;
    }

    @PostMapping
    public ResponseEntity<SupportRepository.SupportCase> createCase(
            @RequestBody @Valid SupportRepository.SupportCaseInput input) {
        SupportRepository.SupportCase caseItem = support.createCase(input);
        return ResponseEntity.created(URI.create("/api/v1/support/cases/" + caseItem.id())).body(caseItem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupportRepository.SupportCase> getCase(@PathVariable String id) {
        SupportRepository.SupportCase caseItem = support.findCase(UUID.fromString(id));
        if (caseItem == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(caseItem);
    }

    @GetMapping
    public ResponseEntity<java.util.List<SupportRepository.SupportCase>> listCases(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<SupportRepository.SupportCase> cases =
                support.findCasesByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(cases);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateCaseStatus(@PathVariable String id,
                                                 @RequestParam String status) {
        int updated = support.updateCaseStatus(UUID.fromString(id), status);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<Void> assignCase(@PathVariable String id,
                                           @RequestParam String assignedTo) {
        int updated = support.assignCase(UUID.fromString(id), assignedTo);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
