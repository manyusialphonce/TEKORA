package tz.tekora.api.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.UUID;

/**
 * Verifies provider registry repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class ProviderRegistryRepositoryTest {

    @Autowired
    private ProviderRegistryRepository providers;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createProviderAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ProviderRegistryRepository.Provider provider = providers.createProvider(
                new ProviderRegistryRepository.ProviderInput(
                        orgId, "Test Hosting Co", "hosting", "prospect",
                        "us-east-1", "contact@testhosting.example", "Test provider"));

        assertNotNull(provider.id());
        assertEquals("prospect", provider.status());
        assertEquals(orgId, provider.organizationId());
        assertEquals("hosting", provider.providerType());
    }

    @Test
    void findMissingProviderReturnsNull() {
        assertNull(providers.findProvider(UUID.randomUUID()));
    }

    @Test
    void updateProviderStatus() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ProviderRegistryRepository.Provider provider = providers.createProvider(
                new ProviderRegistryRepository.ProviderInput(
                        orgId, "Test Hosting Co", "hosting", "prospect",
                        "us-east-1", null, null));

        int statusUpdated = providers.updateProviderStatus(provider.id(), "active");
        assertEquals(1, statusUpdated);

        ProviderRegistryRepository.Provider updated = providers.findProvider(provider.id());
        assertEquals("active", updated.status());
    }
}
