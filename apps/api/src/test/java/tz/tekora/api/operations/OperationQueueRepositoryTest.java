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
 * Verifies operation queue repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class OperationQueueRepositoryTest {

    @Autowired
    private OperationQueueRepository queue;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createItemAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        OperationQueueRepository.QueueItem item = queue.createItem(
                new OperationQueueRepository.QueueItemInput(
                        orgId, "provisioning", "high", "pending",
                        "Test VM provisioning", "Provision a test VM", null, null, null));

        assertNotNull(item.id());
        assertEquals("pending", item.status());
        assertEquals("high", item.priority());
        assertEquals(orgId, item.organizationId());
    }

    @Test
    void findMissingItemReturnsNull() {
        assertNull(queue.findItem(UUID.randomUUID()));
    }

    @Test
    void updateItemStatus() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        OperationQueueRepository.QueueItem item = queue.createItem(
                new OperationQueueRepository.QueueItemInput(
                        orgId, "provisioning", "medium", "pending",
                        "Test Item", "A test item", null, null, null));

        int updated = queue.updateItemStatus(item.id(), "completed");
        assertEquals(1, updated);

        OperationQueueRepository.QueueItem updatedItem = queue.findItem(item.id());
        assertEquals("completed", updatedItem.status());
    }

    @Test
    void findItemsByOrganization() {
        UUID orgId = UUID.randomUUID();
        UUID otherOrgId = UUID.randomUUID();
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", "test-org");
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", otherOrgId, "Other Org", "other-org");

        queue.createItem(new OperationQueueRepository.QueueItemInput(
                orgId, "provisioning", "high", "pending", "Item 1", "First item", null, null, null));
        queue.createItem(new OperationQueueRepository.QueueItemInput(
                orgId, "support", "low", "pending", "Item 2", "Second item", null, null, null));
        queue.createItem(new OperationQueueRepository.QueueItemInput(
                otherOrgId, "provisioning", "medium", "pending", "Item 3", "Other org item", null, null, null));

        java.util.List<OperationQueueRepository.QueueItem> items =
                queue.findItemsByOrganization(orgId, 20, null);
        assertEquals(2, items.size());
    }
}
