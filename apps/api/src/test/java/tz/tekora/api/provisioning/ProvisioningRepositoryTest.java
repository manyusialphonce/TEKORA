package tz.tekora.api.provisioning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

/**
 * Verifies provisioning repository against H2 test database.
 * Idempotent operations with UNKNOWN state handling.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class ProvisioningRepositoryTest {

    @Autowired
    private ProvisioningRepository provisioning;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createResourceAndOperation() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{\"cpu\": 2}"));

        assertNotNull(resource.id());
        assertEquals("pending", resource.desiredState());
        assertEquals("pending", resource.observedState());

        ProvisioningRepository.ProvisioningOperation op = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-1",
                        "{\"cpu\": 2}"));

        assertNotNull(op.id());
        assertEquals("pending", op.status());
        assertEquals("idem-key-1", op.idempotencyKey());

        // Idempotency: same key returns existing operation
        ProvisioningRepository.ProvisioningOperation op2 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-1",
                        "{\"cpu\": 2}"));
        assertEquals(op.id(), op2.id());
    }

    @Test
    void updateOperationStatus() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{}"));

        ProvisioningRepository.ProvisioningOperation op = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-2", "idem-key-2", "{}"));

        int updated = provisioning.updateOperationStatus(
                op.id(), "unknown", null, "provider timeout");
        assertEquals(1, updated);

        // Update resource observed state to match
        int resUpdated = provisioning.updateResourceObservedState(
                resource.id(), "unknown");
        assertEquals(1, resUpdated);

        ProvisioningRepository.Resource updatedResource = provisioning.findResource(resource.id());
        assertEquals("unknown", updatedResource.observedState());
    }

    @Test
    void findMissingResourceReturnsNull() {
        assertNull(provisioning.findResource(UUID.randomUUID()));
    }

    @Test
    void findMissingOperationReturnsNull() {
        assertNull(provisioning.findOperation(UUID.randomUUID()));
    }
}
