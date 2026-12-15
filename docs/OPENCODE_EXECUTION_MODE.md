# TEKORA — OpenCode Implementation Mode

**Authority:** Project-owner execution authorization, 15 December 2026.
**Applies to:** OpenCode sessions in this repository.
**Precedence:** This file is the current execution override. Where older documents still say discovery-only, read-only first session, wait for another implementation authorization, or default to Plan mode, this file supersedes those instructions for the already-approved Phase 06 scope. It does not authorize production or irreversible external actions.

## 1. Stop planning loops; implement

The owner has explicitly authorized OpenCode to begin implementation and deliver working, tested output. Do not repeat Phase 00 discovery, redo completed Phase 01–05 work, or produce another plan-only report. Read the existing reports and inspect the current checkout once, then act.

Use the existing phase, decisions, requirements, work packages and source code as the baseline. Do not assume historical audit snapshots describe the current checkout. Reconcile actual Git status, branch, HEAD, source, migrations, tests and latest CI before changing files.

Phase 06 is the active implementation phase. DEC-002 and the Phase 06 preparation report record the approved bounded scope. Continue Phase 06; do not jump to Phase 07 while Phase 06 acceptance criteria or critical CI failures remain unresolved.

## 2. Execution order

Work in dependency order and finish each coherent vertical slice before starting unrelated work:

1. **Baseline and CI remediation**
   - Inspect current branch, HEAD, working tree and latest GitHub Actions result.
   - Reproduce the PostgreSQL migration failure locally using the documented test profile.
   - Inspect V4, V6 and Flyway schema history before modifying any migration.
   - V4 creates `resource_project_idx`; V6 also attempts to create it. Resolve this safely. If V6 has only been applied to disposable local/CI databases, correct the forward migration so fresh databases migrate cleanly. If any shared database has applied V6, preserve checksum/history and document a controlled repair path; never reset or drop a real database to hide the failure.
   - Run the full API verification and web checks after remediation.

2. **WP-06-01 — Catalog and offers**
   - Complete real category/product/offer read workflows against persisted data.
   - Validate pagination, filters, sorting, stable response contracts and empty states.
   - Preserve the full 22-category catalogue and approved product scope. No fake offers or fabricated prices.

3. **WP-06-02 — Quotes and orders**
   - Complete quote snapshots and order creation/acceptance with transactional integrity.
   - Validate ownership, pricing snapshots, expiry/status transitions, duplicate commands and concurrent requests.
   - Never invent tax, supplier cost, payment success or commercial approval.

4. **WP-06-03 — Provisioning**
   - Complete the provider-neutral operation lifecycle and resource desired/observed state.
   - Idempotency must bind the key to resource ID, operation type and canonical request payload, not payload alone.
   - Handle concurrent duplicate keys correctly under PostgreSQL transaction semantics. Do not catch a unique-constraint exception and query again in an already-aborted PostgreSQL transaction; use a safe conflict strategy such as INSERT ... ON CONFLICT DO NOTHING followed by a read, or a verified savepoint approach.
   - Keep provider execution sandboxed/disabled until a real provider, contract, credentials, region, capability and explicit live authorization are verified. Never claim live provisioning when only the operation skeleton exists.

5. **WP-06-04 — Billing and finance**
   - Complete invoice/credit-note/receivable consistency and audit behavior within approved scope.
   - Keep invoice, payment transaction and Tanzania control-number lifecycles distinct.
   - Do not connect live money movement, issue real control numbers, or mark payments settled without verified provider evidence and separate authorization.

6. **WP-06-05 / remediation — Integrity, security and tests**
   - Enforce server-side organization/project/resource ownership and deny-by-default access.
   - Test IDOR/BOLA and cross-tenant access for every relevant read and mutation.
   - Validate pagination bounds, request validation, database constraints, concurrency, idempotency and state transitions.
   - Add regression tests for every repaired defect.

7. **Frontend integration**
   - Inspect the existing Next.js app and design baseline. Build the next useful customer-facing vertical slice, connected to real backend APIs.
   - Prioritize a coherent service catalogue → offer detail → quote/order → account/workspace experience, with honest loading, empty, validation, error and unavailable states.
   - No static fake production data, dead buttons, placeholder success, or disconnected mock dashboard. If an API capability is not ready, label it accurately and keep the interface functional around the real available capabilities.

8. **Documentation and delivery**
   - Update root README and affected module READMEs to match verified reality.
   - Update requirement status and Blueprint progress without deleting or shortening existing scope.
   - Write a dated Phase 06 implementation report with changed files, migrations, API/UI behavior, exact commands, test results, screenshots only if genuinely captured, known gaps, risks and next work.
   - Review `git diff --check`, full diff, tests and Git status before reporting.

## 3. Work autonomously within the approved scope

- Do not ask for approval for routine code edits, local test runs, non-destructive dependency installation required by the existing lockfiles, test fixtures, local containers, documentation updates or reversible implementation decisions.
- If a decision is reversible and inside the approved Phase 06 scope, choose the safest conventional option, record the rationale and proceed.
- Ask only when a decision changes product/commercial scope, requires a legal/regulatory interpretation, requires external credentials or provider contracts, incurs real costs, affects third parties, or is irreversible/production-impacting.
- If blocked by missing credentials or external provider access, finish the provider abstraction, sandbox contract, tests and documentation; do not stop all unrelated work.
- Do not re-ask the owner to approve Phase 06. That authorization has already been given.

## 4. Safety boundaries that remain

Routine development is unrestricted within the repository. These boundaries are not removed:

- Never expose, print, copy, commit or transmit secrets or real customer data.
- Never edit real `.env` files or secrets directories. Use documented variable names and sanitized examples.
- Never use force push, destructive Git resets/cleans, destructive database resets, or unreviewed deletion.
- Never run production migrations, deploy publicly, change live DNS, register domains, create paid cloud resources, send real email/SMS, process real payments, issue real control numbers or conduct external security tests without separate explicit authorization.
- Do not merge or push unless the owner explicitly asks. Local branch commits are allowed after verification.
- Do not disable security controls or weaken tenant isolation to make tests pass.

## 5. Definition of done for each work package

A work package is DONE only when:
- Acceptance criteria are satisfied by working code.
- Tests cover success, validation, failure, authorization, boundary and concurrency cases as relevant.
- Exact test commands and real results are recorded.
- Security and tenant isolation are verified.
- API/UI behavior is connected end-to-end where in scope.
- Documentation reflects the actual implementation.
- No known critical regression or unresolved build failure is hidden.

Otherwise report PARTIAL, BLOCKED, BROKEN, MISSING or NEEDS VERIFICATION and continue with other independent work.

## 6. First session instruction

Immediately execute `/tekora-execute` using the Build agent. The first session must inspect the current repository state, verify the latest CI, then begin fixing the highest-priority Phase 06 blocker. Do not end after an audit or plan. Deliver code changes and test evidence in the same session wherever execution time and tools permit.
