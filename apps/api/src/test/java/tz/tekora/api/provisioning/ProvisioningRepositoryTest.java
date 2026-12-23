package tz.tekora.api.provisioning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        String projectSlug = "test-project-" + projectId.toString().substring(0, 8);

        // Create organization first (required by FK chain)
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", orgSlug);

        // Create project first (required by FK constraint)
        jdbc.update(
                "INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                projectId, orgId, "Test Project", projectSlug);

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{\"cpu\": 2}"));

        assertNotNull(resource.id());
        assertEquals("pending", resource.desiredState());
        assertEquals("pending", resource.observedState());

        ProvisioningRepository.ProvisioningOperation op = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-create-op-1",
                        "{\"cpu\": 2}"));

        assertNotNull(op.id());
        assertEquals("pending", op.status());
        assertEquals("idem-key-create-op-1", op.idempotencyKey());

        // Idempotency: same key returns existing operation
        ProvisioningRepository.ProvisioningOperation op2 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-create-op-1",
                        "{\"cpu\": 2}"));
        assertEquals(op.id(), op2.id());
    }

    @Test
    void updateOperationStatus() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        String projectSlug = "test-project-" + projectId.toString().substring(0, 8);

        // Create organization first (required by FK chain)
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", orgSlug);

        // Create project first (required by FK constraint)
        jdbc.update(
                "INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                projectId, orgId, "Test Project", projectSlug);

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

    @Test
    void idempotencySameKeySamePayloadReturnsExisting() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();

        // Create organization first (required by FK chain)
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));

        // Create project first (required by FK constraint)
        jdbc.update(
                "INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                projectId, orgId, "Test Project", "test-project-" + projectId.toString().substring(0, 8));

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{}"));

        ProvisioningRepository.ProvisioningOperation op1 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-same",
                        "{\"cpu\": 2}"));

        // Same key, same payload: must return the existing operation.
        ProvisioningRepository.ProvisioningOperation op2 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-same",
                        "{\"cpu\": 2}"));

        assertEquals(op1.id(), op2.id());
        assertEquals("pending", op2.status());
    }

    @Test
    void idempotencySameKeyDifferentPayloadIsRejected() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();

        // Create organization first (required by FK chain)
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));

        // Create project first (required by FK constraint)
        jdbc.update(
                "INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                projectId, orgId, "Test Project", "test-project-" + projectId.toString().substring(0, 8));

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{}"));

        provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-conflict",
                        "{\"cpu\": 2}"));

        // Same key, different payload: must be rejected.
        IllegalStateException ex = assertThrows(IllegalStateException.class, () ->
                provisioning.createOperation(
                        new ProvisioningRepository.OperationInput(
                                resource.id(), "create", "corr-2", "idem-key-conflict",
                                "{\"cpu\": 4}")));

        assertTrue(ex.getMessage().contains("idem-key-conflict"));
        assertTrue(ex.getMessage().contains("different request payload"));
    }

    @Test
    void idempotencyWhitespaceNormalized() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();

        // Create organization first (required by FK chain)
        jdbc.update(
                "INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, now(), now())",
                orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));

        // Create project first (required by FK constraint)
        jdbc.update(
                "INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                        "VALUES (?, ?, ?, ?, now(), now())",
                projectId, orgId, "Test Project", "test-project-" + projectId.toString().substring(0, 8));

        ProvisioningRepository.Resource resource = provisioning.createResource(
                new ProvisioningRepository.ResourceInput(
                        orgId, projectId, "vm", "us-east-1", "{}"));

        ProvisioningRepository.ProvisioningOperation op1 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-ws",
                        "{\"cpu\": 2}"));

        // Same logical payload with different whitespace: must return existing.
        ProvisioningRepository.ProvisioningOperation op2 = provisioning.createOperation(
                new ProvisioningRepository.OperationInput(
                        resource.id(), "create", "corr-1", "idem-key-ws",
                        "  {\"cpu\": 2}  "));

        assertEquals(op1.id(), op2.id());
    }
}
