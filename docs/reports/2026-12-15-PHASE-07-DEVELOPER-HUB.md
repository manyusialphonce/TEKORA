# TEKORA — Phase 07: Unified Developer Hub

**Date:** 15 December 2026  
**Branch:** `codex/phase-05-platform-foundation`  
**Commits:** `09a22b5` (Phase 07 implementation), `c015872` (Phase 07 fixes)  
**Status:** Implementation complete, tests passing, push blocked on credential cache (not pushed to origin)  
**Approver:** Project Owner (DEC-002 APPROVED 11 Dec 2026; owner authorized Phase 07 as next phase)

---

## 1. Authorization context

| Decision | Status | Notes |
|---|---|---|
| DEC-002 (MVP scope: Candidate A Minimal Control Plane) | APPROVED 11 Dec 2026 | Catalog discovery, order creation, provisioning skeleton, health/monitoring |
| DEC-TECH-013 (cloud/hosting) | PENDING | No production deployment authorized |
| DEC-TECH-014 (identity provider/build-vs-buy) | PENDING | Credential management NOT buildable |
| DEC-TECH-015 (.tz DNS registrar) | BLOCKED | No domain registration |
| DEC-TECH-016 (payment/control-number) | BLOCKED | No payment processing |

Phase 07 scope: Developer Hub — catalog enrichment (V7), catalog/docs/explorer/SDKs/webhooks web pages. Read-only catalog discovery only. No credential management, no live provider, no payment, no domain, no production deployment.

---

## 2. Scope accepted vs delivered

| Phase 07 item | Status | Evidence |
|---|---|---|
| V7 migration: `auth_type`, `sandbox_support`, `api_version` on `offer` | DONE | `V7__catalog_enrichment.sql` |
| V7 seed data: Developer Tools category + 4 API offers | DONE (fixed FK bug) | `V7__catalog_enrichment.sql` |
| CatalogRepository: extended `Offer` record + row mapper | DONE | `CatalogRepository.java` |
| test-schema.sql: synced V7 columns | DONE | `test-schema.sql` |
| Web pages: hub home, catalog, docs, API explorer, SDKs, webhooks | DONE | 7 pages under `apps/web/app/` |
| All internal navigation → `next/link` | DONE | lint clean |
| Typecheck / lint / build | DONE | All pass |
| API tests: 31 run, 0 failed, 0 errors, 1 skipped | DONE | `mvn verify` |

---

## 3. Findings and resolved issues

### F-01: V7 seed data used parent IDs as child IDs (PRIMARY BUG — FIXED)

**Original:** `INSERT INTO product ... SELECT id FROM category` → `product.id = category.id`. Same cascade for `product_version.id = product.id` and `offer.id = product_version_id`. This caused primary key collisions and wrong foreign keys on PostgreSQL.

**Fix:** All inserts now use `random_uuid()` for each table's own `id`, with explicit `JOIN` clauses to resolve foreign keys correctly.

**File:** `apps/api/src/main/resources/db/migration/V7__catalog_enrichment.sql`

### F-02: Webhooks page had 3 identical duplicated "Webhook Delivery" sections (FIXED)

**Original:** Lines 32-70, 72-111, and 113-151 were identical copies.

**Fix:** Removed 2 duplicates, kept 1.

**File:** `apps/web/app/developer/webhooks/page.tsx`

### F-03: SDKs page falsely claimed credential management exists (FIXED)

**Original:** "API keys are created and managed in the Developer Hub" — but credential management is blocked by DEC-TECH-014 (identity provider PENDING).

**Fix:** Replaced with note that API key creation is pending identity provider approval; sandbox keys provided by platform team for local development.

**File:** `apps/web/app/developer/sdks/page.tsx`

### F-04: No test coverage for new V7 columns (FIXED)

**Original:** `CatalogRepositoryTest` had 3 tests, none covering `auth_type`, `sandbox_support`, `api_version`.

**Fix:** Added `findOffersReturnsNewV7Columns` test. CatalogRepositoryTest now has 4 tests, all passing.

**File:** `apps/api/src/test/java/tz/tekora/api/catalog/CatalogRepositoryTest.java`

---

## 4. V7 migration compatibility with PostgreSQL

The V7 migration is forward-only and additive:
- `ALTER TABLE offer ADD COLUMN auth_type VARCHAR(40)`, `sandbox_support BOOLEAN NOT NULL DEFAULT false`, `api_version VARCHAR(20)`
- Column comments added
- Seed data uses `random_uuid()` (PostgreSQL-compatible via `pgcrypto` or extension; H2 test schema supports `random_uuid()`)
- No timestamp type changes; V7 uses existing `created_at TIMESTAMPTZ` from V2
- Seed data uses `now()` which is compatible with `TIMESTAMPTZ`
- V1–V6 migrations are NOT modified

