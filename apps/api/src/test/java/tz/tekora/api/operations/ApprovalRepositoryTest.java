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
 * Verifies approval request repository against H2 test database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class ApprovalRepositoryTest {

    @Autowired
    private ApprovalRepository approvals;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createRequestAndFind() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ApprovalRepository.ApprovalRequest request = approvals.createRequest(
                new ApprovalRepository.ApprovalRequestInput(
                        orgId, "user-1", null, "provisioning",
                        "Approve VM creation", "Approve provisioning of a test VM", "pending"));

        assertNotNull(request.id());
        assertEquals("pending", request.status());
        assertEquals(orgId, request.organizationId());
        assertEquals("user-1", request.requesterId());
    }

    @Test
    void findMissingRequestReturnsNull() {
        assertNull(approvals.findRequest(UUID.randomUUID()));
    }

    @Test
    void decideRequest() {
        UUID orgId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);

        ApprovalRepository.ApprovalRequest request = approvals.createRequest(
                new ApprovalRepository.ApprovalRequestInput(
                        orgId, "user-1", null, "provisioning",
                        "Approve VM creation", "Approve provisioning", "pending"));

        int updated = approvals.decideRequest(request.id(), "approver-1", "approved", "Looks good");
        assertEquals(1, updated);

        ApprovalRepository.ApprovalRequest decided = approvals.findRequest(request.id());
        assertEquals("approved", decided.status());
        assertEquals("approver-1", decided.approverId());
        assertEquals("Looks good", decided.decisionReason());
        assertNotNull(decided.decidedAt());
    }
}
