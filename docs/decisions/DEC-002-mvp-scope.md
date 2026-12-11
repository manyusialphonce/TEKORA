# DEC-002 — MVP Scope Approval Decision Record

**Decision ID:** DEC-002  
**Title:** First MVP products/SKUs — Candidate A: Minimal Control Plane  
**Status:** APPROVED  
**Date:** 11 December 2026  
**Approver:** Project Owner  
**Recorder:** OpenCode (implementation agent)  
**Participants:** Project Owner (approver), OpenCode (decision recorder)

---

## 1. Decision

**DEC-002: APPROVED — Candidate A: Minimal Control Plane.**

The first MVP scope is the Minimal Control Plane, comprising shared control-plane capabilities only. No live domain registration, hosting fulfilment, payment processing, control-number collection, or category-specific provisioning is authorized under this MVP approval.

---

## 2. Approved MVP Scope (included)

| Item | Description | Category reference |
|---|---|---|
| Read-only catalog discovery | Catalog categories, products, offers, eligibility filtering; public read with policy filtering | CAT-01–CAT-22 (shared foundation) |
| Order creation | Customer intent, immutable quote snapshot, order lifecycle states (pending/accepted/rejected/cancelled) | Orders context |
| Provisioning operation skeleton | Desired/observed resource state, operation workflow, idempotent provisioning command, UNKNOWN state handling — **no live external provider execution** | Provisioning & Resources context |
| Health and monitoring endpoints | Health probes only; all other API routes denied by default | Phase 05 foundation |

---

## 3. Explicit Exclusions

| Exclusion | Reason |
|---|---|
| Live domain registration / `.tz` DNS | DEC-TECH-015 BLOCKED — `.tz` registrar eligibility not verified |
| Hosting fulfilment | No provider contract, capacity, or operational evidence |
| Payment processing / control-number collection | DEC-TECH-016 BLOCKED — legal classification and licensed provider not verified |
| Category-specific provisioning | No provider adapter, E2–E5 evidence, or per-SKU contract |
| Live money, real SMS/email, production deploy | Not authorized under DEC-002 |

---

## 4. Target Segment

**Internal operations and invited early developer participants.** This is an initial controlled pilot segment. It is **not** a claim of validated market demand (GAP-01 remains MISSING — demand evidence is UNKNOWN).

---

## 5. Launch Geography

**Tanzania** is the initial operating context (DEC-009 APPROVED 11 December 2026). This does **not** authorize regulated services or external provider integrations without their separate approvals.

---

## 6. Support Model

**Business-hours email support for the controlled pilot.** No contractual numeric SLA is authorized (DEC-010 APPROVED 11 December 2026). Severity definitions and response targets remain operational proposals until separately approved.

---

## 7. Demand Evidence

**UNKNOWN.** No customer demand evidence has been recorded. Per PHASE_01 §9, all MVP scoring weights remain UNKNOWN; no neutral score is substituted.

| Weight | Score | Basis |
|---|---|---|
| Customer value/pain (20%) | UNKNOWN | No demand evidence |
| Demand evidence (15%) | UNKNOWN | No demand evidence |
| Cross-category leverage (15%) | UNKNOWN | No demand evidence |
| Technical feasibility (10%) | UNKNOWN | No evidence-backed score |
| Operational readiness (10%) | UNKNOWN | No demand evidence |
| Provider/legal readiness (10%) | UNKNOWN | No evidence-backed score |
| Unit economics/cost exposure (10%) | UNKNOWN | No demand evidence |
| Security/privacy/regulatory risk (10%) | UNKNOWN | Reverse-scored; no evidence |

---

## 8. Provider Evidence Level

**E1 at most** — public documentation only for shared foundation capabilities. No provider is approved; no E2–E5 evidence exists for any MVP capability.

---

## 9. Legal Gate

- No regulated services authorized.
- Tanzania initial context; `.tz` registrar route (DEC-TECH-015) and payment/control-number provider (DEC-TECH-016) remain BLOCKED.
- Qualified legal/tax/privacy review required before any regulated capability (GAP-05).

---

## 10. Technical Dependencies

- Phase 05 foundation: Next.js web shell (`apps/web`), Spring Boot API with deny-by-default security (`apps/api`), Flyway migration (`organization`, `organization_membership`), loopback-only local PostgreSQL Compose service, CI workflow.
- DEC-TECH-001–012 APPROVED at conceptual baseline level (stack, topology, API style, event pattern, local environment, CI, E2E, observability).
- DEC-TECH-013/014/017/018 PENDING; DEC-TECH-015/016 BLOCKED.

