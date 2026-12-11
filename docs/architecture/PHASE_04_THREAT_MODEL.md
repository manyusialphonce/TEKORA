# Phase 04 — Platform Threat Model

**Date:** 2026-12-10  
**Status:** DESIGN-READY (15 threats), NEEDS VERIFICATION (3 threats) — architecture-level threat inventory with mapped controls, linked test scenarios and owner actions; no security assessment or certification is claimed.

## Scope and method

This first-pass threat model covers the public marketplace, customer portal, Developer Hub, internal operations, shared control plane, provider adapters, asynchronous events/webhooks, payment/control-number workflows, provisioning, data stores, analytics and support. It uses assets, trust boundaries, abuse cases and proposed mitigations as a design aid. It is not a penetration test, legal assessment, provider approval, or proof that controls exist. Detailed data-flow diagrams and risk scoring require approved product/API contracts.

Threat status summary: THR-01–THR-12 and THR-14–THR-16 are DESIGN-READY (controls specified, test scenarios mapped, phase-05 prerequisites identified). THR-13, THR-17 and THR-18 are NEEDS VERIFICATION pending RPO/RTO evidence, provider-exit analysis, and Tanzania PDPC privacy review.

## Assets and trust boundaries

**Critical assets:** identity sessions and recovery factors; organization/project membership and authorization policy; customer configuration and personal data; TEKORA API tokens and webhook signing secrets; provider credential material; payment and settlement references; invoice/order snapshots; provisioning commands and infrastructure state; audit evidence; backup encryption keys; operator identities and approval authority.

**Trust boundaries:** Internet to public edge; browser to API; tenant to tenant; customer portal to internal operator functions; application to identity provider; application to provider APIs; provider callbacks to webhook intake; event producer to broker/consumer; runtime to database/cache/object store/secret manager; CI/build artifacts to release runtime; analytics/support tools to restricted operational data.

## Threat register