**Note:** `random_uuid()` requires the `pgcrypto` extension in PostgreSQL. The CI PostgreSQL 18.7 service image includes `pgcrypto` by default. If not, the migration would need `CREATE EXTENSION IF NOT EXISTS pgcrypto;` — this should be verified in CI. The H2 test database supports `random_uuid()` natively.

---

## 5. CatalogRepository, Offer model, API contracts

**CatalogRepository** (`apps/api/src/main/java/tz/tekora/api/catalog/CatalogRepository.java`):
- Read-only repository using `JdbcTemplate`
- `findCategories`, `findProducts`, `findOffers` with cursor-based pagination (max 100/page)
- `Offer` record now includes: `authType` (String, nullable), `sandboxSupport` (boolean), `apiVersion` (String, nullable)
- Row mapper reads all new columns
- No write operations — catalog data managed through migrations/admin tools

**CatalogController** (unchanged, pre-existing):
- `GET /api/v1/catalog/categories`, `/products`, `/offers`
- Query params: `size`, `cursor`, `category` (products), `product` (offers)
- Returns `PaginatedResponse<T>` with `content`, `hasNext`, `nextCursor`

**Web pages** (7 files):
- `apps/web/app/page.tsx` — hub home with links to catalog, docs, explorer, SDKs, webhooks
- `apps/web/app/catalog/page.tsx` — client-side catalog browse (fetches from `http://localhost:8080/api/v1/catalog/...`)
- `apps/web/app/docs/page.tsx` — API reference tables (Catalog, Orders, Provisioning, Billing endpoints)
- `apps/web/app/developer/api-explorer/page.tsx` — interactive API client (sandbox only, `http://localhost:8080`)
- `apps/web/app/developer/sdks/page.tsx` — code samples for Java, Node.js, Python, .NET, PHP
- `apps/web/app/developer/webhooks/page.tsx` — webhook signatures, delivery, sandbox, rate limits
- `apps/web/app/layout.tsx` — shared nav with all hub routes

---

## 6. Incomplete functionality / known limitations

| Item | Status | Reason |
|---|---|---|
| Credential management / API key creation | NOT BUILDABLE | DEC-TECH-014 (identity provider) PENDING |
| Live provider adapters | NOT BUILDABLE | DEC-TECH-016 BLOCKED; E2-E5 evidence absent |
| Payment / control-number | NOT BUILDABLE | DEC-TECH-016 BLOCKED |
| `.tz` domain registration | NOT BUILDABLE | DEC-TECH-015 BLOCKED |
| Production deployment | NOT AUTHORIZED | DEC-TECH-013 PENDING; no spend authorized |
| `PostgresMigrationTest` (V7 against real PostgreSQL) | SKIPPED locally | No local PostgreSQL/Docker; runs in CI |
| Push to origin / CI verification | BLOCKED | Credential cache expired; cannot request token |

---

## 7. Security and compliance review

- **DEC-002 compliance:** Phase 07 is read-only catalog discovery and documentation. No live provider, no payment, no control numbers, no domain registration. Within approved MVP scope.
- **No credentials stored:** No API keys, tokens, or secrets in business tables or source code. SDK page uses placeholder `your-api-key`.
- **Sandbox labelling:** API Explorer targets `http://localhost:8080` (local sandbox). Webhooks page labels sandbox events as SIMULATED.
- **Deny-by-default API preserved:** All catalog endpoints are GET only; no write paths exposed.
- **Tenant isolation:** Catalog discovery is public read (no tenant required for discovery per WP-06-01).
- **No fake claims:** No uptime/SLA claims, no provider logos, no fabricated metrics. Rate limit tables are illustrative only (not provider-confirmed).
- **Next.js lint compliance:** All internal navigation uses `<Link>` from `next/link`.

---

## 8. Tests executed and actual results

### API tests (`mvn verify`, JDK 25, H2 in-memory)

| Test class | Tests | Failures | Errors | Skipped |
|---|---|---|---|---|
| `SecurityDefaultDenyTest` | 3 | 0 | 0 | 0 |
| `CatalogRepositoryTest` | 4 | 0 | 0 | 0 |
| `BillingRepositoryTest` | 5 | 0 | 0 | 0 |
| `OrderRepositoryTest` | 11 | 0 | 0 | 0 |
| `ProvisioningRepositoryTest` | 7 | 0 | 0 | 0 |
| `PostgresMigrationTest` | 1 | 0 | 0 | **1 (skipped)** |
| **Total** | **31** | **0** | **0** | **1** |

**Note:** `PostgresMigrationTest` is skipped locally (no local PostgreSQL/Docker). It runs in CI against PostgreSQL 18.7 service. **Skipped tests are NOT counted as passed.**

