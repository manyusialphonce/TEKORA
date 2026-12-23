package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Approval request API.
 * Endpoints: POST/GET /api/v1/approvals
 * Tenant-scoped approval workflow for internal operations.
 */
@RestController
@RequestMapping("/api/v1/approvals")
public class ApprovalController {

    private final ApprovalRepository approvals;

    public ApprovalController(ApprovalRepository approvals) {
        this.approvals = approvals;
    }

    @PostMapping
    public ResponseEntity<ApprovalRepository.ApprovalRequest> createRequest(
            @RequestBody @Valid ApprovalRepository.ApprovalRequestInput input) {
        ApprovalRepository.ApprovalRequest request = approvals.createRequest(input);
        return ResponseEntity.created(URI.create("/api/v1/approvals/" + request.id())).body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApprovalRepository.ApprovalRequest> getRequest(@PathVariable String id) {
        ApprovalRepository.ApprovalRequest request = approvals.findRequest(UUID.fromString(id));
        if (request == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(request);
    }

    @GetMapping
    public ResponseEntity<java.util.List<ApprovalRepository.ApprovalRequest>> listRequests(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<ApprovalRepository.ApprovalRequest> requests =
                approvals.findRequestsByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(requests);
    }

    @PostMapping("/{id}/decide")
    public ResponseEntity<Void> decideRequest(@PathVariable String id,
                                              @RequestParam String approverId,
                                              @RequestParam String status,
                                              @RequestParam(required = false) String reason) {
        int updated = approvals.decideRequest(UUID.fromString(id), approverId, status, reason);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
