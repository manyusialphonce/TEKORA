# TEKORA — OpenCode Start Here

**Purpose:** Direct entry point for the already-authorized Phase 06 implementation.
**Repository:** `manyusialphonce/TEKORA`, default branch `main`.
**Scope authority:** `docs/decisions/DEC-002-mvp-scope.md`.

## Current state at 15 December 2026

The repository contains a Next.js foundation shell, Spring Boot API modules for catalog, orders, provisioning and an existing billing skeleton, Flyway migrations V1–V6, tests, Docker Compose and GitHub Actions CI. This is partial implementation, not a production-ready customer platform.

Latest inspected CI run `49488777964`:
- Web typecheck/lint/build: PASS.
- API PostgreSQL migration verification previously failed because `resource_project_idx` was created in V4 and again in V6. The duplicate V6 statement was removed in commit `c19d8915687fb897a0c1a3bd91d1f2d1b30127e`; CI run [49506123399](https://github.com/manyusialphonce/TEKORA/actions/runs/49506123399) passed both Web and API jobs (30 tests, 0 failures/errors).
- npm install reported 3 vulnerabilities (2 high, 1 critical); advisory details still require review.

The API security configuration currently allows health probes only and denies all other routes. No authentication/identity issuer is configured. Do not expose quote/order/resource mutations until identity and server-side tenant authorization are real and tested.

## Required first command

Open a new OpenCode session in the TEKORA repository, select the **Build** agent and run:

```text
/tekora-execute
```

Do not run `/tekora-start` or `/tekora-audit` as a prerequisite. They remain read-only audit commands for a separately requested fresh audit.

## Mandatory reading

1. `AGENTS.md`
2. `docs/OPENCODE_EXECUTION_MODE.md`
3. `docs/decisions/DEC-002-mvp-scope.md`
4. `README.md`
5. `docs/MASTER_PLATFORM_BLUEPRINT.md`
6. `docs/IMPLEMENTATION_EXECUTION_PLAYBOOK.md`
7. `docs/TECHNICAL_DECISION_REGISTER.md`
8. `docs/reports/2026-12-11-PHASE-06-PREPARATION.md`
9. Relevant source, migration, test and CI files.

If older historical documents say implementation is not started or require another approval, follow the current 15 December owner authorization for DEC-002 only. Preserve historical records; do not silently rewrite history.

## Execution sequence

1. Verify current checkout, branch, HEAD, working tree and latest CI.
2. Preserve the passing V6 migration baseline; inspect local Flyway history before applying the updated migration to any existing local database.
3. Inspect npm audit advisories and resolve only compatible, reviewed dependency updates; do not run `npm audit fix --force`.
4. Complete WP-06-01 read-only catalogue discovery: verify/seed all 22 approved category parents from canonical docs, correct pagination validation, invalid cursors and unpublished parent-product offer filtering; do not create mock SKUs/prices.
5. Complete WP-06-02 quote/order foundation with immutable snapshots, transaction integrity and idempotency. Keep routes denied until authentication and tenant authorization are verified.
6. Complete WP-06-03 provider-neutral provisioning operation skeleton, UNKNOWN handling and concurrency-safe idempotency. No live providers.
7. Complete WP-06-05 PostgreSQL CI and cross-cutting regression/security tests.
8. Update README, requirements/Blueprint progress and a dated evidence-based report.

## Explicit scope exclusions

- Do not extend WP-06-04 Billing & Finance until separately clarified/approved; the existing code is to be audited, not extended.
- No payment processing, control-number issuance/collection, tax calculation or settlement.
- No live domain registration, DNS changes, hosting fulfilment, provider integrations or paid infrastructure.
- No production deployment.
- No broad customer portal/checkout UI. The current web shell remains a foundation.

All 22 service categories remain long-term scope. This MVP implements only the shared control-plane slice approved by DEC-002.

## Autonomy and safety

Proceed without routine approval for reversible code changes, local development, tests and documentation. Ask only for scope expansion, legal/commercial/identity decisions, external credentials/contracts, real costs, third-party effects or irreversible/production actions. Never expose secrets, edit real `.env`, force-push, destructively reset Git/databases, weaken authorization or claim unrun tests passed.

## Delivery standard

Deliver working code and evidence, not another plan. Report changed files, exact commands, actual test outcomes, security checks, blockers and next implementation task. Keep README and phase reports accurate.


---

## Current owner-authorized execution entry point — 23 December 2026

The owner has now authorized autonomous repository-local implementation across the approved TEKORA roadmap through Phase 12, including a reproducible local environment and browser-visible integrated application.

**Use this command for current work:**

```text
/tekora-build
```

Start OpenCode from the TEKORA repository root, select the **Build** agent and run `/tekora-build` in a new session.

Read `docs/OPENCODE_AUTONOMOUS_EXECUTION.md` first. It supersedes the historical Phase 06-only execution instructions in older sections of this document for current implementation authorization. The old `/tekora-execute` command is retained for historical/bounded Phase 06 execution and is not the current all-roadmap entry point. `/tekora-start` remains a read-only audit command.

The autonomous command is authorized to perform routine local implementation, tests, browser verification, documentation and feature-branch Git work without repeated routine approval. Production deployment, live money/provider actions, secrets, destructive changes and other irreversible external actions remain protected.

**Expected final handoff:** a reproducible local start command, a real integrated browser preview URL (normally `http://localhost:3000`), actual browser-tested workflows, CI/test evidence, exact branch/commit and explicit remaining external activation blockers.
