---
description: Autonomously implement TEKORA end-to-end and verify the integrated app in a browser
agent: build
---

The project owner has authorized autonomous repository-local implementation across the approved TEKORA roadmap through Phase 12. Routine approval between tasks and phases is not required.

Read and follow these sources of truth:
1. `docs/OPENCODE_AUTONOMOUS_EXECUTION.md` — current end-to-end execution contract.
2. `AGENTS.md` — security, architecture, product and engineering rules.
3. `docs/MASTER_PLATFORM_BLUEPRINT.md` — complete product design and requirements.
4. All approved decision records under `docs/decisions/`.
5. Canonical 22-category catalogue, requirements registers, architecture, design system, pricing/SKU catalogue and relevant phase reports.
6. Current source code, migrations, tests, CI and local runbooks.

Execution:
- Inspect git status, branch, HEAD, remotes and branch divergence first. Preserve every existing change and commit. Do not reset, force-push, overwrite unknown work or merge divergent branches blindly.
- Reconcile stale/historical phase instructions against the latest repository evidence and the autonomous execution contract. Preserve historical reports; add dated current-status corrections.
- Do not repeat a plan-only audit. After a concise gap summary, immediately implement the highest-priority missing end-to-end work.
- Complete approved requirements across all phases through Phase 12. Continue automatically between phases once evidence-based acceptance criteria pass; do not ask for routine approval.
- Implement real frontend + backend + database + authorization + tests. No dead controls, fake metrics, fabricated catalog products/prices, fake provider success or mock data presented as production.
- Preserve all 22 service categories and the complete TEKORA product vision.
- Fix existing code rather than rebuilding completed modules. Use safe, forward-only migrations and test on PostgreSQL.
- Run tests, typecheck, lint, build, security checks and CI; fix failures and record exact evidence.
- Establish a reproducible local development workflow for Windows PowerShell and provide one practical command to start the integrated web/API/dependencies where feasible.
- Start the application and verify the real frontend in a browser at the configured local URL (normally http://localhost:3000). Exercise key workflows and responsive layouts with available browser automation; capture genuine screenshots. If browser automation is unavailable, start services, verify HTTP/health and provide exact URL/commands without claiming browser inspection.
- Update README, setup/runbook, requirement traceability, decision register and dated phase reports.
- At the end, report actual branch/commit, changed files, working browser URL, how to run it, tested workflows, exact test/CI results and remaining blockers.

Do not weaken security or expose secrets to remove friction. Production deployment, live payments/control numbers, live DNS/domain actions, real customer messages, paid infrastructure, destructive operations and legal/provider activations remain gated. If such a dependency blocks one integration, implement safe local/test functionality and continue unrelated work.

Do not stop at documentation or a dashboard shell. The outcome must be a working, integrated TEKORA platform visible in the browser, with honest evidence and clearly identified external activation limits.
