"use client";

import Link from "next/link";

export default function CustomerHomePage() {
  return (
    <main>
      <nav>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <Link href="/customer/catalog" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          Browse Services
        </Link>
        <Link href="/customer/orders" style={{ marginLeft: "1rem", textDecoration: "none", color: "var(--tekora-accent)", fontSize: "0.875rem" }}>
          My Orders
        </Link>
      </nav>
      <h1>Customer Portal</h1>
      <p>Discover TEKORA services, place orders, and manage your account.</p>

      <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fill, minmax(280px, 1fr))", gap: "1.5rem", marginTop: "2rem" }}>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Browse Services</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Explore TEKORA service categories, products, and offers.</p>
          <Link href="/customer/catalog" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Browse Catalog →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Place an Order</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>Create quotes and orders for TEKORA services.</p>
          <Link href="/customer/orders" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            Place Order →
          </Link>
        </section>
        <section style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem" }}>
          <h2 style={{ fontSize: "1rem", marginTop: 0 }}>Manage Orders</h2>
          <p style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>View and track your orders.</p>
          <Link href="/customer/orders" style={{ display: "inline-block", marginTop: "0.75rem", padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", textDecoration: "none", borderRadius: "0.375rem", fontSize: "0.875rem" }}>
            View Orders →
          </Link>
        </section>
      </div>
    </main>
  );
}
