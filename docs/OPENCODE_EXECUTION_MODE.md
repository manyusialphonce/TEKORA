# TEKORA — OpenCode Implementation Mode

**Authority:** Project-owner authorization, 15 December 2026.
**Active phase:** Phase 06 — Core Service Development.
**Scope authority:** `docs/decisions/DEC-002-mvp-scope.md` is the binding MVP boundary. This file makes execution direct; it does not expand that approved scope.

## 1. Execute; do not loop through planning

The owner has authorized OpenCode to begin implementation within DEC-002. Do not restart Phase 00–05, repeat the full discovery exercise, or return another plan-only response. Inspect the current checkout, working tree, current CI and affected code once, then begin the first implementation task.

Use the Build agent and run `/tekora-execute`. The read-only `/tekora-start` and `/tekora-audit` commands remain available only when a fresh audit is specifically requested; they are not prerequisites for this authorized implementation.

## 2. Binding approved scope

DEC-002 approves the Minimal Control Plane:

1. **WP-06-01 — Read-only catalog discovery:** categories, products, offers and eligibility/publication filtering. Verify a fresh database contains all 22 approved category parent records; if absent, add a deterministic seed migration sourced only from `docs/CATEGORY_DEEP_DIVE_22_SERVICES.md` and `docs/PHASE_01_MASTER_SERVICE_CATALOG_GAP_REGISTER.md`. Do not fabricate products, prices, provider capabilities or offers. Fix pagination lower-bound/invalid-cursor handling and ensure published offers cannot leak through an unpublished parent product.
2. **WP-06-02 — Quote and order foundation:** immutable quote snapshots and order lifecycle (pending/accepted/rejected/cancelled), with transactional integrity and idempotency. Do not expose mutation/read routes to unauthenticated callers. DEC-TECH-014 identity is still pending; keep protected routes denied until a verified authorization context and tenant ownership checks exist.
3. **WP-06-03 — Provisioning operation skeleton:** desired/observed resource state, operation lifecycle, idempotency and UNKNOWN/reconciliation behavior. No live provider execution, provider credentials, external resources or category-specific fulfilment.
4. **WP-06-05 — CI and PostgreSQL migration verification:** make the migration suite pass against real PostgreSQL in CI and document repeatable local verification. Security, tenant-isolation, validation, concurrency and regression tests are cross-cutting acceptance criteria for the approved work packages, not permission to expand product scope.

**WP-06-04 Billing & Finance:** invoice/receivable code and V5 migration exist in the current repository, but Billing/Finance is not listed among DEC-002's approved MVP capabilities. Audit and document the existing code; do not extend its features or expose its routes until the owner separately clarifies/approves this scope. Payment processing, control numbers, tax calculation and settlement remain blocked in all cases.

**Frontend:** the current Next.js app is a Phase 05 foundation shell. Do not turn this task into a customer portal, checkout or broad UI build. Keep the shell honest and stable. Any public catalogue UI requires an explicit requirement/acceptance mapping within the approved read-only discovery scope; no mock data or dead interactions.

All 22 categories remain in the long-term platform scope. MVP deferral is not deletion, merger or downgrade.

## 3. First blocker — verified CI failure

Readiness review initially observed CI run `49488777964` failing on the duplicate index. A correction was committed to `main` at `c19d8915687fb897a0c1a3bd91d1f2d1b30127e`: V6 no longer recreates `resource_project_idx`, because V4 already creates it. GitHub Actions run [49506123399](https://github.com/manyusialphonce/TEKORA/actions/runs/49506123399) passed both Web and API jobs; Maven reported 30 tests, 0 failures, 0 errors, 0 skipped, including the real PostgreSQL migration test.

- Web typecheck, lint and production build: **PASS**.
- API Maven/PostgreSQL job on the pre-fix baseline: **FAIL**; the follow-up run after the V6 correction **PASS**.
- Root cause: V4 creates `resource_project_idx`; V6 attempted to create it a second time. The duplicate statement has now been removed from V6; verify the new migration against a fresh PostgreSQL database and inspect any local Flyway history before use.
- npm installation reports 3 dependency vulnerabilities (2 high, 1 critical); the exact advisories have not yet been captured in this review.

The duplicate statement has been removed from V6 because V4 already creates the index. Verify that the existing index definition matches the FK column and run Flyway against a fresh disposable PostgreSQL database. Inspect any local/shared `flyway_schema_history` before using the modified migration. If V6 has a successful applied row anywhere, stop and document a controlled checksum/reconciliation procedure; never run `flyway repair`, reset or drop data blindly. Do not use `IF NOT EXISTS` as a substitute for checking index definition.

The V6 correction is verified by CI run 49506123399. Continue to rerun the complete API Maven verify against PostgreSQL and web checks for subsequent changes; record exact outcomes. Capture exact commands, outcomes and CI link.

## 4. Security and implementation constraints

- Keep deny-by-default security. The only route class DEC-002 describes as public is read-only catalog discovery, and only after its response fields/publication filtering are verified. Permit exact GET catalogue routes only; do not open wildcard API routes.
- All quote/order/resource mutations require a verified principal and server-side organization/project/resource ownership. Until identity and authorization are real, keep these endpoints denied; do not trust organization IDs supplied in request bodies/query parameters as proof of ownership.
- Test IDOR/BOLA, cross-tenant reads/writes, invalid IDs/cursors, zero/negative/oversized pagination, unpublished product/offer filtering, state transitions, idempotency collisions and concurrent requests.
- Provisioning idempotency must bind key to resource ID, operation type and canonical payload. Handle PostgreSQL concurrency without querying inside an aborted transaction after a unique-constraint failure.
- No live provider calls, production DNS, domain registration, paid cloud resources, real customer messages, payments, control numbers, public deployment or production database changes.
- No secrets in code, logs, docs or commits. Never read/edit real `.env` files or secrets. Use synthetic test data only.
- Do not use force push, destructive reset/clean, destructive DB operations or unreviewed deletion.

## 5. Autonomy

Do not ask for routine approval for reversible repository edits, local dependency installation using the existing lockfiles, test execution, test fixtures, safe migration work in disposable databases or documentation updates. Make the smallest safe decision inside DEC-002 and record its rationale.

Ask only when the work requires scope expansion, unresolved legal/commercial/identity decisions, external credentials/contracts, real costs, third-party effects or irreversible/production actions. If a dependency is blocked, finish the safe in-scope work and record the blocker instead of stopping unrelated tasks.

## 6. Definition of done

A work package is DONE only when its approved acceptance criteria are met by working code, relevant tests pass, security/tenant boundaries are verified, docs reflect reality and exact evidence is recorded. Otherwise report PARTIAL, BLOCKED, BROKEN, MISSING or NEEDS VERIFICATION.

Update README and a dated implementation report under `docs/reports/`. Do not rewrite or shorten historical requirements or reports. Review `git diff --check`, the full diff and `git status` before reporting. Do not push, merge or deploy unless separately instructed.

## 7. First session

Immediately execute `/tekora-execute` using Build. First inspect current branch/HEAD/status and confirm the V6 correction and local Flyway history. The migration CI check has passed on commit c19d891; continue with npm audit and the approved catalog, order and provisioning tasks in dependency order. Do not implement Billing/Finance or a broad customer portal as part of this authorization. Do not stop after audit or planning.
