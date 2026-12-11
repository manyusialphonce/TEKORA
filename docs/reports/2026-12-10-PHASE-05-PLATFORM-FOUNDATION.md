# Phase 05 — Platform Foundation

**Date:** 2026-12-10 (work executed 2026-12-11)  
**Branch:** `codex/phase-03-ux-design` (local checkout; no commit or push made)  
**Status:** PARTIAL — foundation implemented and locally verified for web and API; PostgreSQL migration execution and CI run remain PENDING.  
**Scope:** Local/test repository foundation. No production deployment, provider integrations, paid resources, live credentials or real customer data.

## 1. Authorization and acceptance

The user instructed “complete push and continue with next phase” after the Phase 04 conceptual baseline was presented, and on 2026-12-11 instructed “ok proceed” to implement the proposed Phase 05 foundation. DEC-TECH-001–012 are recorded as approved at the conceptual baseline level (see Technical Decision Register Section 9). This authorizes Phase 05 Platform Foundation under the playbook: repository app structure, local environment, CI, identity/tenant primitives, DB migrations and observability baseline. Conditional Redis/RabbitMQ were omitted because no measured need exists. Hosting, identity-provider choice, production infrastructure and live operations are outside the authorization.

Acceptance targets: repository has separate web/API foundation; local dependency configuration uses synthetic local values only; API denies by default; tenant identity primitives do not store credentials; schema changes are migration-controlled; CI invokes reproducible web/API validation; documentation identifies exact versions, setup and limitations; and scope/exit evidence is recorded.

## 2. Baseline audit

The reviewed Phase 04 branch contained documentation only, with no application source, package manifests, database migrations, test suite, local infrastructure or CI workflow. Host tooling on 2026-12-11: Node.js 24.22.2, npm 12.2.2, a Java 25 **JRE** only (no `javac`), no Maven, no Docker and no local PostgreSQL server (`psql` client present). Git metadata accepts reads; no commit/push was attempted.

To obtain local verification evidence without changing the host system, Maven 3.9.16 and a Temurin JDK 25 were provisioned into `/tmp/opencode/tools` (reversible, no cost). This is a local verification aid, not a repository dependency or a production decision.

## 3. Implementation plan and ownership

1. Add root Node/Next.js setup and a minimal status shell; do not implement product workflows or a substitute for Phase 03 design.
2. Add Spring Boot API module with health probes and deny-by-default security. Identity integration remains absent.
3. Add a minimal Flyway migration for organization and external identity membership; no password/token fields.
4. Add PostgreSQL Compose service restricted to loopback and requiring an untracked local password.
5. Add least-privilege CI workflow for web validation, Java build/test and PostgreSQL migration verification.
6. Add module READMEs and this report; update root README and the Phase 05 architecture note.
7. Run focused checks where tools permit; record exact failures due to unavailable tooling.

Dependencies: approved Phase 04 baseline; no provider or commercial dependency. `DEC-TECH-014` (identity provider/build-or-buy), precise claims/role matrix, Phase 03 design carry-forward and production hosting remain open.

## 4. Files and behavior

Root: `.gitignore`, `.nvmrc`, `.env.example`, `package.json` (npm workspace), `package-lock.json` (generated), `eslint.config.mjs`, `compose.yaml`, `.github/workflows/ci.yml`.

Web (`apps/web`): `package.json`, `next.config.ts`, `tsconfig.json`, `next-env.d.ts`, `app/layout.tsx`, `app/page.tsx`, `app/globals.css`, `README.md`. The shell is semantic, accessible-minimum status content only; it is not an approved design.

API (`apps/api`): `pom.xml`, `src/main/java/tz/tekora/api/TekoraApiApplication.java`, `config/SecurityConfig.java`, `src/main/resources/application.yml`, `application-local.yml`, `db/migration/V1__organization_and_membership.sql`, `src/test/java/tz/tekora/api/SecurityDefaultDenyTest.java`, `PostgresMigrationTest.java`, `src/test/resources/application-test.yml`, `application-postgres-it.yml`, `README.md`.

