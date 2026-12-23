package tz.tekora.api.operations;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.UUID;

/**
 * Provider registry API.
 * Endpoints: POST/GET /api/v1/providers
 * Tenant-scoped provider metadata registry. No credentials or live integrations stored.
 */
@RestController
@RequestMapping("/api/v1/providers")
public class ProviderRegistryController {

    private final ProviderRegistryRepository providers;

    public ProviderRegistryController(ProviderRegistryRepository providers) {
        this.providers = providers;
    }

    @PostMapping
    public ResponseEntity<ProviderRegistryRepository.Provider> createProvider(
            @RequestBody @Valid ProviderRegistryRepository.ProviderInput input) {
        ProviderRegistryRepository.Provider provider = providers.createProvider(input);
        return ResponseEntity.created(URI.create("/api/v1/providers/" + provider.id())).body(provider);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProviderRegistryRepository.Provider> getProvider(@PathVariable String id) {
        ProviderRegistryRepository.Provider provider = providers.findProvider(UUID.fromString(id));
        if (provider == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(provider);
    }

    @GetMapping
    public ResponseEntity<java.util.List<ProviderRegistryRepository.Provider>> listProviders(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String cursor) {
        java.util.List<ProviderRegistryRepository.Provider> providersList =
                providers.findProvidersByOrganization(organizationId, size, cursor);
        return ResponseEntity.ok(providersList);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateProviderStatus(@PathVariable String id,
                                                     @RequestParam String status) {
        int updated = providers.updateProviderStatus(UUID.fromString(id), status);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
