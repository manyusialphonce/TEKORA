package tz.tekora.api.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.UUID;

/**
 * Verifies provider capability repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class ProviderCapabilityRepositoryTest {

    @Autowired
    private ProviderRegistryRepository providers;

    @Autowired
    private ProviderCapabilityRepository capabilities;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createCapabilityAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ProviderRegistryRepository.Provider provider = providers.createProvider(
                new ProviderRegistryRepository.ProviderInput(
                        orgId, "Test Hosting Co", "hosting", "active",
                        "us-east-1", null, null));

        ProviderCapabilityRepository.ProviderCapability cap = capabilities.createCapability(
                new ProviderCapabilityRepository.ProviderCapabilityInput(
                        provider.id(), "VM Provisioning", "compute", true,
                        "us-east-1", "Supports VM provisioning"));

        assertNotNull(cap.id());
        assertEquals(provider.id(), cap.providerId());
        assertEquals("VM Provisioning", cap.capabilityName());
        assertTrue(cap.supported());
    }

    @Test
    void findMissingCapabilityReturnsNull() {
        assertNull(capabilities.findCapability(UUID.randomUUID()));
    }

    @Test
    void findCapabilitiesByProvider() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ProviderRegistryRepository.Provider provider = providers.createProvider(
                new ProviderRegistryRepository.ProviderInput(
                        orgId, "Test Hosting Co", "hosting", "active",
                        "us-east-1", null, null));

        capabilities.createCapability(new ProviderCapabilityRepository.ProviderCapabilityInput(
                provider.id(), "VM Provisioning", "compute", true, "us-east-1", null));
        capabilities.createCapability(new ProviderCapabilityRepository.ProviderCapabilityInput(
                provider.id(), "Backup", "storage", false, "us-east-1", null));

        java.util.List<ProviderCapabilityRepository.ProviderCapability> caps =
                capabilities.findCapabilitiesByProvider(provider.id());
        assertEquals(2, caps.size());
    }
}
