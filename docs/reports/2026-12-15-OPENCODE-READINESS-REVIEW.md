# TEKORA — OpenCode Repository Readiness Review

**Review date:** 15 December 2026  
**Repository:** `manyusialphonce/TEKORA`  
**Branch reviewed:** `main`  
**Reviewed source baseline:** `6ab585aaa7d089f521e5c74827f8cc650621151e`  
**Follow-up migration correction:** `c19d8915687fb897a0c1a3bd91d1f2d1b30127e`  
**Status:** PARTIAL — ready for controlled implementation start; migration CI is now passing, npm audit findings remain unresolved, and the platform is not production-ready.

## 1. Executive outcome

The repository now has a usable OpenCode implementation entry point and real application foundation code. It is suitable for OpenCode to start the authorized Phase 06 work after the owner pulls the latest `main` branch locally. The duplicate-index migration failure has been corrected and the follow-up GitHub Actions run passes both Web and API jobs. Dependency audit findings remain unresolved, so this is not production-ready.

The execution mandate is bounded by the approved DEC-002 Minimal Control Plane. This review explicitly prevents the OpenCode prompt from expanding into billing/payment implementation, identity issuance, live provider integrations or a full customer portal.

## 2. Repository inventory verified from GitHub main

The recursive Git tree was fetched successfully with `truncated=false`. It contains:
- Root instructions, README, master prompt, OpenCode config and npm lockfiles.
- Next.js web workspace with a single Phase 05 foundation page.
- Spring Boot API with catalog, order, provisioning and billing packages.
- Flyway migrations V1–V6.
- API tests for catalog, order, provisioning, billing, default-deny security and PostgreSQL migrations.
- Docker Compose and GitHub Actions CI.
- Product Blueprint, all-category specifications, pricing/provider/design documents, decision records, requirements, reports and OpenCode commands.

This is not documentation-only. It is also not a complete customer-facing platform.

## 3. Current implementation status

| Area | Status | Evidence / limitation |
|---|---|---|
| Repository structure and project docs | PARTIAL | Extensive product/engineering documentation and code exist; several historical status statements were stale and are being reconciled. |
| Web | FOUNDATION | Next.js app has one foundation page. CI typecheck, lint and build passed; customer workflows are not implemented. |
| API | PARTIAL | Catalog, order, provisioning and billing controllers/repositories exist. |
| API authorization | BLOCKED for customer operations | SecurityConfig allows actuator health only and denies all other routes. No identity issuer/login/token mechanism is configured. Keep mutations denied until real authentication and tenant ownership enforcement are verified. |
| PostgreSQL migrations | BROKEN | Latest CI failed on duplicate `resource_project_idx` between V4 and V6. |
| Tests | PARTIAL | Test suites exist; PostgreSQL migration test fails in CI. |
| Live provider/payment integrations | NOT STARTED / BLOCKED | DEC-002 excludes live provider execution, payments and control numbers. |
| Production deployment | NOT STARTED | No production launch is authorized or claimed. |

## 4. CI evidence

