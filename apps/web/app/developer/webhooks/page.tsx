import Link from "next/link";

export default function WebhooksPage() {
  return (
    <main>
      <nav>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <Link href="/" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          ← Back to Hub
        </Link>
      </nav>
      <h1>Webhooks &amp; Sandbox</h1>
      <p>Learn how to integrate with TEKORA webhooks and test in the sandbox environment.</p>

      <section style={{ marginTop: "2rem" }}>
        <h2>Webhook Signatures</h2>
        <p>All TEKORA webhook deliveries are signed using an HMAC-SHA256 signature. The signature is sent in the <code>Tekora-Signature</code> header and can be verified using your webhook secret key.</p>
        <pre style={{ background: "var(--tekora-bg)", padding: "0.75rem", borderRadius: "0.375rem", border: "1px solid var(--tekora-border)", overflow: "auto", marginTop: "0.5rem" }}>
Tekora-Signature: sha256=abc123...</pre>
        <p>To verify a webhook signature:</p>
        <ol style={{ marginTop: "0.5rem" }}>
          <li>Retrieve your webhook secret key from the Developer Hub.</li>
          <li>Compute HMAC-SHA256 of the raw request body using your webhook secret key.</li>
          <li>Compare the computed signature with the value in the <code>Tekora-Signature</code> header (stripping the <code>sha256=</code> prefix).</li>
          <li>Reject the request if signatures do not match.</li>
        </ol>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Webhook Delivery</h2>
        <p>Webhook events are delivered as JSON POST requests to your configured endpoint. All events include:</p>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Field</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Unique event identifier</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_type</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>string</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event type (e.g., <code>payment.status_observed</code>)</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>aggregate_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ID of the affected resource</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>occurred_at</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ISO-8601</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event occurrence timestamp</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>data</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>object</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event-specific payload data</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Webhook Delivery</h2>
        <p>Webhook events are delivered as JSON POST requests to your configured endpoint. All events include:</p>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Field</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Unique event identifier</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_type</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>string</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event type (e.g., <code>payment.status_observed</code>)</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>aggregate_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ID of the affected resource</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>occurred_at</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ISO-8601</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event occurrence timestamp</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>data</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>object</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event-specific payload data</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Webhook Delivery</h2>
        <p>Webhook events are delivered as JSON POST requests to your configured endpoint. All events include:</p>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Field</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Description</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Unique event identifier</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>event_type</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>string</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event type (e.g., <code>payment.status_observed</code>)</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>aggregate_id</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>UUID</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ID of the affected resource</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>occurred_at</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>ISO-8601</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event occurrence timestamp</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>data</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>object</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>Event-specific payload data</td>
            </tr>
          </tbody>
        </table>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Sandbox Environment</h2>
        <p>The TEKORA sandbox provides a simulated environment for testing API integrations without affecting live data:</p>
        <ul style={{ marginTop: "0.5rem" }}>
          <li>Sandbox credentials are separate from live credentials.</li>
          <li>All sandbox behavior is simulated—no real payments, no real provisioning.</li>
          <li>Sandbox events are labelled <strong>SIMULATED</strong> and must not be interpreted as real provider events.</li>
          <li>Sandbox rate limits are more generous than live limits.</li>
          <li>Sandbox data is reset periodically.</li>
        </ul>
        <p>To use the sandbox:</p>
        <ol style={{ marginTop: "0.5rem" }}>
          <li>Create a project in the Developer Hub.</li>
          <li>Enable sandbox mode for your project.</li>
          <li>Use sandbox API keys (distinct from live API keys).</li>
          <li>Point your integration to <code>https://sandbox-api.tekora.io/api/v1</code>.</li>
        </ol>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Rate Limits</h2>
        <p>API requests are rate-limited per tenant and endpoint:</p>
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Tier</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Requests per minute</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Requests per day</th>
            </tr>
          </thead>
          <tbody>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>Sandbox</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>100</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>10,000</td>
            </tr>
            <tr style={{ borderBottom: "1px solid var(--tekora-border)" }}>
              <td style={{ padding: "0.5rem", fontFamily: "monospace", fontSize: "0.875rem" }}>Live</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>1,000</td>
              <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>100,000</td>
            </tr>
          </tbody>
        </table>
        <p>Exceeding rate limits returns <code>429 Too Many Requests</code> with a <code>Retry-After</code> header indicating when to retry.</p>
      </section>
    </main>
  );
}