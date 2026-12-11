# TEKORA — Phase 06 Preparation: Core Service Development Scope

**Date:** 11 December 2026  
**Mode:** Preparation only — no implementation code, no provider activation, no paid resources  
**Blocker:** DEC-002 (first MVP products/SKUs) — APPROVED on 11 December 2026 by Project Owner (Candidate A: Minimal Control Plane). Decision record at docs/decisions/DEC-002-mvp-scope.md.  
**Branch:** `codex/phase-05-platform-foundation` (pushed to GitHub)

---

## 1. Authorization context

- **DEC-TECH-001–012:** APPROVED at conceptual baseline level (modular monolith, Next.js/React/TS, Java/Spring Boot, PostgreSQL, REST/OpenAPI, Docker Compose, GitHub Actions, Playwright, OpenTelemetry). Exact versions pinned in Phase 05.
- **DEC-TECH-013/014/017/018:** PENDING (hosting, identity, typography, production topology/DR).
- **DEC-TECH-015/016:** BLOCKED (`.tz` DNS registrar; payment/control-number legal provider).
- **DEC-002 (MVP scope):** APPROVED on 11 December 2026 by Project Owner (Candidate A: Minimal Control Plane). Decision record at docs/decisions/DEC-002-mvp-scope.md. Catalog, order, provisioning skeleton, and health/monitoring code may be implemented within the approved scope.

---

## 2. What Phase 06 must NOT include (explicit exclusions)

| Exclusion | Reason |
|---|---|
| Customer-facing product workflows for categories not in DEC-002 MVP | Scope not approved |
| Payment processing, control-number issuance, live money | DEC-TECH-016 BLOCKED; legal/provider evidence absent |
| `.tz` domain registration or DNS provisioning | DEC-TECH-015 BLOCKED |
| Identity/OIDC issuer, login, token issuance | DEC-TECH-014 PENDING |
| Production hosting, cloud resources, paid infrastructure | DEC-TECH-013 PENDING; no spend authorized |
| Provider adapters for live providers | E2–E5 evidence not yet established |
| Custom domain, SSL/TLS for customer hostnames | DEC-TECH-015 BLOCKED |

---

## 3. Approved MVP decision (DEC-002 — Candidate A: Minimal Control Plane)

DEC-002 was APPROVED on 11 December 2026 by the Project Owner. Full decision record: `docs/decisions/DEC-002-mvp-scope.md`.

| Approved scope | Detail |
|---|---|
| MVP candidate | A: Minimal Control Plane |
| Included SKUs | Read-only catalog discovery, Order creation, Provisioning operation skeleton (no live external provider), Health and monitoring endpoints |
| Excluded | Live domain registration, hosting fulfilment, payment processing, control-number collection, category-specific provisioning, `.tz` registration, live provider integrations |
| Target segment | Internal operations and invited early developer participants (controlled pilot, not validated market demand) |
| Geography | Tanzania initial operating context (no regulated services authorized) |
| Support model | Business-hours email support; no numeric SLA |
| Approver | Project Owner |
| Approval date | 11 December 2026 |

---

## 4. Phase 06 work packages (bounded, ready once DEC-002 approved)

Each package below is dependency-aware and does not overlap files with others. They can be implemented in parallel once DEC-002 and contracts are agreed.

### WP-06-01: Catalog & Offers foundation
- **Requirement IDs:** CAT-01–CAT-22 (parent), PLT-002, PLT-004
- **Scope:** Category/product/offer/SKU entities, read-only catalog API (`GET /api/v1/catalog/*`), provider capability references, eligibility filtering
- **Exclusions:** Pricing/quote write paths, checkout, payment
- **Module boundaries:** Catalog & Offers context owns tables; cross-context reads via explicit contract
- **API changes:** `GET /api/v1/catalog/categories`, `/products`, `/offers` (public fields only)
- **Data:** `category`, `product`, `product_version`, `offer`, `sku_version` tables (Flyway migrations)
- **Permissions:** Public read with policy filtering; no tenant required for discovery
- **Provider dependency:** Provider registry read-only (no live provider calls)
- **Threat/risk:** Cross-tenant enumeration prevented by policy filtering; no secrets exposed
- **Tests:** Unit (eligibility rules), contract (OpenAPI), integration (PostgreSQL)
- **Docs:** Module README, API contract snippet
- **Acceptance criteria:** Catalog lists categories/products; unpublished offers filtered; no cross-tenant data leak
- **Rollback:** Drop new tables; revert API routes

### WP-06-02: Orders & quote snapshots
- **Requirement IDs:** PLT-003, PLT-005, WF-01
- **Scope:** Customer intent, immutable quote snapshot, order lifecycle states (pending/accepted/rejected/cancelled)
- **Exclusions:** Payment initiation, provisioning commands
- **Module boundaries:** Orders context; depends on Catalog quote snapshot immutability
- **API changes:** `POST /api/v1/quotes`, `POST /api/v1/orders`, `GET /api/v1/orders/{id}`
- **Data:** `quote`, `quote_line`, `order`, `order_line` tables; immutable snapshots
- **Permissions:** Authenticated organization/project role; server-side eligibility check
- **Idempotency:** Idempotency key per principal + quote/order operation
- **Tests:** Unit (state transitions), integration (immutable snapshot), contract
- **Docs:** Order state machine diagram, API contract
- **Acceptance criteria:** Quote accepted → immutable order snapshot; duplicate order prevented on timeout/lookup
- **Rollback:** Order cancellation state; no data mutation reversal needed (immutable)

