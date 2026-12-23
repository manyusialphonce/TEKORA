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

import java.time.Instant;
import java.util.UUID;

/**
 * Verifies finance reconciliation repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class FinanceReconciliationRepositoryTest {

    @Autowired
    private FinanceReconciliationRepository reconciliation;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createReconciliationAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        FinanceReconciliationRepository.FinanceReconciliation rec =
                reconciliation.createReconciliation(
                        new FinanceReconciliationRepository.FinanceReconciliationInput(
                                orgId, null,
                                Instant.parse("2026-12-01T00:00:00Z"),
                                Instant.parse("2026-12-31T23:59:59Z"),
                                "1000.00", "950.00", "TZS", "open",
                                "December reconciliation"));

        assertNotNull(rec.id());
        assertEquals(orgId, rec.organizationId());
        assertEquals("1000.00", rec.expectedAmount());
        assertEquals("950.00", rec.actualAmount());
        assertEquals("50.00", rec.difference());
        assertEquals("open", rec.status());
    }

    @Test
    void findMissingReconciliationReturnsNull() {
        assertNull(reconciliation.findReconciliation(UUID.randomUUID()));
    }

    @Test
    void updateReconciliationStatus() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        FinanceReconciliationRepository.FinanceReconciliation rec =
                reconciliation.createReconciliation(
                        new FinanceReconciliationRepository.FinanceReconciliationInput(
                                orgId, null,
                                Instant.parse("2026-12-01T00:00:00Z"),
                                Instant.parse("2026-12-31T23:59:59Z"),
                                "1000.00", "1000.00", "TZS", "open",
                                null));

        int updated = reconciliation.updateReconciliationStatus(rec.id(), "resolved");
        assertEquals(1, updated);

        FinanceReconciliationRepository.FinanceReconciliation resolved =
                reconciliation.findReconciliation(rec.id());
        assertEquals("resolved", resolved.status());
    }
}
