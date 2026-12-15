# TEKORA — OpenCode Start Here

**Purpose:** One direct entry point for OpenCode implementation. The canonical product requirements remain in the Blueprint and supporting documents; current execution authorization and safety boundaries are defined in `docs/OPENCODE_EXECUTION_MODE.md`.

## Current project state

The repository has progressed beyond the original documentation-only baseline. Do not rely on old audit snapshots. Inspect the actual checkout, Git status, source tree, migrations, tests and latest CI before acting.

**Current active phase:** Phase 06 — Core Service Development.
**Owner authorization:** Phase 06 implementation is explicitly authorized. Do not repeat completed discovery phases or ask for the same authorization again.
**Current objective:** Resolve existing build/CI blockers, complete the approved Phase 06 work packages, integrate the real frontend/API workflows, test, verify and document.

## Required first command

Start a new OpenCode session with the **Build** agent and run:

```text
/tekora-execute
```

Do not use the read-only `/tekora-start` or `/tekora-audit` workflow as the implementation entry point. Those commands are historical discovery workflows and must not block the already-authorized Phase 06 work.

## Mandatory reading

1. `AGENTS.md`
2. `docs/OPENCODE_EXECUTION_MODE.md`
3. `README.md`
4. `MASTER_IMPLEMENTATION_PROMPT.md`
5. `docs/MASTER_PLATFORM_BLUEPRINT.md`
6. `docs/IMPLEMENTATION_EXECUTION_PLAYBOOK.md`
7. `docs/TECHNICAL_DECISION_REGISTER.md`
8. `docs/ENGINEERING_ENVIRONMENT_AND_OPENCODE_RUNBOOK.md`
9. `docs/reports/2026-12-11-PHASE-06-PREPARATION.md`
10. Relevant Phase 06 architecture, requirements, source, migrations, tests and CI logs.

If older documents conflict by requiring read-only discovery, a new Phase 00 audit, or another owner approval before Phase 06, follow `docs/OPENCODE_EXECUTION_MODE.md` for this authorized scope. Preserve their historical content and requirements; do not silently delete or shorten them.

## Execution sequence

1. Verify current branch, HEAD, working tree, repository tree and latest CI.
2. Reproduce and fix the highest-priority PostgreSQL migration/CI blocker safely.
3. Complete WP-06-01 Catalog & Offers.
4. Complete WP-06-02 Quotes & Orders.
5. Complete WP-06-03 Provisioning operation lifecycle.
6. Complete WP-06-04 Billing & Finance within the approved sandbox boundary.
7. Complete WP-06-05 database integrity, security and regression testing.
8. Integrate the next coherent frontend workflow with real APIs.
9. Run verification, review the diff, update README/Blueprint/requirement status and write a dated evidence-based report.

Do not jump to Phase 07 while Phase 06 has unresolved critical acceptance criteria or broken CI.

## Autonomy and safety

Proceed without routine approval for reversible repository changes, local development, test runs, and documentation. Ask only for scope/commercial/legal decisions, external credentials/contracts, real costs, third-party effects, or irreversible/production operations.

Never expose secrets, modify real `.env` files, force-push, destructively reset Git/databases, deploy publicly, change live DNS, create paid production resources, send real customer messages, process real payments, issue live control numbers, or perform external security testing without separate explicit authorization.

## Delivery standard

No plan-only output. Deliver working code and test evidence. Report exact commands and results. Use DONE, PARTIAL, BLOCKED, BROKEN, MISSING and NEEDS VERIFICATION accurately. Update root and module documentation to match verified implementation. Preserve the complete 22-category product scope.
