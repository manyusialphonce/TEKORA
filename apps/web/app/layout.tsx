import type { Metadata } from "next";
import type { ReactNode } from "react";
import Link from "next/link";
import "./globals.css";

export const metadata: Metadata = {
  title: "TEKORA Developer Hub",
  description:
    "TEKORA Developer Hub — API catalog, documentation, sandbox and developer workflows.",
};

export default function RootLayout({
  children,
}: Readonly<{ children: ReactNode }>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}

export function Nav() {
  return (
    <nav style={{ borderBottom: "1px solid var(--tekora-border)", padding: "1rem 0", marginBottom: "2rem" }}>
      <div style={{ maxWidth: "48rem", margin: "0 auto", padding: "0 1.25rem" }}>
        <Link href="/" style={{ textDecoration: "none", color: "inherit", fontWeight: 600, fontSize: "1.125rem" }}>
          TEKORA · Technology, Connected.
        </Link>
        <div style={{ display: "flex", gap: "1.5rem", marginTop: "0.75rem", fontSize: "0.875rem" }}>
          <Link href="/catalog" style={{ textDecoration: "none", color: "var(--tekora-accent)" }}>
            API Catalog
          </Link>
          <Link href="/docs" style={{ textDecoration: "none", color: "var(--tekora-accent)" }}>
            API Docs
          </Link>
          <Link href="/developer/api-explorer" style={{ textDecoration: "none", color: "var(--tekora-accent)" }}>
            API Explorer
          </Link>
          <Link href="/developer/sdks" style={{ textDecoration: "none", color: "var(--tekora-accent)" }}>
            SDKs
          </Link>
          <Link href="/developer/webhooks" style={{ textDecoration: "none", color: "var(--tekora-accent)" }}>
            Webhooks
          </Link>
        </div>
      </div>
    </nav>
  );
}