| ID | Abuse case / threat | Impact | Proposed control and evidence required | Status | Linked tests | Owner action |
|---|---|---|---|---|---|---|
| THR-01 | Attacker steals session/token or abuses weak account recovery | Tenant compromise, service changes, data exposure | MFA for privileged roles, secure session lifecycle, throttled recovery, notification/audit; test auth/recovery and revoke behavior | DESIGN-READY | TST-020, TST-030 | DEC-TECH-014 decision; MFA/recovery design |
| THR-02 | BOLA/IDOR or policy bug exposes another tenant's project/resource | Cross-tenant data or infrastructure access | Server-side authorization on every object; tenant-scoped queries/constraints; adversarial isolation tests | DESIGN-READY | TST-019 | Implement server-side tenant-scoped authorization |
| THR-03 | Customer token is over-scoped, copied or not revoked effectively | Unauthorized API access | Project/environment scoping, least privilege, hash-at-rest where feasible, one-time reveal, audit, immediate revoke/cache invalidation; verify failed auth after revoke | DESIGN-READY | TST-020 | Credential lifecycle design in Phase 05 |
| THR-04 | Provider credential leaks through UI, logs, support, database or build | Provider account compromise and financial/service abuse | Secret manager boundary, opaque refs, no value in business DB/logs, operator-only access, rotation/revocation, scanning and access review | DESIGN-READY | TST-021 | Secret manager boundary design |
| THR-05 | Forged/replayed webhook changes payment or provisioning state | Fraudulent entitlement or duplicate side effects | Raw-body signature, timestamp/replay checks when supported, provider event dedupe, append-only observations and reconciliation; invalid/replay tests | DESIGN-READY | TST-005, TST-006, TST-007, TST-008 | Webhook signature/replay contract |
| THR-06 | Timeout is misread as failure; retry duplicates payment/provisioning | Financial loss or duplicate service | UNKNOWN state, idempotency, provider status lookup, reconciliation/manual review, prohibit blind retry; timeout-after-success test | DESIGN-READY | TST-004 | UNKNOWN/reconciliation handling design |
| THR-07 | Control number or screenshot is treated as payment evidence | Unpaid service provisioned | Keep control-number and payment lifecycles separate; authoritative provider verification and transaction matching; negative state-transition tests | DESIGN-READY | TST-014 | Control-number/payment separation design |
| THR-08 | Malicious operator or compromised staff account alters settlement, secrets or entitlements | Financial loss, concealment, customer impact | Role separation, dual approval for high-risk correction, reason/evidence, immutable audit, privileged session controls; approval audit tests | DESIGN-READY | TST-033 | Dual-control/approval workflow design |
| THR-09 | Provider adapter SSRF, unsafe URL, malformed response or compromised dependency | Internal network access, code/data compromise | Allowlisted endpoint configuration, egress restrictions, strict schema/size/time limits, dependency controls and review; authorized tests only | DESIGN-READY | TST-009 | Provider adapter allowlist design |
| THR-10 | Duplicate/out-of-order/poison event bypasses workflow invariant | Incorrect state or repeated action | Inbox dedupe, aggregate version checks, bounded retry/DLQ, manual replay approval and idempotent handlers | DESIGN-READY | TST-032 | Inbox/dedupe/DLQ design |
| THR-11 | Export/report/support tools reveal excess PII or secrets | Privacy harm and secondary compromise | Purpose limitation, field filtering, tenant authorization, masking, retention and export audit; role/data-class tests | DESIGN-READY | TST-022, TST-023 | Data classification and export design |
| THR-12 | Usage, logs or traces contain secrets/high-cardinality personal data | Secret leakage, privacy exposure, cost blowout | Structured redaction, allowlisted attributes, retention/access controls, sampling and cardinality budgets; seeded-secret scans | DESIGN-READY | TST-021 | Observability redaction design |
| THR-13 | Backup theft, corruption or inaccessible encryption key | Long outage or permanent data loss | Encryption, isolated/immutable copies where supported, key recovery and timed restore drills; evidence of restore and RPO/RTO | NEEDS VERIFICATION | TST-024, TST-035 | RPO/RTO and restore drill design (DEC-TECH-018) |
| THR-14 | Malicious package/build workflow or stolen CI identity changes release | Supply-chain compromise | Protected branches/reviews, least-privilege CI, pinned/verified dependencies as appropriate, artifact provenance and secret isolation; pipeline threat review | DESIGN-READY | TST-031 | CI branch protection and dependency pinning |
| THR-15 | Abuse of public API, signup, messaging or expensive resource provisioning | Availability/cost/fraud impact | Rate/quotas, spend caps, verification, abuse detection, approval gates, provider kill switches and operational response; load/abuse bounds | DESIGN-READY | TST-009 | Rate limit and spend cap design |
| THR-16 | AI/automation prompt injection or unauthorized tool action | Data disclosure or harmful change | Permission-filtered retrieval, untrusted-input isolation, allowlisted tools, human approval for consequential actions, budget and audit; adversarial evaluations | DESIGN-READY | — | AI assistant permission-scoping design (Phase 06+) |
| THR-17 | Provider outage/termination or credential revocation strands customer services | Service loss and data inaccessibility | Capability/health separation, portability/export, transition runbooks, customer disclosure and reconciliation; provider exit exercise | NEEDS VERIFICATION | TST-026 | Provider exit analysis (DEC-TECH-013/015) |
| THR-18 | Retention/deletion or cross-border handling violates privacy/contract obligations | Legal and customer harm | Data inventory, controller/processor analysis, approved retention and transfer review, legal holds and processor deletion evidence | NEEDS VERIFICATION | TST-022 | Data inventory and privacy review (Tanzania PDPC) |

## Minimum security design requirements

1. Deny-by-default access, least privilege and explicit tenant/workspace/project/environment/resource scoping.
2. Separate customer-facing TEKORA credentials from underlying provider credentials, with different owners, storage, permission paths and revocation evidence.
3. Keep secrets out of source, examples, logs, traces, analytics and support records. Redact authorization headers and provider payload fields.
4. Treat all user and provider content as untrusted data. Validate input, encode output and bound external response sizes/time.
5. Require idempotency, deduplication, replay controls and reconciliation for externally visible operations.
6. Preserve append-only evidence for privileged financial/security actions; corrections require reason, evidence, authorized approval and audit.
7. Establish secure build/release, dependency, backup, incident, key-rotation and vulnerability response procedures before production.
8. Define privacy purpose, lawful basis, data classification, recipients, region, retention, export/deletion, legal hold and breach response with qualified review.

## Open evidence and acceptance

**Open evidence:** finalized data-flow diagrams; identity/session recovery design; complete role/permission matrix; provider-specific webhook and idempotency contracts; secret manager and key custody; data residency and privacy obligations; CI/release controls; threat likelihood/impact owners; incident response and support coverage; and test authorization. Phase 05 must convert the accepted risks into traced security requirements and tests. Security testing requires written scope and stays within that scope. No attack simulation or external target testing is authorized here.

DESIGN-READY threats have a defined control and at least one mapped mandatory test scenario; NEEDS VERIFICATION threats require owner evidence before implementation: THR-13 (restore drill/RPO-RTO), THR-17 (provider-exit analysis), THR-18 (data inventory/Tanzania privacy review).

