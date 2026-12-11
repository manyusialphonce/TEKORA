package tz.tekora.api.billing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

/**
 * Verifies billing repository against H2 test database.
 * Immutable invoice line snapshots. No payment attempts.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class BillingRepositoryTest {

    @Autowired
    private BillingRepository billing;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void createInvoiceWithLines() {
        UUID orgId = UUID.randomUUID();
        Instant dueDate = Instant.now().plusSeconds(86400 * 30);

        BillingRepository.Invoice invoice = billing.createInvoice(
                new BillingRepository.InvoiceInput(
                        orgId, "500.00", "TZS", dueDate,
                        List.of(new BillingRepository.InvoiceLineInput(
                                "VM instance", 1, "500.00", "500.00", "price-v1"))));

        assertNotNull(invoice.id());
        assertNotNull(invoice.invoiceNumber());
        assertEquals("issued", invoice.status());
        assertEquals("500.00", invoice.totalAmount());

        // Invoice number should be unique and sequential
        assertTrue(invoice.invoiceNumber().startsWith("INV-"));
    }

    @Test
    void findInvoiceByNumber() {
        UUID orgId = UUID.randomUUID();
        Instant dueDate = Instant.now().plusSeconds(86400 * 30);

        BillingRepository.Invoice invoice = billing.createInvoice(
                new BillingRepository.InvoiceInput(
                        orgId, "300.00", "TZS", dueDate,
                        List.of(new BillingRepository.InvoiceLineInput(
                                "Storage", 10, "30.00", "300.00", "price-v2"))));

        BillingRepository.Invoice found = billing.findInvoiceByNumber(invoice.invoiceNumber());
        assertNotNull(found);
        assertEquals(invoice.id(), found.id());
    }

    @Test
    void suspendAndCancelInvoice() {
        UUID orgId = UUID.randomUUID();
        Instant dueDate = Instant.now().plusSeconds(86400 * 30);

        BillingRepository.Invoice invoice = billing.createInvoice(
                new BillingRepository.InvoiceInput(
                        orgId, "100.00", "TZS", dueDate, List.of()));

        assertEquals("issued", invoice.status());

        int suspended = billing.suspendInvoice(invoice.id());
        assertEquals(1, suspended);
        assertEquals("suspended", billing.findInvoice(invoice.id()).status());

        // Can't cancel a suspended invoice directly (only issued/overdue)
        int cancelled = billing.cancelInvoice(invoice.id());
        assertEquals(0, cancelled);
    }

    @Test
    void findInvoicesByOrganization() {
        UUID orgId = UUID.randomUUID();
        Instant dueDate = Instant.now().plusSeconds(86400 * 30);

        billing.createInvoice(new BillingRepository.InvoiceInput(
                orgId, "100.00", "TZS", dueDate, List.of()));
        billing.createInvoice(new BillingRepository.InvoiceInput(
                orgId, "200.00", "TZS", dueDate, List.of()));

        List<BillingRepository.Invoice> invoices = billing.findInvoicesByOrganization(orgId);
        assertEquals(2, invoices.size());
    }

    @Test
    void findMissingInvoiceReturnsNull() {
        assertNull(billing.findInvoice(UUID.randomUUID()));
    }
}
