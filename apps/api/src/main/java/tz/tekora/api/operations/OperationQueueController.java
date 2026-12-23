package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Operation queue API.
 * Endpoints: POST/GET /api/v1/operations/queue
 * Tenant-scoped work queue for internal operations team.
 */
@RestController
@RequestMapping("/api/v1/operations/queue")
public class OperationQueueController {

    private final OperationQueueRepository queue;

    public OperationQueueController(OperationQueueRepository queue) {
        this.queue = queue;
    }

    @PostMapping
    public ResponseEntity<OperationQueueRepository.QueueItem> createItem(
            @RequestBody @Valid OperationQueueRepository.QueueItemInput input) {
        OperationQueueRepository.QueueItem item = queue.createItem(input);
        return ResponseEntity.created(URI.create("/api/v1/operations/queue/" + item.id())).body(item);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperationQueueRepository.QueueItem> getItem(@PathVariable String id) {
        OperationQueueRepository.QueueItem item = queue.findItem(UUID.fromString(id));
        if (item == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(item);
    }

    @GetMapping
    public ResponseEntity<java.util.List<OperationQueueRepository.QueueItem>> listItems(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<OperationQueueRepository.QueueItem> items =
                queue.findItemsByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(items);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateItemStatus(@PathVariable String id,
                                                 @RequestParam String status) {
        int updated = queue.updateItemStatus(UUID.fromString(id), status);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<Void> assignItem(@PathVariable String id,
                                           @RequestParam String assignedTo) {
        int updated = queue.assignItem(UUID.fromString(id), assignedTo);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Void> completeItem(@PathVariable String id) {
        int updated = queue.completeItem(UUID.fromString(id));
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
