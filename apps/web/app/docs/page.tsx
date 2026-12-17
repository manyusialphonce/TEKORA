import Link from "next/link";

export default function DocsPage() {
  return (
    <main>
      <nav>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <Link href="/catalog" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          API Catalog
        </Link>
      </nav>
      <h1>API Documentation</h1>
      <p>Browse the TEKORA API reference. All endpoints are prefixed with <code>/api/v1</code>.</p>

      <section style={{ marginTop: "2rem" }}>
        <h2>Catalog API</h2>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Endpoint</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Method</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>GET /api/v1/catalog/categories</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>List service categories with pagination.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>GET /api/v1/catalog/products</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>List products, optionally filtered by category.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>GET /api/v1/catalog/offers</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>List offers, optionally filtered by product.</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Orders API</h2>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Endpoint</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Method</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/quotes</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Create an immutable quote snapshot.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/quotes/" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Retrieve a quote by ID.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/quotes/&#123;id&#125;/accept</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Accept a pending quote.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/quotes/&#123;id&#125;/reject</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Reject a pending quote.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/orders</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Create an order from an accepted quote.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/orders/" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Retrieve an order by ID.</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Provisioning API</h2>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Endpoint</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Method</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/resources</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Create a resource (desired state only).</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/resources/" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Retrieve a resource by ID.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/resources/&#123;id&#125;/operations</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Create an idempotent provisioning operation.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/resources/" + "{" + "id" + "}" + "/operations/" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Retrieve a provisioning operation.</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Billing API</h2>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Endpoint</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Method</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/invoices</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Create an invoice with immutable line snapshots.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/invoices/" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Retrieve an invoice by ID.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>{"GET /api/v1/invoices?organizationId=" + "{" + "id" + "}"}</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>GET</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>List invoices for an organization.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/invoices/&#123;id&#125;/suspend</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Suspend an issued invoice.</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>POST /api/v1/invoices/&#123;id&#125;/cancel</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>POST</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Cancel an issued/overdue invoice.</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Rate Limits & Idempotency</h2>
        <ul style={{ marginTop: "0.5rem" }}>
          <li>All mutating endpoints require an idempotency key to prevent duplicate operations.</li>
          <li>Same idempotency key with a different payload is rejected.</li>
          <li>Same idempotency key with the same payload returns the existing result.</li>
          <li>Unknown provider outcomes are marked as UNKNOWN and require reconciliation before retry.</li>
        </ul>
      </section>
    </main>
  );
}