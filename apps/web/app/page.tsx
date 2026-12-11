export default function Home() {
  return (
    <main id="main-content">
      <header>
        <p className="brand">TEKORA · Technology, Connected.</p>
        <h1>Platform foundation</h1>
        <p className="lead">
          This is the Phase 05 foundation shell. It verifies the web runtime
          only; it does not deliver product workflows.
        </p>
      </header>

      <section aria-labelledby="status-heading">
        <h2 id="status-heading">Current status</h2>
        <ul>
          <li>Web shell: running (this page).</li>
          <li>API: health probe only. Every other route is denied by default.</li>
          <li>
            Authentication, tenant workflows, catalog, orders, payments and
            provider integrations: not implemented.
          </li>
        </ul>
      </section>

      <section aria-labelledby="limits-heading">
        <h2 id="limits-heading">Known limits</h2>
        <ul>
          <li>This page displays and stores no customer data.</li>
          <li>No provider or payment capability is connected.</li>
          <li>
            This shell is not an approved design and does not close the Phase 03
            accessibility or responsive review.
          </li>
        </ul>
      </section>

      <footer>
        <p>
          TEKORA is in discovery and foundation work. No production service is
          available.
        </p>
      </footer>
    </main>
  );
}