---

## 11. Cost/Margin

**UNKNOWN.** No supplier costs, current quotes, FX/tax, or margin floor verified. No TEKORA retail price approved under this decision.

---

## 12. Security/Privacy Review

- Deny-by-default API: only `/actuator/health` and probe subpaths public; all other routes return 401.
- Stateless sessions; CSRF/basic/form login/logout disabled.
- No identity issuer, login, roles, or token issuance (DEC-TECH-014 PENDING).
- Tenant/workspace/project/resource ownership enforced server-side at data layer.
- No credentials or tokens stored in business tables.
- Audit events append-only for privileged financial actions.
- No live provider or security testing authorized.

---

## 13. Support Owner and Runbook

- Support owner: TBD (business-hours email only; no numeric SLA).
- Runbook: None approved. To be created before pilot expansion.

---

## 14. Included vs. Excluded Features

| Included | Excluded |
|---|---|
| Catalog discovery (read-only) | Live domain registration |
| Order creation | Hosting fulfilment |
| Provisioning skeleton (no live provider) | Payment processing |
| Health/monitoring endpoints | Control-number collection |
| Immutable quote/order snapshots | Category-specific provisioning |
| Idempotency keys on mutations | `.tz` registration |
| Tenant isolation at data layer | Live money / real SMS / email |
| Append-only audit events | Production deployment |

---

## 15. Sandbox/Live Status

**Sandbox only.** No live money. No live provider calls. No real customer data. Sandbox/simulated events must be unmistakably labelled SIMULATED and isolated from live behavior.

---

## 16. Acceptance Tests

Mandatory test scenario IDs applicable to DEC-002 scope:

| TST ID | Scenario | Coverage |
|---|---|---|
| TST-001 | Duplicate command same idempotency key | WP-06-02, WP-06-03 |
| TST-002 | Same idempotency key, different payload | WP-06-02, WP-06-03 |
| TST-003 | Concurrent purchase | WP-06-02 |
| TST-004 | Upstream success with response timeout (UNKNOWN) | WP-06-03 |
| TST-019 | Cross-tenant access denial | All WPs |
| TST-020 | Privilege escalation / revoke behavior | All WPs |

Acceptance is not DONE until test method, result, and inspectable evidence exist.

---

## 17. Rollback / Exit

- Order cancellation state; immutable snapshots; corrections via linked credit/adjustment records.
- No destructive mutation reversal needed (immutable snapshots).
- Provisioning compensation workflow; manual review path for UNKNOWN outcomes.
- Exit trigger: before any live provider integration, before any paid resource, before any Category-specific SKU goes live.

---

## 18. Decision Rationale and Alternatives Considered

**Candidate A (Minimal Control Plane) — APPROVED.** Lowest delivery complexity, fastest time to market, lowest security/compliance risk. Builds directly on Phase 05 foundation. No dependency on BLOCKED provider routes (DEC-TECH-015/016) or PENDING identity decision (DEC-TECH-014). Validates the shared control plane before adding category-specific workloads.

**Candidate B (Domains + Hosting) — NOT APPROVED for MVP.** Blocked on `.tz` registrar legal/provider verification (DEC-TECH-015 BLOCKED). Higher operational dependency.

**Candidate C (Developer Hub First) — NOT APPROVED for MVP.** Blocked on identity provider build-vs-buy (DEC-TECH-014 PENDING).

---

## 19. Change History

| Date | Change | Approver |
|---|---|---|
| 11 December 2026 | DEC-002 created and APPROVED (Candidate A: Minimal Control Plane) | Project Owner |

---

## 20. Review Trigger

Review before: (1) any live provider integration, (2) any paid resource or production deployment, (3) any Category-specific SKU going live, (4) any change to the approved MVP scope.

---

## 21. Linked Requirement IDs

- PLT-001–PLT-024 (shared platform requirements)
- CAT-01–CAT-22 (category parents; child IDs TBD per SKU)
- TST-001–TST-035 (test scenarios; TST-001/002/003/004/019/020 applicable)
- RSK-001–RSK-026 (risks; RSK-001 scope, RSK-003 payment license BLOCKING)
- DEC-001 (target customer segment — related, remains PENDING for validated segmentation)
- DEC-009 (geography — APPROVED 11 December 2026)
- DEC-010 (support — APPROVED 11 December 2026)
- DEC-TECH-001–012 (stack — APPROVED conceptual baseline)
- DEC-TECH-013/014/017/018 (PENDING); DEC-TECH-015/016 (BLOCKED)

---

**End of DEC-002 decision record.**
