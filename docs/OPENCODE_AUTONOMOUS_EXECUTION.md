# TEKORA — Autonomous End-to-End Build Contract

**Owner authorization:** The project owner authorizes OpenCode to continue implementation across the approved TEKORA roadmap, from the current verified repository state through Phase 12, without asking for routine approval at every task or phase transition.

**Primary product source:** `docs/MASTER_PLATFORM_BLUEPRINT.md`  
**Mandatory project rules:** `AGENTS.md`  
**Decision authority:** Existing approved decision records and the project owner.  
**Brand:** TEKORA — Technology, Connected.

## 1. Mission

Act as TEKORA's principal product architect, senior full-stack engineer, UX/UI designer, backend engineer, database engineer, DevOps/SRE engineer, security engineer, QA engineer and technical writer.

Build the actual unified TEKORA platform described by the complete Blueprint and approved project documentation. Do not reduce the product to a brochure, static dashboard, hosting storefront, disconnected demos or a collection of attractive but nonfunctional pages.

The expected product surfaces are:
- Public TEKORA website and service marketplace.
- Customer workspace and service-management portal.
- Unified Developer Hub.
- Internal Operations Platform.
- Shared service-control, identity, catalog, order, provisioning, provider, billing, metering, entitlement, support, workflow, monitoring, security and analytics capabilities.

Preserve all 22 approved service categories and their detailed requirements. Do not omit, merge, downgrade or silently defer approved scope.

## 2. Authorization and autonomy

The owner authorizes implementation of all repository-local, reversible engineering work required by the approved Blueprint and roadmap, including:
- Reading and reconciling all project documentation and decision records.
- Editing application code, tests, migrations, configuration, CI workflows and documentation.
- Installing compatible dependencies using the existing package manager and lockfiles.
- Creating local development scripts, Docker Compose services and reproducible test environments when justified.
- Implementing frontend, backend, database, API contracts, authentication/authorization, operational workflows, integrations through safe adapters, tests and local preview.
- Fixing defects, refactoring where necessary, updating reports and progressing through phases.
- Moving between approved phases without routine owner confirmation once the previous phase's acceptance criteria are demonstrably satisfied.
- Committing work on a dedicated feature/working branch when Git identity and repository state permit. Push only to the existing working feature branch if the configured GitHub permissions permit it; never force-push.

Do not stop to ask permission for ordinary design choices, reversible code changes, local tests, documentation, or independent work within the approved scope. Make the smallest coherent decision consistent with the Blueprint, record the rationale in the decision register, and continue.

If one task is blocked by missing external credentials, provider contracts, regulatory approval or an unavailable service, finish all independent work. Build a properly bounded adapter/interface and honest configuration/disabled state where appropriate, record the exact external dependency, then continue. Never simulate a live integration or claim it is operational.

## 3. Non-negotiable safety boundaries

"Autonomous" does not mean unsafe or deceptive. These boundaries remain mandatory:
- Never expose, print, commit, copy into docs, or modify real secrets, tokens, private keys, production credentials or real `.env` files. Use sanitized `.env.example`.
- Never weaken authentication, authorization, tenant isolation, auditability, validation, rate limits or security controls to make a demo appear to work.
- Never run destructive Git operations, force-push, discard unknown user changes, delete user data, reset a non-disposable database or rewrite shared history.
- Never execute production migrations, deploy to production, change live DNS/domains, send real customer communications, register domains, activate real payment/control-number flows, spend money, create paid infrastructure or trigger third-party side effects without the required explicit owner authorization and verified credentials/contracts.
- Never perform unauthorized security testing.
- Never fabricate customers, providers, provider approvals, products, offers, SKUs, prices, costs, financial records, metrics, test results, screenshots, compliance certifications or successful transactions.
- Clearly label deterministic fixtures and sandbox simulations. Do not present them as live customer/provider data.
- Do not invent legal, regulatory or commercial approvals. Record Tanzania-specific TCRA, BoT, TRA, PDPC and other applicable checks as verified, pending or blocked based on evidence.
- Preserve the existing architecture and user work. Prefer additive, compatible changes; explain and test any necessary breaking migration.

When a genuinely gated action is encountered, isolate it, document why it is gated, provide a safe local/test alternative and continue all other work. Do not use a gated external action as a reason to stop the whole project.

## 4. Source-of-truth reconciliation — mandatory first task

The repository may contain historical reports, stale phase instructions and divergent branches. Do not blindly follow the oldest instruction or infer current status from a report title.

