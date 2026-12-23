package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Operational audit log API.
 * Endpoints: POST/GET /api/v1/audit/logs
 * Append-only audit records for internal operations.
 */
@RestController
@RequestMapping("/api/v1/audit/logs")
public class OperationalAuditLogController {

    private final OperationalAuditLogRepository audit;

    public OperationalAuditLogController(OperationalAuditLogRepository audit) {
        this.audit = audit;
    }

    @PostMapping
    public ResponseEntity<OperationalAuditLogRepository.AuditLogEntry> createEntry(
            @RequestBody @Valid OperationalAuditLogRepository.AuditLogEntryInput input) {
        OperationalAuditLogRepository.AuditLogEntry entry = audit.createEntry(input);
        return ResponseEntity.created(URI.create("/api/v1/audit/logs/" + entry.id())).body(entry);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperationalAuditLogRepository.AuditLogEntry> getEntry(@PathVariable String id) {
        OperationalAuditLogRepository.AuditLogEntry entry = audit.findEntry(UUID.fromString(id));
        if (entry == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entry);
    }

    @GetMapping
    public ResponseEntity<java.util.List<OperationalAuditLogRepository.AuditLogEntry>> listEntries(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<OperationalAuditLogRepository.AuditLogEntry> entries =
                audit.findEntriesByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(entries);
    }
}