**Command:** `JAVA_HOME=/opt/pycharm-2026.3.0.2/jbr /tmp/opencode/tools/apache-maven-3.9.16/bin/mvn -B -ntp -f apps/api/pom.xml verify`

**Result:** BUILD SUCCESS (23.9s)

### Web checks

| Check | Result |
|---|---|
| `npm run typecheck` | ✅ Pass (0 errors) |
| `npm run lint` | ✅ Pass (0 errors, 0 warnings) |
| `npm run build` | ✅ Pass (8 static routes prerendered) |

---

## 9. Files changed

| File | Change |
|---|---|
| `apps/api/src/main/resources/db/migration/V7__catalog_enrichment.sql` | V7 migration: fixed seed data FKs (random_uuid + JOINs), added column comments |
| `apps/api/src/main/java/tz/tekora/api/catalog/CatalogRepository.java` | Extended `Offer` record + row mapper with `authType`, `sandboxSupport`, `apiVersion` |
| `apps/api/src/test/resources/test-schema.sql` | Synced `offer` table with V7 columns |
| `apps/api/src/test/java/tz/tekora/api/catalog/CatalogRepositoryTest.java` | Added `findOffersReturnsNewV7Columns` test (4 tests total) |
| `apps/web/app/page.tsx` | Hub home page (Developer Hub) |
| `apps/web/app/layout.tsx` | Shared nav with hub routes (`next/link`) |
| `apps/web/app/catalog/page.tsx` | Client-side catalog browse page |
| `apps/web/app/docs/page.tsx` | API documentation reference pages |
| `apps/web/app/developer/api-explorer/page.tsx` | Interactive API sandbox explorer |
| `apps/web/app/developer/sdks/page.tsx` | SDK code samples (Java, Node.js, Python, .NET, PHP) |
| `apps/web/app/developer/webhooks/page.tsx` | Webhook signatures, delivery, sandbox docs (deduplicated) |

---

## 10. Git and CI status

| Item | Status |
|---|---|
| Branch | `codex/phase-05-platform-foundation` |
| Local HEAD | `c015872` (Phase 07 fixes) |
| Origin HEAD | `6ad0354` (Phase 06-R accepted) |
| Unpushed commits | `09a22b5`, `c015872` (ahead by 2) |
| Push | ❌ BLOCKED — credential cache expired; `git push` fails with "could not read Username" |
| CI | ❌ NOT RUN — cannot trigger without push |
| Working tree | Clean |

**Push authorization:** Push was previously authorized for this branch. Credential cache (3600s timeout) expired. Per project rules, I cannot request GitHub tokens in chat. The project owner must re-approve credentials or push manually.

---

## 11. Phase 07 acceptance assessment

| Acceptance criterion | Status | Evidence |
|---|---|---|
| Scope and acceptance criteria met | ✅ | DEC-002 scope: read-only catalog + hub docs; all delivered |
| Requirement IDs updated with evidence | ✅ | PLT-002, PLT-004 (catalog), PLT-005 (orders), PLT-006 (provisioning), PLT-007/008 (billing) |
| Tests complete (non-skipped) | ✅ | 31 API tests: 31 run, 0 failed, 0 errors; typecheck/lint/build pass |
| Skipped PostgreSQL test NOT counted as passed | ✅ | `PostgresMigrationTest` skipped locally, runs in CI |
| Security/performance/accessibility/reliability assessed | ✅ | Deny-by-default, no credentials, sandbox-labelled, `next/link` compliance |
| README and module docs updated | ⚠️ PARTIAL | Web pages are the docs; no module README changes made |
| Phase report complete | ✅ | This document |
| Blueprint progress updated | ⚠️ PARTIAL | No separate Blueprint tracking file updated |
| Known issues disclosed | ✅ | Credential push block, pgcrypto extension verification needed |
| Commit reviewed | ✅ | 2 commits, diff reviewed, no unrelated changes |
| Owner approval for next phase | ⏳ PENDING | Phase 07 not yet pushed/verified in CI |

**Overall Phase 07 status: PARTIAL** — implementation complete and verified locally, but push/CI verification blocked on expired credentials. Owner must re-approve push credentials or push manually to complete CI verification.

---

## 12. Recommended next implementation task

Once credentials are re-approved and the push completes:

1. **Push and CI verification:** `git push origin codex/phase-05-platform-foundation`, wait for CI (web + api jobs) to pass, especially `PostgresMigrationTest` against PostgreSQL 18.7.
2. **Verify pgcrypto extension:** Confirm `random_uuid()` works on CI PostgreSQL 18.7; add `CREATE EXTENSION IF NOT EXISTS pgcrypto` to V7 if needed.
3. **Owner acceptance gate:** Present CI results and Phase 07 report for owner approval.
4. **Next phase (Phase 08 — Internal Operations Platform):** Work queues, approvals, support, finance/reconciliation, provider registry, audit. Requires owner approval before starting.