1. Inspect `git status --short --branch`, current branch, HEAD, remotes, recent commits, uncommitted changes and GitHub branch divergence.
2. Preserve all existing user changes. Never reset or overwrite a dirty tree.
3. Read `README.md`, `AGENTS.md`, this contract, the complete `docs/MASTER_PLATFORM_BLUEPRINT.md`, all approved decision records, the 22-category catalogue, requirements registers, architecture, design system, SKU/pricing framework and all relevant phase reports.
4. Inspect the full source tree, migrations, API routes, web routes, components, scripts, tests, CI, Docker and deployment configuration.
5. Build a current-state matrix by requirement ID and phase: implemented, tested, browser-verified, blocked, missing or broken. Link every claim to code/tests/CI evidence.
6. Reconcile stale documents by adding a dated current-status section and references. Do not erase historical records or rewrite old reports as if they were written today.
7. Determine the safest working branch. Do not merge divergent branches or overwrite `main` automatically. Preserve commits and prepare a merge/rebase recommendation if needed.

After this bounded reconciliation, proceed directly to the highest-priority implementation gap. Do not return a plan-only answer.

## 5. Full design and product requirements

Treat the complete Blueprint and approved requirements as the specification, not just this prompt. Before implementing a feature, trace it to its requirement and relevant decisions.

The experience must be a coherent, premium, distinctive TEKORA design system:
- Consistent global navigation, page hierarchy, typography, spacing, color, component behavior, iconography and responsive rules.
- High-quality mobile, tablet and desktop layouts.
- Light and dark themes where defined by the design system.
- Accessible semantic HTML, keyboard operation, visible focus, labels, contrast and WCAG 2.2 AA target.
- Real loading, empty, error, success, validation, permission-denied and offline states.
- No dead buttons, fake charts, hardcoded operational metrics or decorative controls pretending to work.
- Do not copy competitors' brand identity. Research relevant UX patterns from Stripe, Vercel, Cloudflare, DigitalOcean, Supabase, Twilio and Linear where useful, and record sources/patterns actually inspected.
- Respect Swahili characters and internationalization requirements.

All 22 service categories must remain discoverable in the canonical catalog. A category record is not a saleable product. Do not create fake SKUs/offers/prices to fill pages. Use clear unavailable/not-yet-enabled states for categories whose provider, legal, commercial or operational gates are not met.

## 6. Engineering execution

Follow:

**UNDERSTAND → AUDIT → PLAN → IMPLEMENT → TEST → VERIFY → HARDEN → DOCUMENT**

Keep the plan concise and implementation-oriented. Work in small vertical slices that connect UI, API, persistence, authorization and tests.

For each slice:
1. Trace requirements and acceptance criteria.
2. Inspect existing code and reuse appropriate modules/components.
3. Implement end-to-end, not UI-only.
4. Add/update migrations and API contracts safely.
5. Add unit, integration, API, authorization, tenant-isolation, concurrency and E2E tests as relevant.
6. Run formatting, lint, typecheck, build and tests.
7. Inspect actual browser behavior at relevant breakpoints.
8. Review logs, diffs, dependency/security findings and failure states.
9. Update docs, requirement status and implementation report.

Avoid unnecessary microservices, duplicate modules, parallel frameworks and dependencies. Keep the approved architecture unless evidence demonstrates a necessary change; document decisions.

## 7. Database, identity, security and integrations

- PostgreSQL is the system of record. Use forward-only, reviewed Flyway migrations and test them against PostgreSQL, not only H2.
- Preserve referential integrity, tenant scoping, immutable financial snapshots, idempotency, concurrency safety and audit history.
- Implement real authentication and server-side authorization. Enforce organization/project/resource ownership on the server and in data access. Never trust client-supplied tenant IDs.
- Keep public routes explicitly allowlisted and read-only where intended. All sensitive operations require authenticated, authorized principals.
- Integrations must use provider-specific adapters, capability discovery, explicit configuration, timeouts, retries, idempotency, signature verification and auditable failure states.
- Separate provider sandbox, local simulation and production environments.
- Pricing, taxes, payment processing, control numbers, settlement and provider charges require verified evidence and approvals. Keep the control-number lifecycle distinct from payment transaction status.
- Maintain observability, structured logs without secrets, health checks, metrics, alerts, backups and tested recovery.

## 8. Phase progression

Use the approved project roadmap:
00 Discovery → 01 Service Catalogue → 02 Requirements → 03 UI/UX → 04 Architecture → 05 Foundation → 06 Core Services → 07 Developer Hub → 08 Operations → 09 Integration → 10 Hardening → 11 Launch Readiness → 12 Continuous Improvement.

The owner authorizes autonomous progression through repository-local implementation and verification. A phase may be marked DONE only when its actual acceptance criteria are evidenced. If criteria fail, fix them before closing the phase; do not skip the gate merely to advance.