Data effect: initial local schema has `organization` and `organization_membership` (external identity subject reference and role code; no credentials). No migration has been applied to a local database because no PostgreSQL server or Docker is available. API effect: health probes only are public; all other routes return 401. The frontend only displays foundation status. No provider, external side effect or real data integration.

## 5. Security, privacy, reliability and UX

Security: deny-by-default route policy; stateless sessions; CSRF/basic/form login/logout disabled; no OIDC issuer, login, roles or token issuance implemented; no API business route enabled. Tenant ownership is represented only by initial tables and is not yet enforced by domain endpoints. Do not represent this as tenant-isolation proof. The API logs a Spring-generated development password for the unused default in-memory user; no authentication mechanism is active.

Privacy: synthetic local state only. Data retention, deletion/export, legal basis, region, controller/processor roles and backup expiry need further decisions. Reliability: health probes exist; no numeric SLO/RTO/RPO, durable backup or provider recovery configuration. UX: the status shell uses semantic HTML, system font and focus indicator only; it is not an approved design and does not close Phase 03 accessibility/responsive issues.

## 6. Tests and verification

Environment: Node 24.22.2 / npm 12.2.2; Maven 3.9.16 and Temurin JDK 25 provisioned in `/tmp/opencode/tools`; Docker and PostgreSQL server unavailable.

| Command | Result |
|---|---|
| `npm install --no-audit --no-fund` | PASS — 345 packages installed; `package-lock.json` generated. npm 12 blocked the `sharp` install script under its allow-scripts policy (not fatal to build). |
| `npm run typecheck` (`next typegen && tsc --noEmit`) | PASS — clean, including from a removed `.next` directory. |
| `npm run lint` (`eslint .`) | PASS — no findings. |
| `npm run build` (`next build`, Next.js 16.2.0 / Turbopack) | PASS — compiled, TypeScript checked, static pages generated (`/`, `/_not-found`). |
| `next start` + `curl http://127.0.0.1:3123/` | PASS — HTTP 200 with expected foundation content. |
| `mvn -B -ntp -f apps/api/pom.xml verify` (JDK 25, Maven 3.9.16, Spring Boot 4.2.0) | PASS — BUILD SUCCESS; Tests run: 4, Failures: 0, Errors: 0, Skipped: 1. `SecurityDefaultDenyTest` 3/3 passed (health 200; `/api/v1/anything` 401; `/` 401). `PostgresMigrationTest` skipped because `TEKORA_TEST_DB_URL` is unset locally. Jar built and repackaged. |
| PostgreSQL migration execution | NOT RUN locally — no PostgreSQL server/Docker. The CI workflow supplies a PostgreSQL 18.7 service and sets `TEKORA_TEST_DB_URL` so `PostgresMigrationTest` runs there. |
| CI workflow execution | NOT RUN — workflow is written but not pushed/executed. Do not claim CI success. |

Tests added are limited to health availability, deny-by-default route behavior and (in CI) migration application. They do not prove tenant isolation, accessibility conformance, production security or operational readiness.

## 7. Exit gate and risks

Current status remains **PARTIAL** until the PostgreSQL migration is executed (CI or a provisioned local environment), CI succeeds on a Phase 05 branch, and an independent diff/secret review completes. Locally, web typecheck/lint/build/runtime and Java compilation plus security tests are verified.

Known blockers: no local Docker/PostgreSQL server; no commit/push authorization in this session; exact identity provider and authorization claim mapping remain undecided (DEC-TECH-014). Before closure, update the remote branch head and record CI evidence. Next phase requires explicit owner approval after the Phase 05 exit gate.

Known risks: the H2 test profile does not validate PostgreSQL SQL compatibility; the Compose PostgreSQL tag `18.7` and the Postgres 18 volume path must be confirmed when Docker is available; npm's blocked `sharp` install script may limit image optimization at runtime; and `mvn`/JDK were provisioned only in `/tmp/opencode/tools`, so a fresh environment must install them via an approved method.
