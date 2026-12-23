"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface AuditEntry {
  id: string;
  organizationId: string;
  actorId: string;
  actorRole: string | null;
  action: string;
  targetType: string;
  targetId: string | null;
  details: string | null;
  ipAddress: string | null;
  createdAt: string;
}

export default function AuditLogsPage() {
  const [items, setItems] = useState<AuditEntry[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [orgId, setOrgId] = useState("");

  useEffect(() => {
    loadItems();
  }, [orgId]);

  async function loadItems() {
    if (!orgId) {
      setLoading(false);
      return;
    }
    try {
      setLoading(true);
      const res = await fetch(
        `http://localhost:8080/api/v1/audit/logs?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to load audit logs");
      const data: AuditEntry[] = await res.json();
      setItems(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createEntry() {
    const action = prompt("Enter action (e.g., queue.create, approval.decide):");
    if (!action) return;
    const targetType = prompt("Enter target type (queue/approval/support/provider/other):") || "other";
    const targetId = prompt("Enter target ID (optional):") || null;
    const details = prompt("Enter details (optional):") || null;
    const actorId = prompt("Enter actor ID:") || "user-1";
    const actorRole = prompt("Enter actor role (optional):") || null;
    const ipAddress = prompt("Enter IP address (optional):") || null;

    try {
      const res = await fetch("http://localhost:8080/api/v1/audit/logs", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          organizationId: orgId,
          actorId,
          actorRole: actorRole || null,
          action,
          targetType,
          targetId: targetId || null,
          details: details || null,
          ipAddress: ipAddress || null,
        }),
      });
      if (!res.ok) throw new Error("Failed to create audit log entry");
      await loadItems();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    }
  }

  if (loading) {
    return (
      <main>
        <nav>
          <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
            TEKORA · Technology, Connected.
          </Link>
          <Link href="/operations" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
            ← Back to Operations
          </Link>
        </nav>
        <h1>Audit Logs</h1>
        <p>Loading…</p>
      </main>
    );
  }

  if (error) {
    return (
      <main>
        <nav>
          <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
            TEKORA · Technology, Connected.
          </Link>
          <Link href="/operations" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
            ← Back to Operations
          </Link>
        </nav>
        <h1>Audit Logs</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading audit logs: {error}</p>
      </main>
    );
  }

  return (
    <main>
      <nav>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <Link href="/operations" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          ← Back to Operations
        </Link>
      </nav>
      <h1>Audit Logs</h1>
      <p>Review append-only operational audit records. Enter your organization ID to view logs.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => setOrgId(e.target.value)}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
        <button
          onClick={createEntry}
          disabled={!orgId}
          style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
        >
          Create Audit Entry
        </button>
      </div>

      {items.length === 0 ? (
        <p>No audit entries found.</p>
      ) : (
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Action</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Target Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actor</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Time</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Details</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem", fontFamily: "monospace" }}>{item.action}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.targetType}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.actorId}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{new Date(item.createdAt).toLocaleString()}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.details || "—"}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </main>
  );
}
