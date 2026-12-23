package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Provider capability API.
 * Endpoints: POST/GET /api/v1/providers/{providerId}/capabilities
 * Tenant-scoped provider capability management.
 */
@RestController
@RequestMapping("/api/v1/providers/{providerId}/capabilities")
public class ProviderCapabilityController {

    private final ProviderCapabilityRepository capabilities;

    public ProviderCapabilityController(ProviderCapabilityRepository capabilities) {
        this.capabilities = capabilities;
    }

    @PostMapping
    public ResponseEntity<ProviderCapabilityRepository.ProviderCapability> createCapability(
            @PathVariable String providerId,
            @RequestBody @Valid ProviderCapabilityRepository.ProviderCapabilityInput input) {
        ProviderCapabilityRepository.ProviderCapabilityInput opInput =
                new ProviderCapabilityRepository.ProviderCapabilityInput(
                        UUID.fromString(providerId),
                        input.capabilityName(),
                        input.capabilityType(),
                        input.supported(),
                        input.region(),
                        input.notes());
        ProviderCapabilityRepository.ProviderCapability capability = capabilities.createCapability(opInput);
        return ResponseEntity.created(URI.create("/api/v1/providers/" + providerId + "/capabilities/" + capability.id()))
                .body(capability);
    }

    @GetMapping
    public ResponseEntity<java.util.List<ProviderCapabilityRepository.ProviderCapability>> listCapabilities(
            @PathVariable String providerId) {
        java.util.List<ProviderCapabilityRepository.ProviderCapability> caps =
                capabilities.findCapabilitiesByProvider(UUID.fromString(providerId));
        return ResponseEntity.ok(caps);
    }

    @PatchMapping("/{capId}")
    public ResponseEntity<Void> updateCapability(@PathVariable String providerId,
                                                 @PathVariable String capId,
                                                 @RequestParam Boolean supported,
                                                 @RequestParam(required = false) String notes) {
        int updated = capabilities.updateCapability(UUID.fromString(capId), supported, notes);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
