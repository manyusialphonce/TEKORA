"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface Reconciliation {
  id: string;
  organizationId: string;
  invoiceId: string | null;
  periodStart: string;
  periodEnd: string;
  expectedAmount: string;
  actualAmount: string;
  difference: string;
  currency: string;
  status: string;
  notes: string | null;
  createdAt: string;
  updatedAt: string;
}

export default function FinanceReconciliationPage() {
  const [items, setItems] = useState<Reconciliation[]>([]);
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
        `http://localhost:8080/api/v1/finance/reconciliation?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to load reconciliation records");
      const data: Reconciliation[] = await res.json();
      setItems(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createReconciliation() {
    const expectedAmount = prompt("Enter expected amount:");
    if (!expectedAmount) return;
    const actualAmount = prompt("Enter actual amount:") || "0";
    const periodStart = prompt("Enter period start (YYYY-MM-DD):") || "";
    const periodEnd = prompt("Enter period end (YYYY-MM-DD):") || "";
    const invoiceId = prompt("Enter invoice ID (optional):") || null;
    const currency = prompt("Enter currency (e.g., TZS):") || "TZS";
    const notes = prompt("Enter notes (optional):") || null;

    try {
      const res = await fetch("http://localhost:8080/api/v1/finance/reconciliation", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          organizationId: orgId,
          invoiceId: invoiceId || null,
          periodStart: periodStart ? new Date(periodStart).toISOString() : new Date().toISOString(),
          periodEnd: periodEnd ? new Date(periodEnd).toISOString() : new Date().toISOString(),
          expectedAmount,
          actualAmount,
          currency,
          status: "open",
          notes,
        }),
      });
      if (!res.ok) throw new Error("Failed to create reconciliation");
      await loadItems();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    }
  }

  async function updateStatus(id: string, status: string) {
    try {
      const res = await fetch(`http://localhost:8080/api/v1/finance/reconciliation/${id}/status`, {
        method: "PATCH",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ status }),
      });
      if (!res.ok) throw new Error("Failed to update reconciliation status");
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
        <h1>Finance Reconciliation</h1>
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
        <h1>Finance Reconciliation</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading reconciliation records: {error}</p>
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
      <h1>Finance Reconciliation</h1>
      <p>Reconcile billing against expected amounts. No payment processing or control numbers stored. Enter your organization ID to view records.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => setOrgId(e.target.value)}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
        <button
          onClick={createReconciliation}
          disabled={!orgId}
          style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
        >
          Create Reconciliation
        </button>
      </div>

      {items.length === 0 ? (
        <p>No reconciliation records found.</p>
      ) : (
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Period</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Expected</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actual</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Difference</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Status</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{new Date(item.periodStart).toLocaleDateString()} – {new Date(item.periodEnd).toLocaleDateString()}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.expectedAmount} {item.currency}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.actualAmount} {item.currency}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem", fontWeight: 600 }}>{item.difference} {item.currency}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>
                  <select
                    onChange={(e) => updateStatus(item.id, e.target.value)}
                    value={item.status}
                    style={{ padding: "0.25rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem", fontSize: "0.75rem" }}
                  >
                    <option value="open">Open</option>
                    <option value="resolved">Resolved</option>
                    <option value="under_review">Under Review</option>
                  </select>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </main>
  );
}
