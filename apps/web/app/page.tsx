import Link from "next/link";

export default function Home() {
  return (
    <main id="main-content">
      <header>
        <p className="brand">TEKORA · Technology, Connected.</p>
        <h1>Developer Hub</h1>
        <p className="lead">
          Discover, test and integrate with TEKORA APIs. Browse the catalog, read
          documentation, try API calls in the sandbox explorer, and download SDK code
          samples.
        </p>
      </header>

      <section aria-labelledby="discover-heading">
        <h2 id="discover-heading">Discover APIs</h2>
        <p>Browse the TEKORA service catalog to find APIs, products and offers.</p>
        <Link href="/catalog" aria-label="Browse the TEKORA API catalog" style={{ display: "inline-block", padding: "0.75rem 1.5rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontWeight: 500 }}>
          Browse Catalog →
        </Link>
      </section>

      <section aria-labelledby="docs-heading">
        <h2 id="docs-heading">API Documentation</h2>
        <p>Read interactive API documentation, quickstarts and integration guides.</p>
        <Link href="/docs" style={{ display: "inline-block", padding: "0.75rem 1.5rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontWeight: 500 }}>
          View Docs →
        </Link>
      </section>

      <section aria-labelledby="explorer-heading">
        <h2 id="explorer-heading">API Explorer</h2>
        <p>Make live API calls against the sandbox environment. Test requests, inspect
          responses and iterate quickly.</p>
        <Link href="/developer/api-explorer" style={{ display: "inline-block", padding: "0.75rem 1.5rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontWeight: 500 }}>
          Open Explorer →
        </Link>
      </section>

      <section aria-labelledby="sdks-heading">
        <h2 id="sdks-heading">SDKs & Code Samples</h2>
        <p>Download SDK code samples for Java, Node.js, Python, .NET and PHP.</p>
        <Link href="/developer/sdks" style={{ display: "inline-block", padding: "0.75rem 1.5rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontWeight: 500 }}>
          View SDKs →
        </Link>
      </section>

      <section aria-labelledby="webhooks-heading">
        <h2 id="webhooks-heading">Webhooks & Sandbox</h2>
        <p>Learn about webhook signing, delivery, retry and sandbox testing.</p>
        <Link href="/developer/webhooks" style={{ display: "inline-block", padding: "0.75rem 1.5rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontWeight: 500 }}>
          Read Docs →
        </Link>
      </section>
    </main>
  );
}