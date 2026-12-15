---
description: Execute approved TEKORA Phase 06 implementation work and deliver tested code
agent: build
---

You are authorized to implement TEKORA Phase 06. Read, in this order:
1. AGENTS.md
2. docs/OPENCODE_EXECUTION_MODE.md
3. README.md
4. docs/MASTER_PLATFORM_BLUEPRINT.md
5. docs/IMPLEMENTATION_EXECUTION_PLAYBOOK.md
6. docs/TECHNICAL_DECISION_REGISTER.md
7. docs/reports/2026-12-11-PHASE-06-PREPARATION.md
8. Relevant Phase 06 architecture, module source, tests, migrations and latest CI logs.

Then execute the instructions in docs/OPENCODE_EXECUTION_MODE.md. The owner has already authorized Phase 06 implementation; do not ask for another approval and do not return a plan-only response.

Start by inspecting git status, current branch/HEAD, latest CI and the actual source tree. Fix the PostgreSQL migration/CI blocker safely, then proceed through WP-06-01 to WP-06-05 in dependency order. Complete and test one coherent vertical slice at a time. Continue with independent in-scope tasks if an external provider is blocked.

Do not push, merge, deploy, touch production, use live credentials, process real payments or perform irreversible operations. Do not expose secrets. Keep all 22 service categories and all existing documentation requirements intact.

At the end of each work session, provide a concise implementation report: files changed, behavior delivered, commands run, exact test outcomes, blockers and next concrete implementation task. Update the repository README and dated Phase 06 report with verified evidence. Never claim unrun tests passed.