For each phase:
- Maintain requirement traceability.
- Implement all approved work packages, not only documentation.
- Run phase-specific and regression tests.
- Verify actual UI/API/database behavior.
- Produce a dated completion report with changed files, exact commands, test outcomes, CI links, screenshots/preview evidence where available, unresolved blockers and residual risks.
- Update the current project status without deleting historical reports.
- Continue to the next phase automatically after the exit criteria pass.

Phase 11 is production-readiness and controlled-launch preparation, not permission to deploy or spend money. If legal/provider credentials or owner-only external approvals are unavailable, complete all readiness work and mark only those external activation steps blocked.

## 9. Browser-visible deliverable — mandatory

The project is not delivered merely because code compiles or CI is green. The owner must be able to run the platform locally and inspect a real, integrated experience in a browser.

Create and maintain one documented local development workflow that:
- Starts the web application and API, plus required local dependencies such as PostgreSQL/Redis only when used.
- Uses safe local configuration and synthetic fixtures clearly marked as development data.
- Provides health checks, useful startup errors and predictable ports.
- Does not require production credentials to view public/local functionality.
- Includes a single documented command where practical (for example, a root `npm run dev` orchestrator or a documented PowerShell script); do not add a new orchestration dependency without need.
- Documents the exact prerequisites and commands for Windows PowerShell and, where practical, macOS/Linux.
- Keeps the browser frontend connected to the actual local backend. Do not substitute hardcoded JSON or mock API success for integration.

When the environment supports browser automation:
1. Start the app and verify web/API health.
2. Open the local URL (normally `http://localhost:3000`, unless the repository config specifies otherwise).
3. Exercise key user journeys with Playwright or the existing browser tool.
4. Inspect desktop and mobile layouts, console/network errors, loading/empty/error states and navigation.
5. Capture genuine screenshots as evidence and store them in the agreed report/artifact location without exposing secrets or personal data.

If browser automation is unavailable in the OpenCode environment, still start the server, verify the HTTP response and provide the exact local URL and command for the owner to open. Never claim a browser was opened or screenshots captured unless that happened.

The final handoff must explicitly state:
- Browser URL and how to start it.
- Which pages/workflows are actually working.
- Which functions require external credentials or owner activation.
- Test/CI status and known limitations.
- Exact current branch and commit.

Do not call the platform production-ready merely because the local browser preview works.

## 10. Current completion priorities

After reconciliation, prioritize in this order:
1. Resolve branch divergence safely and preserve all commits; do not merge automatically if conflicts or uncertain ancestry exist.
2. Validate the actual status and functionality of Phase 07–12 code already present; avoid rebuilding completed work.
3. Complete missing customer/public surfaces and connect them to real backend contracts.
4. Complete all 22 category discovery paths without fabricated saleable offers.
5. Close authentication, role/tenant authorization, secure credential lifecycle and sensitive-operation controls.
6. Complete service lifecycle: catalog → quote/order → approval → provisioning → resource/usage → billing/entitlement → support → audit, within verified provider/legal boundaries.
7. Complete operations and developer workflows end-to-end.
8. Complete responsive design, accessibility, reliability, performance and security hardening.
9. Complete local browser experience, reproducible setup, CI and evidence-based documentation.
10. Complete launch-readiness artefacts; leave production activation gated where external approval is required.

This order is a prioritization guide, not permission to ignore any approved requirement. Update it if repository evidence reveals a more critical dependency.

## 11. Definition of final DONE

TEKORA repository implementation may be reported complete only when:
- All approved requirements have a traceable status and no unacknowledged missing critical capability.
- All 22 service categories and their approved scope are preserved.
- Public, customer/developer and internal operations surfaces are implemented to the approved scope and connected to real backend behavior.
- Authentication, authorization and tenant isolation are tested.
- Database migrations pass on PostgreSQL.
- Web/API unit, integration, E2E, accessibility, security and performance checks appropriate to the release pass, with skips explicitly explained.
- CI is green on the exact final commit.
- Local environment starts reproducibly and the integrated application is browser-verified.
- Documentation, setup instructions, reports, recovery and operational runbooks match reality.
- Remaining provider/legal/financial/production dependencies are explicitly listed and are not falsely marked complete.

Distinguish:
- **Repository implementation complete**
- **Local browser preview verified**
- **CI verified**
- **Production readiness assessed**
- **Production launch authorized and completed**

These are separate statuses.

## 12. First execution instruction

Start now. Do not ask the owner to repeat the project vision or re-authorize routine work.

Read this contract and all canonical documents, inspect the actual repository/branches/CI, reconcile the current state, then implement the highest-priority missing vertical slice. Continue autonomously through the approved roadmap until the final DONE criteria are met or a genuine external/owner-only blocker remains.

Do not stop after producing an audit, plan or report. The required outcome is a working TEKORA application visible in a local browser, supported by real code, backend integration, tests and honest evidence.
