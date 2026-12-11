# Web application foundation

Next.js App Router shell using the approved Next.js/React/TypeScript baseline. The current page is a foundation status screen only; it is not a customer-facing service, approved design, authenticated portal or production-ready application.

## Local setup

Use Node.js 24.22.2 (see root `.nvmrc`), run `npm ci`, then `npm run dev`. Use `npm run typecheck`, `npm run lint` and `npm run build` for local checks. The committed lockfile is the dependency source of truth.

No authentication is simulated in the web application. Customer or operator routes must not be added until the identity provider, permission model and Phase 03 UX carry-forward requirements are approved.
