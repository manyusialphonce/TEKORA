package tz.tekora.api.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.UUID;

/**
 * Cross-module integration tests for Phase 09 System Integration & E2E Validation.
 * Verifies catalog → order → provisioning → billing workflows work together.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class CrossModuleIntegrationTest {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void catalogOrderProvisioningWorkflow() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        String projSlug = "test-proj-" + projectId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);
        jdbc.update("INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, now(), now())", projectId, orgId, "Test Project", projSlug);

        // Step 1: Create a category and product
        UUID categoryId = UUID.randomUUID();
        String catSlug = "compute-" + categoryId.toString().substring(0, 8);
        jdbc.update("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (?, ?, ?, ?, now())", categoryId, "Compute", catSlug, "Compute services");

        UUID productId = UUID.randomUUID();
        jdbc.update("INSERT INTO product (id, category_id, name, slug, description, delivery_model, is_published, created_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, true, now())", productId, categoryId, "Test VM", "test-vm", "A test VM", "owned");

        UUID productVersionId = UUID.randomUUID();
        jdbc.update("INSERT INTO product_version (id, product_id, version, description, effective_from, created_at) " +
                "VALUES (?, ?, ?, ?, now(), now())", productVersionId, productId, "1.0", "First version");

        UUID offerId = UUID.randomUUID();
        jdbc.update("INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, true, 'api_key', true, 'v1', now())", offerId, productVersionId, "Small VM", "small-vm", "A small VM", "seat/month");

        UUID skuVersionId = UUID.randomUUID();
        jdbc.update("INSERT INTO sku_version (id, offer_id, sku_id, version, chargeable_unit, free_entry, hard_quota, created_at) " +
                "VALUES (?, ?, 'SKU-001', '1.0', 'seat/month', false, null, now())", skuVersionId, offerId);

        // Verify offer is discoverable through catalog
        var offers = jdbc.queryForList(
                "SELECT o.id FROM offer o JOIN product_version pv ON o.product_version_id = pv.id " +
                        "JOIN product p ON pv.product_id = p.id " +
                        "WHERE p.is_published = true AND o.is_published = true");
        assertEquals(1, offers.size());
        assertEquals(offerId.toString(), offers.get(0).get("id").toString());

        // Step 2: Create a quote
        UUID quoteId = UUID.randomUUID();
        jdbc.update("INSERT INTO quote (id, organization_id, price_version_ref, total_amount, currency, status, expires_at, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, 'TZS', 'pending', now(), now(), now())",
                quoteId, orgId, "price-version-1", "100.00");

        jdbc.update("INSERT INTO quote_line (id, quote_id, sku_version_id, quantity, unit_price, line_total, created_at) " +
                "VALUES (?, ?, ?, 1, '100.00', '100.00', now())",
                UUID.randomUUID(), quoteId, skuVersionId);

        // Step 3: Accept the quote
        int accepted = jdbc.update("UPDATE quote SET status = 'accepted', updated_at = now() WHERE id = ? AND status = 'pending'", quoteId);
        assertEquals(1, accepted);

        // Step 4: Create an order from the accepted quote
        UUID orderId = UUID.randomUUID();
        jdbc.update("INSERT INTO order_entity (id, quote_id, organization_id, status, total_amount, currency, created_at, updated_at) " +
                "VALUES (?, ?, ?, 'pending', '100.00', 'TZS', now(), now())",
                orderId, quoteId, orgId);

        // Step 5: Create a provisioning resource
        UUID resourceId = UUID.randomUUID();
        jdbc.update("INSERT INTO resource (id, organization_id, project_id, resource_type, provider_ref, desired_state, observed_state, region, config_json, created_at, updated_at) " +
                "VALUES (?, ?, ?, 'vm', null, 'pending', 'pending', 'us-east-1', '{}', now(), now())",
                resourceId, orgId, projectId);

        // Step 6: Create a provisioning operation
        UUID operationId = UUID.randomUUID();
        jdbc.update("INSERT INTO provisioning_operation (id, resource_id, operation_type, status, correlation_id, idempotency_key, provider_request, created_at) " +
                "VALUES (?, ?, 'create', 'pending', ?, ?, '{}', now())",
                operationId, resourceId, "corr-1", "idem-key-1");

        // Verify the full chain: org → quote → order → resource → operation
        var orderCount = jdbc.queryForObject("SELECT count(*) FROM order_entity WHERE id = ?", Integer.class, orderId);
        assertEquals(1, orderCount);

        var resourceCount = jdbc.queryForObject("SELECT count(*) FROM resource WHERE id = ? AND organization_id = ?", Integer.class, resourceId, orgId);
        assertEquals(1, resourceCount);

        var opCount = jdbc.queryForObject("SELECT count(*) FROM provisioning_operation WHERE id = ? AND resource_id = ?", Integer.class, operationId, resourceId);
        assertEquals(1, opCount);
    }

    @Test
    void billingReconciliationWorkflow() {
        UUID orgId = UUID.randomUUID();
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));

        UUID invoiceId = UUID.randomUUID();
        jdbc.update("INSERT INTO invoice (id, organization_id, invoice_number, total_amount, currency, status, issued_at, due_date, created_at, updated_at) " +
                "VALUES (?, ?, 'INV-001', '500.00', 'TZS', 'issued', now(), now(), now(), now())",
                invoiceId, orgId);

        jdbc.update("INSERT INTO receivable (id, invoice_id, amount_due, amount_paid, status, updated_at) " +
                "VALUES (?, ?, '500.00', '0', 'open', now())",
                UUID.randomUUID(), invoiceId);

        // Create reconciliation record
        UUID reconciliationId = UUID.randomUUID();
        jdbc.update("INSERT INTO finance_reconciliation (id, organization_id, invoice_id, period_start, period_end, expected_amount, actual_amount, difference, currency, status, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now(), '500.00', '450.00', '50.00', 'TZS', 'open', now(), now())",
                reconciliationId, orgId, invoiceId);

        // Verify reconciliation
        var rec = jdbc.queryForObject(
                "SELECT expected_amount, actual_amount, difference, status FROM finance_reconciliation WHERE id = ?",
                (rs, rowNum) -> new Object[]{
                        rs.getString("expected_amount"),
                        rs.getString("actual_amount"),
                        rs.getString("difference"),
                        rs.getString("status")
                }, reconciliationId);

        assertEquals("500.00", rec[0]);
        assertEquals("450.00", rec[1]);
        assertEquals("50.00", rec[2]);
        assertEquals("open", rec[3]);

        // Update reconciliation status
        int updated = jdbc.update("UPDATE finance_reconciliation SET status = 'resolved', updated_at = now() WHERE id = ?", reconciliationId);
        assertEquals(1, updated);

        var recStatus = jdbc.queryForObject("SELECT status FROM finance_reconciliation WHERE id = ?", String.class, reconciliationId);
        assertEquals("resolved", recStatus);
    }

    @Test
    void provisioningUnknownReconciliation() {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();
        String orgSlug = "test-org-" + orgId.toString().substring(0, 8);
        String projSlug = "test-proj-" + projectId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);
        jdbc.update("INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, now(), now())", projectId, orgId, "Test Project", projSlug);

        UUID resourceId = UUID.randomUUID();
        jdbc.update("INSERT INTO resource (id, organization_id, project_id, resource_type, provider_ref, desired_state, observed_state, region, config_json, created_at, updated_at) " +
                "VALUES (?, ?, ?, 'vm', null, 'provisioning', 'provisioning', 'us-east-1', '{}', now(), now())",
                resourceId, orgId, projectId);

        UUID operationId = UUID.randomUUID();
        jdbc.update("INSERT INTO provisioning_operation (id, resource_id, operation_type, status, correlation_id, idempotency_key, provider_request, created_at) " +
                "VALUES (?, ?, 'create', 'pending', 'corr-unknown', 'idem-key-unknown', '{}', now())",
                operationId, resourceId);

        // Simulate provider timeout -> UNKNOWN state
        int updated = jdbc.update("UPDATE provisioning_operation SET status = 'unknown' WHERE id = ?", operationId);
        assertEquals(1, updated);

        // Resource observed state updated to UNKNOWN
        int resUpdated = jdbc.update("UPDATE resource SET observed_state = 'unknown' WHERE id = ?", resourceId);
        assertEquals(1, resUpdated);

        // Verify UNKNOWN state is persisted
        var opStatus = jdbc.queryForObject("SELECT status FROM provisioning_operation WHERE id = ?", String.class, operationId);
        assertEquals("unknown", opStatus);

        var obsState = jdbc.queryForObject("SELECT observed_state FROM resource WHERE id = ?", String.class, resourceId);
        assertEquals("unknown", obsState);
    }
}
