---
description: Execute the owner-authorized TEKORA Phase 06 Minimal Control Plane scope
agent: build
---

The project owner has authorized implementation within DEC-002. Read:
1. AGENTS.md
2. docs/OPENCODE_EXECUTION_MODE.md
3. docs/decisions/DEC-002-mvp-scope.md
4. README.md
5. docs/MASTER_PLATFORM_BLUEPRINT.md
6. docs/IMPLEMENTATION_EXECUTION_PLAYBOOK.md
7. docs/TECHNICAL_DECISION_REGISTER.md
8. docs/reports/2026-12-11-PHASE-06-PREPARATION.md
9. Relevant source, migrations, tests and current GitHub Actions logs.

Do not repeat Phase 00–05, request the same authorization again, or return a plan-only response. Inspect the actual checkout, branch/HEAD/status and latest CI once, then implement.

Follow docs/OPENCODE_EXECUTION_MODE.md exactly. Begin by verifying the V6 duplicate-index correction against PostgreSQL CI and inspect npm audit findings. Check local Flyway history before applying the changed V6 migration. Then complete only DEC-002 scope: read-only catalogue discovery (CAT-01–CAT-22), quote/order foundation, provider-neutral provisioning operation skeleton, and PostgreSQL CI verification with cross-cutting security/tenant tests.

Do NOT extend Billing/Finance (WP-06-04) or build a broad customer portal. Keep all payment/control-number, identity, live-provider, paid-resource, DNS/domain and production actions blocked as documented. Do not expose mutations without verified authentication and tenant authorization. Do not push, merge, deploy, expose secrets or destructively reset databases.

At the end, update README and a dated report with changed files, behavior delivered, exact commands, actual test results, blockers and next concrete task. Never claim unrun tests passed.
