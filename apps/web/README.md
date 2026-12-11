# TEKORA Web (`apps/web`)

Minimal Next.js App Router shell for the Phase 05 platform foundation. It displays foundation status only; no product workflow, authentication, customer data or provider integration is implemented.

## Requirements

- Node.js `24.22.2` (see root `.nvmrc`)
- npm from the root workspace

## Setup and commands

Run from the repository root:

```sh
npm install
npm run dev        # http://localhost:3000
npm run typecheck
npm run lint
npm run build
```

## Scope boundaries

- Not an approved design; Phase 03 accessibility, responsive, theme and typography follow-ups remain open.
- No API calls, credentials or customer data.
