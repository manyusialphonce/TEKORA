"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface Provider {
  id: string;
  organizationId: string;
  providerName: string;
  providerType: string;
  status: string;
  region: string | null;
  contactEmail: string | null;
  notes: string | null;
  createdAt: string;
  updatedAt: string;
}

export default function ProvidersPage() {
  const [items, setItems] = useState<Provider[]>([]);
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
        `http://localhost:8080/api/v1/providers?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to load providers");
      const data: Provider[] = await res.json();
      setItems(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createProvider() {
    const name = prompt("Enter provider name:");
    if (!name) return;
    const type = prompt("Enter provider type (domain/hosting/payment/email/sms/cloud/other):") || "other";
    const status = prompt("Enter status (prospect/active/inactive/suspended):") || "prospect";
    const region = prompt("Enter region:") || "";
    const contactEmail = prompt("Enter contact email:") || "";

    try {
      const res = await fetch("http://localhost:8080/api/v1/providers", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          organizationId: orgId,
          providerName: name,
          providerType: type,
          status,
          region: region || null,
          contactEmail: contactEmail || null,
          notes: null,
        }),
      });
      if (!res.ok) throw new Error("Failed to create provider");
      await loadItems();
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    }
  }

  async function updateStatus(id: string, status: string) {
    try {
      const res = await fetch(`http://localhost:8080/api/v1/providers/${id}/status`, {
        method: "PATCH",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ status }),
      });
      if (!res.ok) throw new Error("Failed to update provider status");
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
        <h1>Provider Registry</h1>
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
        <h1>Provider Registry</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading providers: {error}</p>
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
      <h1>Provider Registry</h1>
      <p>Register and track provider metadata. No credentials or live integrations stored. Enter your organization ID to view providers.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => setOrgId(e.target.value)}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
        <button
          onClick={createProvider}
          disabled={!orgId}
          style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
        >
          Register Provider
        </button>
      </div>

      {items.length === 0 ? (
        <p>No providers found.</p>
      ) : (
        <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
          <thead>
            <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Name</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Type</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Status</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Region</th>
              <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {items.map((item) => (
              <tr key={item.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.providerName}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.providerType}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.status}</td>
                <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{item.region || "—"}</td>
                <td style={{ padding: "0.5rem" }}>
                  <select
                    onChange={(e) => updateStatus(item.id, e.target.value)}
                    value={item.status}
                    style={{ padding: "0.25rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem", fontSize: "0.75rem" }}
                  >
                    <option value="prospect">Prospect</option>
                    <option value="active">Active</option>
                    <option value="inactive">Inactive</option>
                    <option value="suspended">Suspended</option>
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
