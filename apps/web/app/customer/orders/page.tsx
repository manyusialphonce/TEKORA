"use client";

import Link from "next/link";
import { useState, useEffect } from "react";

interface Order {
  id: string;
  quoteId: string;
  organizationId: string;
  status: string;
  totalAmount: string;
  currency: string;
  createdAt: string;
  updatedAt: string;
}

export default function CustomerOrdersPage() {
  const [orgId, setOrgId] = useState("");
  const [orders, setOrders] = useState<Order[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [newQuote, setNewQuote] = useState({
    organizationId: "",
    priceVersionRef: "",
    totalAmount: "",
    currency: "TZS",
    expiresAt: "",
    lines: [{ skuVersionId: "", quantity: 1, unitPrice: "", lineTotal: "" }],
  });

  async function loadOrders() {
    if (!orgId) {
      setOrders([]);
      return;
    }
    try {
      setLoading(true);
      const res = await fetch(
        `http://localhost:8080/api/v1/orders?organizationId=${encodeURIComponent(orgId)}&size=50`,
        { cache: "no-store" }
      );
      if (!res.ok) throw new Error("Failed to fetch orders");
      const data: Order[] = await res.json();
      setOrders(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Unknown error");
    } finally {
      setLoading(false);
    }
  }

  async function createQuote() {
    try {
      const res = await fetch("http://localhost:8080/api/v1/quotes", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(newQuote),
      });
      if (!res.ok) throw new Error("Failed to create quote");
      const quote = await res.json();
      // Auto-accept the quote
      const acceptRes = await fetch(
        `http://localhost:8080/api/v1/quotes/${quote.id}/accept`,
        { method: "POST" }
      );
      if (!acceptRes.ok) throw new Error("Failed to accept quote");
      // Create order from accepted quote
      const orderRes = await fetch(
        "http://localhost:8080/api/v1/orders",
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({ quoteId: quote.id, organizationId: newQuote.organizationId }),
        }
      );
      if (!orderRes.ok) throw new Error("Failed to create order");
      await loadOrders();
      setNewQuote({
        organizationId: newQuote.organizationId,
        priceVersionRef: "",
        totalAmount: "",
        currency: "TZS",
        expiresAt: "",
        lines: [{ skuVersionId: "", quantity: 1, unitPrice: "", lineTotal: "" }],
      });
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
          <Link href="/customer" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
            ← Back to Portal
          </Link>
        </nav>
        <h1>My Orders</h1>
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
          <Link href="/customer" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
            ← Back to Portal
          </Link>
        </nav>
        <h1>My Orders</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading orders: {error}</p>
      </main>
    );
  }

  return (
    <main>
      <nav>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <Link href="/customer" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          ← Back to Portal
        </Link>
      </nav>
      <h1>My Orders</h1>
      <p>Place orders and manage your TEKORA services.</p>

      <div style={{ marginBottom: "1rem", display: "flex", gap: "0.5rem", alignItems: "center" }}>
        <input
          type="text"
          placeholder="Organization ID"
          value={orgId}
          onChange={(e) => {
            setOrgId(e.target.value);
            setNewQuote({ ...newQuote, organizationId: e.target.value });
          }}
          style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
        />
      </div>

      <section style={{ marginBottom: "2rem" }}>
        <h2>Create Order</h2>
        <p>Create a quote and order for TEKORA services. Provide SKU version IDs and pricing from the catalog.</p>

        <div style={{ display: "flex", flexDirection: "column", gap: "1rem" }}>
          <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: "0.5rem" }}>
            <input
              type="text"
              placeholder="Price version ref"
              value={newQuote.priceVersionRef}
              onChange={(e) => setNewQuote({ ...newQuote, priceVersionRef: e.target.value })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
            <input
              type="text"
              placeholder="Total amount"
              value={newQuote.totalAmount}
              onChange={(e) => setNewQuote({ ...newQuote, totalAmount: e.target.value })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
          </div>
          <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: "0.5rem" }}>
            <input
              type="text"
              placeholder="Currency (e.g., TZS)"
              value={newQuote.currency}
              onChange={(e) => setNewQuote({ ...newQuote, currency: e.target.value })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
            <input
              type="text"
              placeholder="Expires at (ISO-8601)"
              value={newQuote.expiresAt}
              onChange={(e) => setNewQuote({ ...newQuote, expiresAt: e.target.value })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
          </div>
          <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr 1fr 1fr", gap: "0.5rem" }}>
            <input
              type="text"
              placeholder="SKU version ID"
              value={newQuote.lines[0].skuVersionId}
              onChange={(e) => setNewQuote({ ...newQuote, lines: [{ ...newQuote.lines[0], skuVersionId: e.target.value }] })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
            <input
              type="text"
              placeholder="Quantity"
              value={newQuote.lines[0].quantity}
              onChange={(e) => setNewQuote({ ...newQuote, lines: [{ ...newQuote.lines[0], quantity: Number(e.target.value) || 1 }] })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
            <input
              type="text"
              placeholder="Unit price"
              value={newQuote.lines[0].unitPrice}
              onChange={(e) => setNewQuote({ ...newQuote, lines: [{ ...newQuote.lines[0], unitPrice: e.target.value }] })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
            <input
              type="text"
              placeholder="Line total"
              value={newQuote.lines[0].lineTotal}
              onChange={(e) => setNewQuote({ ...newQuote, lines: [{ ...newQuote.lines[0], lineTotal: e.target.value }] })}
              style={{ padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontSize: "0.875rem" }}
            />
          </div>
          <button
            onClick={createQuote}
            disabled={!orgId || !newQuote.priceVersionRef || !newQuote.totalAmount || !newQuote.expiresAt || !newQuote.lines[0].skuVersionId}
            style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: !orgId ? "not-allowed" : "pointer", fontSize: "0.875rem" }}
          >
            Create Quote & Order
          </button>
        </div>
      </section>

      <section>
        <h2>Your Orders</h2>
        {orders.length === 0 ? (
          <p>No orders found.</p>
        ) : (
          <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "0.5rem" }}>
            <thead>
              <tr style={{ textAlign: "left", borderBottom: "1px solid var(--tekora-border)" }}>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Order ID</th>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Quote ID</th>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Status</th>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Total</th>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Currency</th>
                <th style={{ padding: "0.5rem", fontWeight: 600, fontSize: "0.875rem" }}>Created</th>
              </tr>
            </thead>
            <tbody>
              {orders.map((order) => (
                <tr key={order.id} style={{ borderBottom: "1px solid var(--tekora-border)" }}>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{order.id}</td>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{order.quoteId}</td>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{order.status}</td>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{order.totalAmount}</td>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{order.currency}</td>
                  <td style={{ padding: "0.5rem", fontSize: "0.875rem" }}>{new Date(order.createdAt).toLocaleString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </section>
    </main>
  );
}