### WP-06-03: Provisioning primitives & UNKNOWN reconciliation
- **Requirement IDs:** PLT-006, WF-02, THR-06 (timeout-after-success)
- **Scope:** Desired/observed resource state, operation workflow, idempotent provisioning command, UNKNOWN state handling
- **Exclusions:** Live provider adapters; resource-specific configuration (deferred to category phases)
- **Module boundaries:** Provisioning & Resources context; calls provider adapters through capability interface
- **API changes:** `POST /api/v1/resources/{id}/operations`, `GET /api/v1/resources/{id}/operations/{opId}`
- **Data:** `resource`, `provisioning_operation` tables; independent state machines
- **Permissions:** Resource owner + operation permission; approval for consequential operations
- **Idempotency:** Idempotency key + resource version/ETag; optimistic concurrency
- **Tests:** Unit (UNKNOWN reconciliation), integration (idempotent command), contract (provider adapter interface)
- **Docs:** Provisioning state machine, UNKNOWN reconciliation runbook
- **Acceptance criteria:** Idempotent provisioning command; UNKNOWN outcome reconciled before retry; no blind retry
- **Rollback:** Compensation workflow; manual review path

### WP-06-04: Billing & Finance skeleton
- **Requirement IDs:** PLT-007, PLT-008
- **Scope:** Invoice, credit note, receivables ledger; versioned price book reference; immutable line snapshots
- **Exclusions:** Payment attempts, control numbers, tax calculation (legal review pending), settlement
- **Module boundaries:** Billing & Finance context; segregated from Payments context
- **API changes:** `GET /api/v1/invoices/{id}`, `GET /api/v1/invoices/{id}/lines`
- **Data:** `invoice`, `invoice_line`, `credit_note`, `receivable` tables
- **Permissions:** Finance-capable organization role; invoice ownership enforced
- **Tests:** Unit (tax rounding placeholder), integration (ledger integrity), contract
- **Docs:** Invoice state machine, price book versioning reference
- **Acceptance criteria:** Invoice totals immutable; corrections via linked credit record; no forced settlement match
- **Rollback:** Credit note reversal; no destructive mutation

### WP-06-05: CI & PostgreSQL migration verification (Phase 05 closer)
- **Requirement IDs:** PLT-023, DEC-TECH-010
- **Scope:** Trigger CI on feature branches; execute `PostgresMigrationTest` against PostgreSQL service
- **Exclusions:** Production deployment
- **Changes:** `.github/workflows/ci.yml` (add `codex/phase-05-platform-foundation` to push branches or add `workflow_dispatch`)
- **Tests:** `PostgresMigrationTest` (Flyway migration against real PostgreSQL)
- **Docs:** CI runbook, migration verification procedure
- **Acceptance criteria:** CI passes on feature branch; PostgreSQL migration applies cleanly; migration rollback tested
- **Rollback:** Revert CI workflow change

---

## 5. Dependency map

```
Catalog (WP-06-01) → Orders (WP-06-02) → Provisioning (WP-06-03)
                                          ↘
                                            Billing (WP-06-04) ← Catalog price book
CI verification (WP-06-05) supports all above
```

- No circular module dependencies; dependency direction enforced via build rules
- Cross-module writes pass through explicit application service contracts
- All modules use PostgreSQL transactions for local consistency

---

## 6. Security & tenant scope

- Deny-by-default API (carried from Phase 05): only health probes public
- Every mutation enforces server-side tenant/workspace/project/resource ownership
- No IDOR/BOLA: tenant-scoped queries and DB constraints
- No credentials/tokens stored in business tables (identity separate, DEC-TECH-014 pending)
- Webhook/replay controls not yet implemented (provider adapters deferred)
- Audit events append-only for privileged financial actions

---

## 7. Tests (aligned to TST-001–TST-035)

| Test ID | Scenario | Covered by WP |
|---|---|---|
| TST-001 | Duplicate command same idempotency key | WP-06-02, WP-06-03 |
| TST-002 | Same idempotency key, different payload | WP-06-02, WP-06-03 |
| TST-003 | Concurrent purchase | WP-06-02 |
| TST-004 | Upstream success with response timeout | WP-06-03 (UNKNOWN reconciliation) |
| TST-019 | Cross-tenant access | All WPs (authorization tests) |
| TST-020 | Privilege escalation / revoke behavior | All WPs |
| TST-025 | Migration rollback constraints | WP-06-05 |

---

## 8. Documentation to update

- `docs/reports/2026-12-11-PHASE-06-PREPARATION.md` (this file)
- `docs/architecture/PHASE_06_*.md` (per work package, after approval)
- `apps/api/README.md`, `apps/web/README.md` (module behavior)
- `README.md` (Phase 06 scope note, once approved)
- `docs/TECHNICAL_DECISION_REGISTER.md` (DEC-002 record, once approved)

---

## 9. Acceptance criteria for Phase 06 exit

1. DEC-002 MVP scope approved with approver and date
2. Each WP's requirement IDs satisfied with tests passing
3. Security/authorization and tenant-boundary effects verified
4. Migrations applied against PostgreSQL; rollback understood
5. CI passes on feature branch (WP-06-05)
6. README and module docs reflect actual behavior
7. Blueprint and requirement status updated
8. Phase report records commands, outcomes, failures, evidence
9. Diff reviewed; no unrelated changes
10. Owner explicitly approves Phase 07

---

## 10. Phase 06 authorization status

DEC-002 is APPROVED (Candidate A: Minimal Control Plane). Phase 06 preparation is complete and the bounded work packages (WP-06-01 through WP-06-05) are ready for implementation within the approved scope.

**No Phase 06 code will be written until implementation is separately authorized.** This preparation document establishes the work packages, contracts, and acceptance criteria; execution requires explicit implementation authorization.

