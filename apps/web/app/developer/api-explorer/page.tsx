"use client";

import { useState, useRef, useEffect } from "react";
import Link from "next/link";

export default function APIExplorerPage() {
  const [method, setMethod] = useState("GET");
  const [url, setUrl] = useState("/api/v1/catalog/categories");
  const [headers, setHeaders] = useState<{ key: string; value: string }[]>([]);
  const [queryParams, setQueryParams] = useState<{ key: string; value: string }[]>([]);
  const [body, setBody] = useState("");
  const [response, setResponse] = useState<{ status: number; headers: Record<string, string>; body: string; latency: number } | null>(null);
  const [history, setHistory] = useState<Array<{ method: string; url: string; status: number; time: string }>>([]);
  const [error, setError] = useState<string | null>(null);
  const [isLoading, setIsLoading] = useState(false);
  const outputRef = useRef<HTMLPreElement>(null);

  const methods = ["GET", "POST", "PUT", "PATCH", "DELETE"];

  const addHeader = () => {
    setHeaders([...headers, { key: "", value: "" }]);
  };
  const removeHeader = (index: number) => {
    setHeaders(headers.filter((_, i) => i !== index));
  };
  const updateHeader = (index: number, field: "key" | "value", value: string) => {
    const newHeaders = [...headers];
    newHeaders[index] = { ...newHeaders[index], [field]: value };
    setHeaders(newHeaders);
  };

  const addQueryParam = () => {
    setQueryParams([...queryParams, { key: "", value: "" }]);
  };
  const removeQueryParam = (index: number) => {
    setQueryParams(queryParams.filter((_, i) => i !== index));
  };
  const updateQueryParam = (index: number, field: "key" | "value", value: string) => {
    const newParams = [...queryParams];
    newParams[index] = { ...newParams[index], [field]: value };
    setQueryParams(newParams);
  };

  const buildURL = () => {
    const urlObj = new URL(url, "http://localhost:8080");
    queryParams.forEach((qp) => {
      if (qp.key) urlObj.searchParams.set(qp.key, qp.value);
    });
    return urlObj.toString();
  };

  const sendRequest = async () => {
    setIsLoading(true);
    setError(null);
    setResponse(null);
    const startTime = Date.now();

    try {
      const finalURL = buildURL();
      const headersObj: Record<string, string> = {};
      headers.forEach((h) => {
        if (h.key) headersObj[h.key] = h.value;
      });

      const fetchOptions: RequestInit = {
        method,
        headers: { "Content-Type": "application/json", ...headersObj },
      };

      if (method !== "GET" && method !== "HEAD" && body.trim()) {
        fetchOptions.body = body;
      }

      const res = await fetch(finalURL, fetchOptions);
      const responseText = await res.text();

      setResponse({
        status: res.status,
        headers: Object.fromEntries(res.headers.entries()),
        body: responseText,
        latency: Date.now() - startTime,
      });

      setHistory([
        { method, url: finalURL, status: res.status, time: new Date().toLocaleTimeString() },
        ...history.slice(0, 9),
      ]);
    } catch (err) {
      setError(err instanceof Error ? err.message : "Request failed");
    } finally {
      setIsLoading(false);
    }
  };

  const formatJSON = (text: string) => {
    try {
      return JSON.stringify(JSON.parse(text), null, 2);
    } catch {
      return text;
    }
  };

  const copyToClipboard = (text: string) => {
    navigator.clipboard.writeText(text);
  };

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
      <h1>API Explorer</h1>
      <p>Make live API calls against the TEKORA sandbox. All requests go to <code>http://localhost:8080/api/v1</code>.</p>

      <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: "1.5rem", alignItems: "start" }}>
        {/* Request Builder */}
        <div>
          <h2>Request</h2>
          <div style={{ display: "flex", gap: "0.5rem", marginBottom: "1rem" }}>
            <select value={method} onChange={(e) => setMethod(e.target.value)} style={{ padding: "0.5rem" }}>
              {methods.map((m) => (
                <option key={m} value={m}>{m}</option>
              ))}
            </select>
            <input
              type="text"
              value={url}
              onChange={(e) => setUrl(e.target.value)}
              placeholder="https://api.example.com/v1/..."
              style={{ flex: 1, padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem" }}
            />
            <button onClick={sendRequest} disabled={isLoading} style={{ padding: "0.5rem 1rem", background: "var(--tekora-accent)", color: "white", border: "none", borderRadius: "0.375rem", cursor: isLoading ? "not-allowed" : "pointer" }}>
              {isLoading ? "Sending…" : "Send Request"}
            </button>
          </div>

          <div style={{ marginBottom: "1rem" }}>
            <label style={{ display: "block", fontSize: "0.875rem", fontWeight: 600, marginBottom: "0.5rem" }}>Headers</label>
            {headers.map((h, i) => (
              <div key={i} style={{ display: "flex", gap: "0.5rem", marginBottom: "0.25rem" }}>
                <input value={h.key} onChange={(e) => updateHeader(i, "key", e.target.value)} placeholder="Header name" style={{ flex: 1, padding: "0.375rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem" }} />
                <input value={h.value} onChange={(e) => updateHeader(i, "value", e.target.value)} placeholder="Header value" style={{ flex: 1, padding: "0.375rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem" }} />
                <button onClick={() => removeHeader(i)} style={{ padding: "0.375rem", border: "none", background: "transparent", color: "var(--tekora-muted)", cursor: "pointer" }}>&times;</button>
              </div>
            ))}
            <button onClick={addHeader} style={{ padding: "0.375rem 0.75rem", border: "1px solid var(--tekora-border)", background: "transparent", color: "var(--tekora-accent)", borderRadius: "0.25rem", cursor: "pointer", fontSize: "0.875rem" }}>
              + Add Header
            </button>
          </div>

          <div style={{ marginBottom: "1rem" }}>
            <label style={{ display: "block", fontSize: "0.875rem", fontWeight: 600, marginBottom: "0.5rem" }}>Query Parameters</label>
            {queryParams.map((qp, i) => (
              <div key={i} style={{ display: "flex", gap: "0.5rem", marginBottom: "0.25rem" }}>
                <input value={qp.key} onChange={(e) => updateQueryParam(i, "key", e.target.value)} placeholder="Key" style={{ flex: 1, padding: "0.375rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem" }} />
                <input value={qp.value} onChange={(e) => updateQueryParam(i, "value", e.target.value)} placeholder="Value" style={{ flex: 1, padding: "0.375rem", border: "1px solid var(--tekora-border)", borderRadius: "0.25rem" }} />
                <button onClick={() => removeQueryParam(i)} style={{ padding: "0.375rem", border: "none", background: "transparent", color: "var(--tekora-muted)", cursor: "pointer" }}>&times;</button>
              </div>
            ))}
            <button onClick={addQueryParam} style={{ padding: "0.375rem 0.75rem", border: "1px solid var(--tekora-border)", background: "transparent", color: "var(--tekora-accent)", borderRadius: "0.25rem", cursor: "pointer", fontSize: "0.875rem" }}>
              + Add Query Param
            </button>
          </div>

          <div style={{ marginBottom: "1rem" }}>
            <label style={{ display: "block", fontSize: "0.875rem", fontWeight: 600, marginBottom: "0.5rem" }}>Request Body</label>
            <textarea value={body} onChange={(e) => setBody(e.target.value)} rows={8} style={{ width: "100%", padding: "0.5rem", border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", fontFamily: "monospace", fontSize: "0.875rem" }} />
          </div>
        </div>

        {/* Response */}
        <div>
          <h2>Response</h2>
          {error && (
            <div style={{ padding: "0.75rem", background: "rgba(180, 35, 24, 0.1)", color: "var(--tekora-danger)", border: "1px solid var(--tekora-danger)", borderRadius: "0.375rem", marginBottom: "1rem" }}>
              {error}
            </div>
          )}
          {response && (
            <>
              <div style={{ display: "flex", gap: "1rem", marginBottom: "0.75rem", fontSize: "0.875rem" }}>
                <span style={{ fontWeight: 600 }}>Status: {response.status}</span>
                <span style={{ padding: "0.125rem 0.5rem", borderRadius: "0.25rem", background: response.status < 300 ? "rgba(6, 118, 71, 0.1)" : "rgba(180, 35, 24, 0.1)", color: response.status < 300 ? "var(--tekora-success)" : "var(--tekora-danger)", border: "1px solid", borderColor: response.status < 300 ? "var(--tekora-success)" : "var(--tekora-danger)" }}>
                  {response.status < 300 ? "OK" : response.status < 400 ? "Redirect" : response.status < 500 ? "Client Error" : "Server Error"}
                </span>
                <span>Latency: {response.latency}ms</span>
              </div>
              <div style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", overflow: "auto", maxHeight: "400px" }}>
                <pre ref={outputRef} style={{ margin: 0, padding: "0.75rem", fontFamily: "monospace", fontSize: "0.875rem", whiteSpace: "pre-wrap" }}>
                  {formatJSON(response.body)}
                </pre>
              </div>
              <button onClick={() => copyToClipboard(response.body)} style={{ marginTop: "0.5rem", padding: "0.5rem 1rem", border: "1px solid var(--tekora-border)", background: "transparent", color: "var(--tekora-accent)", borderRadius: "0.375rem", cursor: "pointer" }}>
                Copy Response
              </button>
            </>
          )}
          {!response && !error && (
            <div style={{ color: "var(--tekora-muted)", fontStyle: "italic", marginTop: "1rem" }}>
              No response yet. Enter a request and click Send Request.
            </div>
          )}
        </div>
      </div>

      <section style={{ marginTop: "2rem" }}>
        <h2>Request History</h2>
        {history.length === 0 ? (
          <p style={{ color: "var(--tekora-muted)" }}>No requests yet.</p>
        ) : (
          <div style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem" }}>
            {history.map((h, i) => (
              <div key={i} style={{ padding: "0.75rem", borderBottom: "1px solid var(--tekora-border)", fontSize: "0.875rem" }}>
                <div style={{ display: "flex", justifyContent: "space-between" }}>
                  <span style={{ fontFamily: "monospace" }}>{h.method}</span>
                  <span style={{ color: "var(--tekora-muted)" }}>{h.time}</span>
                </div>
                <div style={{ fontFamily: "monospace", color: "var(--tekora-muted)" }}>{h.url}</div>
                <div style={{ fontWeight: 600, color: h.status < 300 ? "var(--tekora-success)" : h.status < 400 ? "var(--tekora-muted)" : "var(--tekora-danger)" }}>{h.status}</div>
              </div>
            ))}
          </div>
        )}
      </section>
    </main>
  );
}