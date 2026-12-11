package tz.tekora.api.provisioning;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Provisioning operation API.
 * Endpoints: POST/GET /api/v1/resources, POST/GET operations
 * Idempotent operations with UNKNOWN state handling.
 * No live external provider execution.
 */
@RestController
@RequestMapping("/api/v1/resources")
public class ProvisioningController {

    private final ProvisioningRepository provisioning;

    public ProvisioningController(ProvisioningRepository provisioning) {
        this.provisioning = provisioning;
    }

    @PostMapping
    public ResponseEntity<ProvisioningRepository.Resource> createResource(
            @RequestBody @Valid ProvisioningRepository.ResourceInput input) {
        ProvisioningRepository.Resource resource = provisioning.createResource(input);
        return ResponseEntity.created(URI.create("/api/v1/resources/" + resource.id())).body(resource);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProvisioningRepository.Resource> getResource(@PathVariable String id) {
        ProvisioningRepository.Resource resource = provisioning.findResource(UUID.fromString(id));
        if (resource == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resource);
    }

    @PostMapping("/{resourceId}/operations")
    public ResponseEntity<ProvisioningRepository.ProvisioningOperation> createOperation(
            @PathVariable String resourceId,
            @RequestBody @Valid ProvisioningRepository.OperationInput input) {
        ProvisioningRepository.OperationInput opInput = new ProvisioningRepository.OperationInput(
                UUID.fromString(resourceId),
                input.operationType(),
                input.correlationId(),
                input.idempotencyKey(),
                input.providerRequest());
        ProvisioningRepository.ProvisioningOperation operation =
                provisioning.createOperation(opInput);
        return ResponseEntity.created(
                URI.create("/api/v1/resources/" + resourceId + "/operations/" + operation.id()))
                .body(operation);
    }

    @GetMapping("/{resourceId}/operations/{opId}")
    public ResponseEntity<ProvisioningRepository.ProvisioningOperation> getOperation(
            @PathVariable String resourceId,
            @PathVariable String opId) {
        ProvisioningRepository.ProvisioningOperation operation =
                provisioning.findOperation(UUID.fromString(opId));
        if (operation == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(operation);
    }
}
