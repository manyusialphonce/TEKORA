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
 * Verifies support case repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class SupportRepositoryTest {

    @Autowired
    private SupportRepository support;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createCaseAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        SupportRepository.SupportCase caseItem = support.createCase(
                new SupportRepository.SupportCaseInput(
                        orgId, "VM not starting", "My VM won't start after provisioning",
                        "high", "open", "technical", null));

        assertNotNull(caseItem.id());
        assertNotNull(caseItem.caseNumber());
        assertEquals("open", caseItem.status());
        assertEquals(orgId, caseItem.organizationId());
        assertEquals("TCK-", caseItem.caseNumber().substring(0, 4));
    }

    @Test
    void findMissingCaseReturnsNull() {
        assertNull(support.findCase(UUID.randomUUID()));
    }

    @Test
    void updateCaseStatus() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        SupportRepository.SupportCase caseItem = support.createCase(
                new SupportRepository.SupportCaseInput(
                        orgId, "Test Issue", "A test issue", "medium", "open",
                        "technical", null));

        int updated = support.updateCaseStatus(caseItem.id(), "resolved");
        assertEquals(1, updated);

        SupportRepository.SupportCase updatedCase = support.findCase(caseItem.id());
        assertEquals("resolved", updatedCase.status());
        assertNotNull(updatedCase.resolvedAt());
    }
}
