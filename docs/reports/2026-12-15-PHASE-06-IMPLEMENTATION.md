# TEKORA — Phase 06: Core Service Development Implementation

**Date:** 15 December 2026  
**Branch:** `codex/phase-05-platform-foundation`  
**Commits:** `496b018` (Phase 06 implementation), `678270c` (merge origin/main)  
**Status:** Implementation complete, tests passing, pushed to origin — CI triggered  
**Authorization:** DEC-002 MVP scope (Candidate A: Minimal Control Plane), APPROVED 11 Dec 2026  
**Owner authorization for Phase 06 execution:** 15 December 2026 (`docs/OPENCODE_EXECUTION_MODE.md`)

---

## 1. Authorization context

| Decision | Status | Notes |
|---|---|---|
| DEC-002 (MVP scope: Candidate A Minimal Control Plane) | APPROVED 11 Dec 2026 | Catalog discovery, order creation, provisioning skeleton, health/monitoring |
| DEC-TECH-014 (identity provider/build-vs-buy) | PENDING | Credential management NOT buildable; mutations denied until real auth |
| DEC-TECH-015 (.tz DNS registrar) | BLOCKED | No domain registration |
| DEC-TECH-016 (payment/control-number) | BLOCKED | No payment processing |
| Phase 06 execution authorization | APPROVED 15 Dec 2026 | Per `docs/OPENCODE_EXECUTION_MODE.md` |

Approved work packages: WP-06-01 (catalog), WP-06-02 (quotes/orders), WP-06-03 (provisioning), WP-06-05 (CI/PostgreSQL verification).
WP-06-04 (Billing/Finance) explicitly NOT extended — audited only.

---

## 2. What was implemented

### WP-06-01: Read-only catalog discovery

**SecurityConfig** (`apps/api/src/main/java/tz/tekora/api/config/SecurityConfig.java`):
- Permitted `GET /api/v1/catalog/**` as public (deny-by-default preserved for all other routes)
- Only actuator health probes + catalog GET routes are public

**CatalogRepository** (`apps/api/src/main/java/tz/tekora/api/catalog/CatalogRepository.java`):
- `validatePageSize()`: rejects null/zero/negative page sizes with `IllegalArgumentException`; clamps oversized to 100; default 20
- `parseCursor()`: rejects malformed cursor UUIDs with `IllegalArgumentException`
- `findOffers()`: now requires parent product `is_published = true` — prevents offer leakage through unpublished products
- `findOffers()`: always joins `product_version` + `product` (was conditional), ensuring consistent published-product filtering

**V8 migration** (`V8__catalog_seed_and_idempotency_scoping.sql`):
- Deterministic seed of all 22 canonical category parent records from `docs/CATEGORY_DEEP_DIVE_22_SERVICES.md` (INSERT … WHERE NOT EXISTS)
- Scoped provisioning idempotency constraint from `idempotency_key` alone to `(resource_id, idempotency_key)`

### WP-06-03: Provisioning operation skeleton — idempotency fixes

**ProvisioningRepository** (`apps/api/src/main/java/tz/tekora/api/provisioning/ProvisioningRepository.java`):
- Idempotency key scoped to `(resource_id, idempotency_key)` — same key can be reused across different resources/operation types
- `DuplicateKeyException` catch path no longer queries within an aborted PostgreSQL transaction (transaction is aborted after unique-constraint violation; caller must retry in a fresh transaction)
- Conflict surfaces as `IllegalStateException` with resource ID and key context

### WP-06-05: CI/PostgreSQL migration verification

- V6 duplicate-index correction already merged from `main` (CI run 49506123399 passed)
- V8 migration verified against H2 test database (36 tests pass)

---

## 3. Tests executed and actual results

### API tests (`mvn verify`, JDK 25, H2 in-memory)

| Test class | Before | After |
|---|---|---|
| SecurityDefaultDenyTest | 3 pass | 3 pass |
| CatalogRepositoryTest | 4 pass | 9 pass (+5 new) |
| BillingRepositoryTest | 5 pass | 5 pass |
| OrderRepositoryTest | 11 pass | 11 pass |
| ProvisioningRepositoryTest | 7 pass | 7 pass |
| PostgresMigrationTest | 1 skipped | 1 skipped (CI only) |
| **Total** | **31 pass, 1 skipped** | **36 pass, 1 skipped** |

**Note:** `PostgresMigrationTest` is skipped locally (no local PostgreSQL/Docker). It runs in CI against PostgreSQL 18.7 service. **Skipped tests are NOT counted as passed.**

**Command:** `JAVA_HOME=/opt/pycharm-2026.3.0.2/jbr /tmp/opencode/tools/apache-maven-3.9.16/bin/mvn -B -ntp -f apps/api/pom.xml verify`  
**Result:** BUILD SUCCESS (22s)

