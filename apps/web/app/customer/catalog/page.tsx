"use client";

import { useState, useEffect } from "react";
import Link from "next/link";

interface Category {
  id: string;
  name: string;
  slug: string;
  description: string | null;
  createdAt: string;
}

interface Product {
  id: string;
  categoryId: string;
  name: string;
  slug: string;
  description: string | null;
  deliveryModel: string;
  isPublished: boolean;
  createdAt: string;
}

interface Offer {
  id: string;
  productVersionId: string;
  name: string;
  slug: string;
  description: string | null;
  pricingUnit: string;
  isPublished: boolean;
  createdAt: string;
  authType: string | null;
  sandboxSupport: boolean;
  apiVersion: string | null;
}

interface PaginatedResponse<T> {
  content: T[];
  hasNext: boolean;
  nextCursor: string | null;
}

export default function CustomerCatalogPage() {
  const [categories, setCategories] = useState<Category[]>([]);
  const [products, setProducts] = useState<Product[]>([]);
  const [offers, setOffers] = useState<Offer[]>([]);
  const [selectedCategory, setSelectedCategory] = useState<string | null>(null);
  const [selectedProduct, setSelectedProduct] = useState<string | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  async function fetchCategories() {
    const res = await fetch(
      "http://localhost:8080/api/v1/catalog/categories?size=50",
      { cache: "no-store" }
    );
    if (!res.ok) throw new Error("Failed to fetch categories");
    const data: PaginatedResponse<Category> = await res.json();
    return data.content;
  }

  async function fetchProducts(categorySlug?: string) {
    const url = categorySlug
      ? `http://localhost:8080/api/v1/catalog/products?size=50&category=${encodeURIComponent(categorySlug)}`
      : "http://localhost:8080/api/v1/catalog/products?size=50";
    const res = await fetch(url, { cache: "no-store" });
    if (!res.ok) throw new Error("Failed to fetch products");
    const data: PaginatedResponse<Product> = await res.json();
    return data.content;
  }

  async function fetchOffers(productSlug?: string) {
    const url = productSlug
      ? `http://localhost:8080/api/v1/catalog/offers?size=50&product=${encodeURIComponent(productSlug)}`
      : "http://localhost:8080/api/v1/catalog/offers?size=50";
    const res = await fetch(url, { cache: "no-store" });
    if (!res.ok) throw new Error("Failed to fetch offers");
    const data: PaginatedResponse<Offer> = await res.json();
    return data.content;
  }

  useEffect(() => {
    async function load() {
      try {
        setLoading(true);
        const cats = await fetchCategories();
        setCategories(cats);
        if (cats.length > 0) {
          setSelectedCategory(cats[0].slug);
        }
      } catch (err) {
        setError(err instanceof Error ? err.message : "Unknown error");
      } finally {
        setLoading(false);
      }
    }
    load();
  }, []);

  useEffect(() => {
    async function loadProducts() {
      if (!selectedCategory) return;
      try {
        const prods = await fetchProducts(selectedCategory);
        setProducts(prods);
        if (prods.length > 0) {
          setSelectedProduct(prods[0].slug);
        }
      } catch (err) {
        setError(err instanceof Error ? err.message : "Unknown error");
      }
    }
    loadProducts();
  }, [selectedCategory]);

  useEffect(() => {
    async function loadOffers() {
      if (!selectedProduct) return;
      try {
        const offs = await fetchOffers(selectedProduct);
        setOffers(offs);
      } catch (err) {
        setError(err instanceof Error ? err.message : "Unknown error");
      }
    }
    loadOffers();
  }, [selectedProduct]);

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
        <h1>Service Catalog</h1>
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
        <h1>Service Catalog</h1>
        <p style={{ color: "var(--tekora-muted)" }}>Error loading catalogue: {error}</p>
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
      <h1>Service Catalog</h1>
      <p>Browse TEKORA service categories, products, and offers.</p>

      <div style={{ display: "flex", gap: "1rem", marginBottom: "2rem", flexWrap: "wrap" }}>
        {categories.map((cat) => (
          <button
            key={cat.id}
            onClick={() => {
              setSelectedCategory(cat.slug);
              setSelectedProduct(null);
            }}
            style={{
              padding: "0.5rem 1rem",
              border: "1px solid var(--tekora-border)",
              background: selectedCategory === cat.slug ? "var(--tekora-accent)" : "transparent",
              color: selectedCategory === cat.slug ? "white" : "var(--tekora-fg)",
              borderRadius: "0.375rem",
              cursor: "pointer",
              fontSize: "0.875rem",
            }}
          >
            {cat.name}
          </button>
        ))}
      </div>

      <section>
        <h2>Products</h2>
        {products.length === 0 ? (
          <p>No products in this category.</p>
        ) : (
          <div style={{ display: "flex", flexDirection: "column", gap: "0.75rem" }}>
            {products.map((prod) => (
              <button
                key={prod.id}
                onClick={() => setSelectedProduct(prod.slug)}
                style={{
                  display: "flex",
                  justifyContent: "space-between",
                  alignItems: "center",
                  padding: "0.75rem 1rem",
                  border: "1px solid var(--tekora-border)",
                  background: selectedProduct === prod.slug ? "var(--tekora-accent)" : "transparent",
                  color: selectedProduct === prod.slug ? "white" : "var(--tekora-fg)",
                  borderRadius: "0.375rem",
                  cursor: "pointer",
                  textAlign: "left",
                }}
              >
                <div>
                  <div style={{ fontWeight: 600 }}>{prod.name}</div>
                  <div style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>{prod.deliveryModel}</div>
                </div>
                <span style={{ fontSize: "0.75rem" }}>{prod.slug}</span>
              </button>
            ))}
          </div>
        )}
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Offers</h2>
        {offers.length === 0 ? (
          <p>No offers in this product.</p>
        ) : (
          <div style={{ display: "flex", flexDirection: "column", gap: "0.75rem" }}>
            {offers.map((off) => (
              <div
                key={off.id}
                style={{
                  border: "1px solid var(--tekora-border)",
                  borderRadius: "0.375rem",
                  padding: "0.75rem",
                  display: "flex",
                  justifyContent: "space-between",
                  alignItems: "start",
                }}
              >
                <div>
                  <div style={{ fontWeight: 600 }}>{off.name}</div>
                  <div style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>{off.pricingUnit}</div>
                  <div style={{ fontSize: "0.875rem", color: "var(--tekora-muted)" }}>{off.description}</div>
                </div>
                <div style={{ display: "flex", gap: "0.5rem" }}>
                  <span
                    style={{
                      fontSize: "0.75rem",
                      padding: "0.125rem 0.5rem",
                      borderRadius: "0.25rem",
                      background: off.authType === "none" ? "var(--tekora-bg)" : "rgba(49, 94, 251, 0.1)",
                      color: off.authType === "none" ? "var(--tekora-fg)" : "var(--tekora-accent)",
                      border: "1px solid var(--tekora-border)",
                      display: "inline-flex",
                      alignItems: "center",
                      gap: "0.25rem",
                    }}
                    aria-label={`Authentication: ${off.authType ?? "none"}`}
                  >
                    <span style={{ width: "0.5rem", height: "0.5rem", borderRadius: "50%", background: off.authType === "none" ? "var(--tekora-fg)" : "var(--tekora-accent)" }} />
                    {off.authType === "none" ? "No auth" : off.authType}
                  </span>
                  <span
                    style={{
                      fontSize: "0.75rem",
                      padding: "0.125rem 0.5rem",
                      borderRadius: "0.25rem",
                      background: off.sandboxSupport ? "rgba(6, 118, 71, 0.1)" : "rgba(180, 35, 24, 0.1)",
                      color: off.sandboxSupport ? "var(--tekora-success)" : "var(--tekora-danger)",
                      border: off.sandboxSupport ? "1px solid var(--tekora-success)" : "1px solid var(--tekora-danger)",
                      display: "inline-flex",
                      alignItems: "center",
                      gap: "0.25rem",
                    }}
                    aria-label={`Sandbox: ${off.sandboxSupport ? "supported" : "not supported"}`}
                  >
                    <span style={{ width: "0.5rem", height: "0.5rem", borderRadius: "50%", background: off.sandboxSupport ? "var(--tekora-success)" : "var(--tekora-danger)" }} />
                    {off.sandboxSupport ? "Sandbox" : "No Sandbox"}
                  </span>
                  <span style={{ fontSize: "0.75rem", color: "var(--tekora-muted)" }}>{off.apiVersion}</span>
                </div>
              </div>
            ))}
          </div>
        )}
      </section>
    </main>
  );
}
