"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface ApprovalRequest {
  id: string;
  organizationId: string;
  requesterId: string;
  approverId: string | null;
  requestType: string;
  title: string;
  description: string | null;
  status: string;
  decisionReason: string | null;
  decidedAt: string | null;
  createdAt: string;
  updatedAt: string;
}

export default function ApprovalsPage() {
  const [items, setItems] = useState<ApprovalRequest[]>([]);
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
        `http://localhost:8080/api/v1/approvals?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to load approvals");
      const data: ApprovalRequest[] = await res.json();
      setItems(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createRequest() {
    const title = prompt("Enter approval request title:");
    if (!title) return;
    const requestType = prompt("Enter request type (provisioning/billing/support/provider/other):") || "other";
    const description = prompt("Enter description:") || "";
    const requesterId = prompt("Enter requester ID:") || "user-1";

    try {
      const res = await fetch("http://localhost:8080/api/v1/approvals", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          organizationId: orgId,
          requesterId,
          approverId: null,
          requestType,
          title,
          description,
          status: "pending",
        }),
      });
      if (!res.ok) throw new Error("Failed to create approval request");
      await loadItems();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    }
  }

  async function decideRequest(id: string, decision: string) {
    const approverId = prompt("Enter your approver ID:") || "approver-1";
    const reason = prompt("Enter decision reason:") || "";
    try {
      const res = await fetch(`http://localhost:8080/api/v1/approvals/${id}/decide`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ approverId, status: decision, reason }),
      });
      if (!res.ok) throw new Error("Failed to record decision");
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
        <h1>Approvals</h1>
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
        <h1>Approvals</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading approvals: {error}</p>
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
      <h1>Approvals</h1>
      <p>Review and approve consequential operations. Enter your organization ID to view requests.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => setOrgId(e.target.value)}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
        <button
          onClick={createRequest}
          disabled={!orgId}
          style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
        >
          Create Approval Request
        </button>
      </div>

      {items.length === 0 ? (
        <p>No approval requests found.</p>
      ) : (
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Title</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Status</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Requester</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.title}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.requestType}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.status}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.requesterId}</td>
                <td style={{ padding: "0.5rem" }}>
                  {item.status === "pending" ? (
                    <div style={{ display: "flex", gap: "0.25rem" }}>
                      <button
                        onClick={() => decideRequest(item.id, "approved")}
                        style={{ padding: "0.25rem 0.5rem", background: "rgba(6, 118, 71, 0.1)", color: "var(--tekora-success)", border: "1px solid var(--tekora-success)", borderRadius: "0.25rem", cursor: "pointer", fontSize: "0.75rem" }}
                      >
                        Approve
                      </button>
                      <button
                        onClick={() => decideRequest(item.id, "rejected")}
                        style={{ padding: "0.25rem 0.5rem", background: "rgba(180, 35, 24, 0.1)", color: "var(--tekora-danger)", border: "1px solid var(--tekora-danger)", borderRadius: "0.25rem", cursor: "pointer", fontSize: "0.75rem" }}
                      >
                        Reject
                      </button>
                    </div>
                  ) : (
                    <span style={{ fontSize: "0.75rem", color: "var(--tekora-muted)" }}>{item.status}</span>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </main>
  );
}
