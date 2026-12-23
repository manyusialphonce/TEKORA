"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface QueueItem {
  id: string;
  organizationId: string;
  queueType: string;
  priority: string;
  status: string;
  title: string;
  description: string | null;
  resourceId: string | null;
  correlationId: string | null;
  assignedTo: string | null;
  createdAt: string;
  updatedAt: string;
  completedAt: string | null;
}

export default function OperationsQueuePage() {
  const [items, setItems] = useState<QueueItem[]>([]);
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
        `http://localhost:8080/api/v1/operations/queue?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to load work queue");
      const data: QueueItem[] = await res.json();
      setItems(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createItem() {
    const title = prompt("Enter work item title:");
    if (!title) return;
    const queueType = prompt("Enter queue type (provisioning/support/billing/general):") || "general";
    const priority = prompt("Enter priority (low/medium/high/critical):") || "medium";
    const description = prompt("Enter description:") || "";

    try {
      const res = await fetch("http://localhost:8080/api/v1/operations/queue", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          organizationId: orgId,
          queueType,
          priority,
          status: "pending",
          title,
          description,
        }),
      });
      if (!res.ok) throw new Error("Failed to create work item");
      await loadItems();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    }
  }

  async function completeItem(id: string) {
    if (!confirm("Mark this work item as completed?")) return;
    try {
      const res = await fetch(`http://localhost:8080/api/v1/operations/queue/${id}/complete`, {
        method: "POST",
      });
      if (!res.ok) throw new Error("Failed to complete work item");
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
        <h1>Work Queues</h1>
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
        <h1>Work Queues</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading work queue: {error}</p>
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
      <h1>Work Queues</h1>
      <p>Manage internal work items. Enter your organization ID to view items.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => setOrgId(e.target.value)}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
        <button
          onClick={createItem}
          disabled={!orgId}
          style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
        >
          Create Work Item
        </button>
      </div>

      {items.length === 0 ? (
        <p>No work items found.</p>
      ) : (
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Title</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Priority</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Status</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Assigned To</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.title}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.queueType}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.priority}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.status}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.assignedTo || "—"}</td>
                <td style={{ padding: "0.5rem" }}>
                  {item.status === "pending" && (
                    <button
                      onClick={() => completeItem(item.id)}
                      style={{ padding: "0.25rem 0.5rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.25rem", cursor: "pointer", fontSize: "0.75rem" }}
                    >
                      Complete
                    </button>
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
