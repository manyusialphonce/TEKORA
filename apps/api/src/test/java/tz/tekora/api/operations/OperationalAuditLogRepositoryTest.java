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
 * Verifies operational audit log repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class OperationalAuditLogRepositoryTest {

    @Autowired
    private OperationalAuditLogRepository audit;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createEntryAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        OperationalAuditLogRepository.AuditLogEntry entry = audit.createEntry(
                new OperationalAuditLogRepository.AuditLogEntryInput(
                        orgId, "user-1", "admin", "queue.create",
                        "queue", "queue-123", "Created queue item for VM provisioning",
                        "192.168.1.1"));

        assertNotNull(entry.id());
        assertEquals(orgId, entry.organizationId());
        assertEquals("queue.create", entry.action());
        assertEquals("admin", entry.actorRole());
    }

    @Test
    void findMissingEntryReturnsNull() {
        assertNull(audit.findEntry(UUID.randomUUID()));
    }

    @Test
    void findEntriesByOrganization() {
        UUID orgId = UUID.randomUUID();
        UUID otherOrgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        String otherOrgSlug = "test-org-" + otherOrgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", otherOrgId, "Other Org", otherOrgSlug);

        audit.createEntry(new OperationalAuditLogRepository.AuditLogEntryInput(
                orgId, "user-1", "admin", "queue.create", "queue", "q1", null, null));
        audit.createEntry(new OperationalAuditLogRepository.AuditLogEntryInput(
                orgId, "user-1", "admin", "approval.create", "approval", "a1", null, null));
        audit.createEntry(new OperationalAuditLogRepository.AuditLogEntryInput(
                otherOrgId, "user-2", "admin", "queue.create", "queue", "q2", null, null));

        java.util.List<OperationalAuditLogRepository.AuditLogEntry> entries =
                audit.findEntriesByOrganization(orgId, 20, null);
        assertEquals(2, entries.size());
    }
}