### New CatalogRepositoryTest coverage added

| Test | Purpose |
|---|---|
| `findOffersExcludesUnpublishedParentProduct` | Offers from unpublished parent product must not be returned |
| `findCategoriesRejectsZeroPageSize` | Page size 0 rejected |
| `findCategoriesRejectsNegativePageSize` | Negative page size rejected |
| `findProductsRejectsOversizedPageSizeClamps` | Page size 9999 clamped to 100, query succeeds |
| `findOffersRejectsInvalidCursor` | Non-UUID cursor rejected |

### Web checks

| Check | Result |
|---|---|
| `npm run typecheck` | ✅ Pass |
| `npm run lint` | ✅ Pass (0 errors) |
| `npm run build` | ✅ Pass (8 static routes) |

---

## 4. npm audit findings (documented, not fixed)

**3 vulnerabilities in `next` (v16.2.0, pinned per DEC-TECH-002):**

| Package | Severity | Advisory | Fixed in |
|---|---|---|---|
| next | critical | Multiple DoS, XSS, SSRF, RCE advisories | 16.2.3+, 16.3.x+ |
| postcss | high | — | — |
| sharp | high | — | — |

**Action:** Stack versions are pinned (Next.js 16.2.0 per DEC-TECH-002 technical decision). Upgrading requires owner approval and stack decision review. Per runbook: "Do not apply `npm audit fix --force` blindly." Documented as known issue — not production-ready until resolved.

---

## 5. Files changed

| File | Change |
|---|---|
| `apps/api/src/main/java/tz/tekora/api/config/SecurityConfig.java` | Permit GET /api/v1/catalog/** |
| `apps/api/src/main/java/tz/tekora/api/catalog/CatalogRepository.java` | Page size validation, cursor validation, published-product filtering |
| `apps/api/src/main/java/tz/tekora/api/provisioning/ProvisioningRepository.java` | Idempotency scoped to (resource_id, idempotency_key); fix aborted-transaction query |
| `apps/api/src/test/java/tz/tekora/api/catalog/CatalogRepositoryTest.java` | 5 new tests (4 total → 9) |
| `apps/api/src/main/resources/db/migration/V8__catalog_seed_and_idempotency_scoping.sql` | Seed 22 categories; scope idempotency constraint |
| `docs/reports/2026-12-15-PHASE-07-DEVELOPER-HUB.md` | Phase 07 report (from prior session) |

---

## 6. Git and CI status

| Item | Status |
|---|---|
| Branch | `codex/phase-05-platform-foundation` |
| Local HEAD | `496b018` |
| Origin HEAD | `496b018` (in sync) |
| Push | ✅ Succeeded |
| CI | 🔄 Triggered (push to `codex/**` branch) |
| Working tree | Clean |

---

## 7. Phase 06 acceptance assessment

| Criterion | Status | Evidence |
|---|---|---|
| DEC-002 MVP scope respected | ✅ | Catalog discovery, provisioning skeleton only; no billing/payment/identity |
| Requirement IDs satisfied | ✅ | PLT-002/004 (catalog), PLT-006 (provisioning), PLT-023 (CI) |
| Tests pass (non-skipped) | ✅ | 36 passed, 0 failed, 0 errors; 1 skipped (CI only) |
| Skipped test NOT counted as passed | ✅ | PostgresMigrationTest explicitly skipped locally |
| Security/tenant boundaries verified | ✅ | Deny-by-default; catalog GET only public; mutations denied |
| Migrations verified | ✅ | V6 correction CI-verified (run 49506123399); V8 tested on H2 |
| README and docs updated | ⚠️ PARTIAL | Phase 07 report written; Phase 06 report this document |
| npm audit resolved | ❌ BLOCKED | Stack pinned; requires owner approval to upgrade |
| Push to origin | ✅ Succeeded |
| CI verification | 🔄 Pending (triggered by push) |

**Overall Phase 06 status: PARTIAL** — implementation complete and verified locally, pushed to origin, CI triggered. Waiting for CI results (especially `PostgresMigrationTest` on PostgreSQL 18.7). npm audit findings remain unresolved (blocker for production readiness, not for Phase 06 completion).

---

## 8. Recommended next implementation task

1. **Wait for CI results** on push `496b018` — verify `PostgresMigrationTest` passes against PostgreSQL 18.7
2. **Address npm audit** — owner decision needed on Next.js upgrade (stack version change)
3. **Owner acceptance gate** for Phase 06 completion
4. **Phase 07** — Developer Hub (already implemented in prior session, commits `09a22b5`/`c015872` are already in this branch)
