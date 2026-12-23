"use client";

import Link from "next/link";

export default function OperationsDashboardPage() {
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
      <h1>Internal Operations</h1>
      <p>Manage work queues, approvals, support cases, provider registry, audit logs, and finance reconciliation.</p>

      <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fill, minmax(280px, 1fr))", gap: "1.5rem", marginTop: "2rem" }}>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Work Queues</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>View and manage internal work items across all queues.</p>
          <Link href="/operations/queue" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Work Queues →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Approvals</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Review and approve consequential operations.</p>
          <Link href="/operations/approvals" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Approvals →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Support Cases</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Manage customer support tickets and cases.</p>
          <Link href="/operations/support" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Support →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Provider Registry</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Register and track provider metadata and capabilities.</p>
          <Link href="/operations/providers" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Providers →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Audit Logs</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Review append-only operational audit records.</p>
          <Link href="/operations/audit" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Audit Logs →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Finance Reconciliation</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Reconcile billing against expected amounts.</p>
          <Link href="/operations/reconciliation" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Open Reconciliation →
          </Link>
        </section>
      </div>
    </main>
  );
}
