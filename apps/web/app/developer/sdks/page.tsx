import Link from "next/link";

export default function SDKsPage() {
  const javaSnippet = `// Java SDK example
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

HttpClient client = HttpClient.newHttpClient();
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.tekora.io/api/v1/catalog/categories"))
    .header("Authorization", "Bearer " + apiKey)
    .GET()
    .build();
HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println(response.body());`;

  const nodeSnippet = `// Node.js SDK example
import { createHmac } from 'crypto';

const apiKey = 'your-api-key';
const response = await fetch('https://api.tekora.io/api/v1/catalog/categories', {
  headers: {
    'Authorization': 'Bearer ' + apiKey,
    'Content-Type': 'application/json',
  },
});
const data = await response.json();
console.log(data);`;

  const pythonSnippet = `# Python SDK example
import requests

api_key = 'your-api-key'
response = requests.get(
    'https://api.tekora.io/api/v1/catalog/categories',
    headers={
        'Authorization': f'Bearer {apiKey}',
        'Content-Type': 'application/json',
    },
)
print(response.json())`;

  const dotnetSnippet = `// .NET SDK example
var client = new HttpClient();
client.DefaultRequestHeaders.Authorization = new AuthenticationHeaderValue("Bearer", apiKey);
var response = await client.GetAsync("https://api.tekora.io/api/v1/catalog/categories");
var content = await response.Content.ReadAsStringAsync();
Console.WriteLine(content);`;

  const phpSnippet = `// PHP SDK example
$apiKey = 'your-api-key';
$ch = curl_init('https://api.tekora.io/api/v1/catalog/categories');
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_HTTPHEADER, [
    'Authorization: Bearer ' . $apiKey,
    'Content-Type: application/json',
]);
$response = curl_exec($ch);
curl_close($ch);
echo $response;`;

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
      <h1>SDK Code Samples</h1>
      <p>Download SDK code samples for the TEKORA API. Each sample shows how to authenticate, make requests and handle responses.</p>

      <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fill, minmax(280px, 1fr))", gap: "1.5rem", marginTop: "1.5rem" }}>
        <SDKCard language="Java" version="21+" snippet={javaSnippet} />
        <SDKCard language="Node.js" version="24+" snippet={nodeSnippet} />
        <SDKCard language="Python" version="3.11+" snippet={pythonSnippet} />
        <SDKCard language=".NET" version="8+" snippet={dotnetSnippet} />
        <SDKCard language="PHP" version="8.2+" snippet={phpSnippet} />
      </div>

      <section style={{ marginTop: "2rem" }}>
        <h2>Authentication</h2>
        <p>All API requests require authentication via a Bearer token in the <code>Authorization</code> header:</p>
        <pre style={{ background: "var(--tekora-bg)", padding: "0.75rem", borderRadius: "0.375rem", border: "1px solid var(--tekora-border)", overflow: "auto" }}>
Authorization: Bearer &lt;your-api-key&gt;</pre>
        <p className="note">API key creation and management is not yet available in the Developer Hub (credential management is pending identity provider approval per DEC-TECH-014). Use sandbox API keys provided by the platform team for local development.</p>
      </section>

      <section style={{ marginTop: "2rem" }}>
        <h2>Rate Limits</h2>
        <p>API requests are rate-limited per tenant and endpoint. Rate limit information is returned in response headers:</p>
        <ul style={{ marginTop: "0.5rem" }}>
          <li><code>X-RateLimit-Limit</code> — Maximum requests per window</li>
          <li><code>X-RateLimit-Remaining</code> — Requests remaining in current window</li>
          <li><code>X-RateLimit-Reset</code> — Time when rate limit resets (Unix timestamp)</li>
        </ul>
        <p>If you exceed the rate limit, you will receive a <code>429 Too Many Requests</code> response. Retry after the <code>Retry-After</code> header value.</p>
      </section>
    </main>
  );
}

function SDKCard({ language, version, snippet }: { language: string; version: string; snippet: string }) {
  return (
    <div style={{ border: "1px solid var(--tekora-border)", borderRadius: "0.375rem", padding: "1rem", display: "flex", flexDirection: "column", gap: "0.75rem" }}>
      <div style={{ display: "flex", justifyContent: "space-between", alignItems: "start" }}>
        <div style={{ fontWeight: 600, fontSize: "1.125rem" }}>{language}</div>
        <span style={{ fontSize: "0.75rem", color: "var(--tekora-muted)", background: "var(--tekora-bg)", padding: "0.125rem 0.5rem", borderRadius: "0.25rem", border: "1px solid var(--tekora-border)" }}>{version}</span>
      </div>
      <pre style={{ margin: 0, fontFamily: "monospace", fontSize: "0.8rem", overflow: "auto", color: "var(--tekora-fg)" }}>{snippet}</pre>
      <button style={{ padding: "0.5rem 1rem", border: "1px solid var(--tekora-accent)", background: "transparent", color: "var(--tekora-accent)", borderRadius: "0.375rem", cursor: "pointer", fontSize: "0.875rem" }}>
        Copy Code
      </button>
    </div>
  );
}