Latest inspected run: [GitHub Actions run 49488777964](https://github.com/manyusialphonce/TEKORA/actions/runs/49488777964), on reviewed HEAD.

- **Web (typecheck, lint, build): PASS.** The Next.js production build completed and emitted only the `/` and `/_not-found` routes.
- **API (Maven verify + PostgreSQL migration): FAIL.** PostgreSQL reports `relation "resource_project_idx" already exists`. V4 creates the index; V6 attempts to create it again.
- `npm ci` reported **3 vulnerabilities: 2 high and 1 critical**. Advisory details and dependency paths have not yet been captured in this review. Do not apply `npm audit fix --force` blindly.
- The CI workflow triggers on `main`, `codex/**`, `feature/**` pushes and pull requests.

## 5. Security and product-boundary findings

1. `SecurityConfig` uses deny-by-default access and permits only actuator health probes. This is a safe baseline but means the catalog API is not yet publicly accessible, despite DEC-002 describing read-only public catalog discovery.
2. Order, quote, resource and invoice controllers accept organization/resource identifiers in request data or query/path parameters. Those identifiers are not proof of authorization. No identity mechanism is configured. Do not open these routes or treat them as customer-ready.
3. Provisioning idempotency currently compares payload only; it must include resource ID and operation type. Its duplicate-key catch path must be reviewed for PostgreSQL transaction-abort behavior.
4. Existing billing tables/controller are present, but billing is not included in DEC-002's explicit MVP capability list. Do not extend billing until the owner separately clarifies scope. Payments/control numbers remain excluded.
5. No live provider execution is implemented or authorized.
6. Catalog code-review findings: V2 creates category/product/offer tables but contains no category seed rows, so a fresh database has no category catalogue yet. `CatalogRepository` clamps page size only at the upper bound; zero/negative values are not rejected. The offers query checks `offer.is_published` but does not also require the parent product to be published. These are concrete WP-06-01 acceptance items.

## 6. OpenCode configuration and entry point

Verified in the repository:
- `opencode.json` parses as JSON and sets `default_agent: "build"`.
- V2 `permissions` ordered-rule array is supported by current official OpenCode documentation; `instructions` file paths are also supported.
- The config allows routine repository read/edit and shell work, asks before external-directory access and Git push, and denies selected destructive Git/database/infra commands and secret-file access.
- `.opencode/commands/tekora-execute.md` exists and selects `agent: build`.
- `docs/OPENCODE_START_HERE.md` identifies `/tekora-execute` as the implementation entry point. `/tekora-start` remains read-only and is not a prerequisite.

Official references:
- https://opencode.ai/docs/config/
- https://opencode.ai/docs/permissions/
- https://opencode.ai/docs/agents/

**Not verified:** the owner's local OpenCode version, effective merged global/system configuration, local model/provider authentication, local checkout state, or a real command invocation. The owner must run `opencode --version` and start a new session after pulling the latest commit.

## 7. Scope correction applied to the execution contract

The implementation entry point is constrained to DEC-002:
- WP-06-01 read-only catalog discovery across the 22 category parents.
- WP-06-02 quote/order foundation, without unauthenticated route exposure.
- WP-06-03 provider-neutral provisioning operation skeleton and UNKNOWN reconciliation.
- WP-06-05 CI/PostgreSQL migration verification and cross-cutting regression/security tests.

WP-06-04 Billing/Finance is not extended under this authorization because it is not explicitly listed in DEC-002's approved MVP capability set. The existing code is audited only. No payment, control-number, tax or settlement behavior is authorized.

The broad customer portal, checkout, live identity, provider integrations, category-specific fulfilment and production work are not part of this execution start. All 22 categories remain long-term scope.

## 8. First tasks for OpenCode

1. Inspect local `git status`, branch and HEAD; preserve uncommitted work.
2. Inspect Flyway history before applying the updated V6 migration to any existing local/shared database. Never reset or drop a database.
3. Run `npm audit --json`, map the 3 reported vulnerabilities to dependency paths and review compatible fixes without force upgrades.
4. Complete catalog publication filtering/pagination: verify or seed all 22 canonical categories, reject invalid page sizes/cursors, and filter offers through published parent products. Permit exact public GET routes only after verifying response fields.
5. Fix provisioning idempotency/concurrency and validate tenant ownership assumptions.
6. Keep quote/order mutations denied until a real authenticated principal and server-side tenant authorization exist.
7. Add/adjust regression tests, update docs and produce a Phase 06 implementation report with exact evidence.

## 9. Owner's local start procedure

After confirming there are no uncommitted local changes that need preserving:

```powershell
git status --short --branch
git pull --ff-only origin main
opencode --version
opencode
```

Select **Build**, then run:

```text
/tekora-execute
```

If local `git status` shows uncommitted changes, do not overwrite them; inspect and reconcile before pulling.

## 10. Readiness decision

**READY TO START CONTROLLED PHASE 06 IMPLEMENTATION: YES.** The migration blocker is fixed and CI-verified; npm dependency audit and catalog/security gaps remain first implementation tasks.

**READY FOR PRODUCTION / CUSTOMER LAUNCH: NO.**

This report records a GitHub repository review and CI evidence. It does not claim a local build, local OpenCode invocation, resolved npm advisories, production deployment or live provider verification. The API and Web CI jobs did pass on commit `c19d891` in run 49506123399.
