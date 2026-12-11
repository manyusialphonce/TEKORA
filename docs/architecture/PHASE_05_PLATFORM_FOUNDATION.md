# Phase 05 — Platform Foundation

**Date:** 2026-12-10  
**Status:** PARTIAL (implemented and locally verified for web/API) — local/test foundation only. PostgreSQL migration execution and CI run remain pending; see `docs/reports/2026-12-10-PHASE-05-PLATFORM-FOUNDATION.md` for evidence.  
**Authorization:** Owner instructed “complete push and continue with next phase” after the Phase 04 baseline review. This opens Phase 05 for the foundation work package; no production operation, paid resource, provider activation or real customer data is authorized.

## Scope

Create the repository application structure, reproducible local web/API setup, CI baseline, identity/tenant data primitives, initial PostgreSQL migration and health/observability baseline. Preserve module boundaries; defer catalog, order, payment, provisioning, credentials, provider integrations and customer workflows to later approved phases.

## Requirement traceability

| Requirement | Foundation acceptance | Status |
|---|---|---|
| PLT-001 | Root web shell exists without implying product workflows are available | PARTIAL |
| PLT-003 | Organization and membership ownership primitives exist; no tenant data endpoint is exposed | PARTIAL |
| PLT-013 | No tokens/provider secrets are stored; local DB password comes from untracked environment | PARTIAL |
| PLT-014 | API denies all non-health requests; no role or operator capability is assumed | PARTIAL |
| PLT-022 | Health endpoint describes application health only; provider health is not fabricated | PARTIAL |
| PLT-023 | Migration history is versioned with Flyway; upgrade/rollback verification remains | PARTIAL |
| DEC-TECH-001–012 | Approved conceptual stack; exact runtime/tool versions selected for this foundation, conditional Redis/RabbitMQ omitted | DONE for this work package |

The role-code column is an opaque placeholder, not an authorization role definition. OIDC issuer, claim mapping, authorization policies, account recovery, MFA and staff separation remain pending under DEC-TECH-014 and the Phase 03 credential-permission follow-up.

## Tool versions selected for this foundation

- Node.js 24.22.2, matching the available local runtime and current LTS line.
- Next.js 16.2.0 and React 19.2.0; the Next.js documentation sets Node 20.9 as its minimum.
- Java 25 and Spring Boot 4.2.0.
- Maven 3.9.16 wrapper/runtime target; Maven is not installed on the current host.
- PostgreSQL 18.7 for the disposable local Compose service; PostgreSQL 18 remains supported through November 2030.
- GitHub Actions: checkout v7, setup-node v7, setup-java v6.

Version evidence was checked against official release/support sources on 2026-12-10: [Node release table](https://nodejs.org/en/about/previous-releases), [Next.js installation requirements](https://nextjs.org/docs/app/getting-started/installation), [Next.js 16.2 release](https://nextjs.org/blog/next-16-2), [React 19.2](https://react.dev/blog/2025/10/01/react-19-2), [Spring Boot 4.2.0](https://spring.io/blog/2026/11/19/spring-boot-4-2-0-available-now/), [Spring Boot system requirements](https://docs.spring.io/spring-boot/system-requirements.html), [Maven history](https://maven.apache.org/docs/history.html), [PostgreSQL support policy](https://www.postgresql.org/support/versioning/), and [GitHub Actions checkout/setup-node/setup-java](https://github.com/actions/checkout/releases), [setup-node](https://github.com/actions/setup-node/releases), [setup-java](https://github.com/actions/setup-java/releases). Recheck before upgrades; versions do not imply a production hosting choice.

## Boundaries and security defaults

- `apps/web` is a minimal accessible status shell; Phase 03 design and responsive/accessibility follow-ups remain required before product UI.
- `apps/api` is a single modular-monolith runtime. Product endpoints are not yet implemented.
- Only `/actuator/health` and its probe subpaths are permitted. Other routes are denied by default.
- The API does not issue or accept customer/provider API credentials. No identity issuer is configured.
- The local PostgreSQL credential is required through an untracked `.env`; there is no committed usable password.
- PostgreSQL is exposed only on loopback by Compose. The database volume is disposable development data; it is not a backup strategy.
- Flyway applies the first migration under the local profile. H2 in the test profile is only for the application-context/security smoke test and does not validate PostgreSQL SQL compatibility.
- OpenTelemetry export, external collector, metrics dashboards and alerts remain unconfigured. Actuator health is only a starting point.

## Local commands

```sh
cp .env.example .env
# Set a unique local-only TEKORA_DB_PASSWORD in .env before continuing.
docker compose up -d postgres
npm ci
npm run dev
mvn -f apps/api/pom.xml spring-boot:run -Dspring-boot.run.profiles=local
```

Before committing, run `npm run typecheck`, `npm run lint`, `npm run build`, and `mvn -f apps/api/pom.xml verify`. Never use real provider credentials or customer data in this setup.

## Deferred work

No production topology, hosting provider, identity provider, authorization matrix, provider credentials, external messaging, payments, paid infrastructure, backup/restore objectives, numeric SLO/RPO/RTO, secrets service, cache, broker or customer workflows are included. Local Docker and GitHub CI do not prove production readiness. Follow-up issues must carry these decisions into Phases 06–11 as appropriate.

