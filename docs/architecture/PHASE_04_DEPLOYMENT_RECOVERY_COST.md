# Phase 04 — Deployment, Recovery & Cost Plan

**Date:** 2026-12-10  
**Status:** PROPOSED — topology and cost envelopes are not approved; no provider has been selected and no spend is authorized.

## 1. Environments and release boundaries

Candidate environments are local development, isolated test/CI, non-production integration/staging, and production. Sandbox/simulated customer/provider behavior must use separate identities, credentials, data stores and unmistakable labels from live behavior. No real payment, message, customer data or provider call belongs in local/CI fixtures. Production remains unavailable until legal/provider, privacy, support, security and owner release gates pass.

Proposed release path: reviewed source change → reproducible build → automated checks → immutable artifact → isolated staging verification → explicit release approval → progressive production rollout with health checks and rollback. Branch protection, signing/provenance, approval rules, artifact retention, environment credentials and runner isolation need owner/repository validation. No CI workflow is present in the audited baseline.

## 2. Candidate runtime topology

Start with a small number of components consistent with the modular monolith: web/API runtime; optional background worker; relational database; optional object storage; and external identity/provider services. Add cache or broker only when a measured requirement exists. Keep production hosting/provider undecided until legal entity, data-processing terms, region, service coverage, support, price, backup/restore, portability and exit are evidenced. No Kubernetes or multi-region active-active design is presumed.

Network zones should separate public ingress, application runtime, data services and management access. Outbound provider access should be controlled; inbound callbacks should be isolated, signature-verified and rate limited. Administrative access should require strong authentication, least privilege, audited elevation and recovery controls.

## 3. Backup, recovery and continuity

**Required design:** encrypted backups; documented scope and schedule; separate access from production runtime; retention/legal-hold policy; key recovery; integrity monitoring; point-in-time recovery where supported; and restore instructions. Backups must cover relational state, object assets, configuration and required audit evidence. Provider-owned resources may require separate export/backup behavior and contractual limits.

No numeric RPO/RTO is set: product criticality, support hours, architecture, region, provider contracts and cost evidence are not yet sufficient. Define service-specific objectives before production. Recovery exercises must measure actual restore time, data loss window, reconciliation backlog and customer impact. Include corrupted backup, unavailable key, regional outage, provider termination and accidental destructive change scenarios. Failover is not safe unless consistency and rollback have been proven.

## 4. Recovery workflows

- **Application/runtime failure:** health-based restart/rollback; preserve request/correlation IDs; report platform health separately from provider health.
- **Database failure:** stop unsafe writes; restore/point-in-time recovery per approved runbook; reconcile external outcomes before resuming payments/provisioning.
- **Provider timeout/outage:** bounded retry only for idempotent actions; mark uncertain outcome UNKNOWN; query provider/status/reconciliation source; pause consequential fulfilment while unresolved.
- **Webhook outage:** durable delivery identity, bounded retries, dedupe and controlled replay; reconcile provider state after recovery.
- **Queue/worker failure (if adopted):** backpressure, bounded retry, dead-letter and authorized replay; do not claim exactly-once execution.
- **Credential compromise:** revoke/rotate through provider-supported process, verify disabled access, assess audit evidence and downstream impact; provider-level and TEKORA-token revocation remain distinct.
- **Provider termination:** stop new orders for affected capability, notify stakeholders, preserve customer export/transition path, reconcile open financial/resource states, and honor contract/retention duties.

## 5. Observability and operational readiness

Define service ownership, support hours, escalation and runbooks before selecting alert thresholds. Required signals include platform vs provider health, request latency/error rates, authentication denial anomalies, rate-limit exhaustion, UNKNOWN age, reconciliation backlog, stuck provisioning, webhook failure/replay, settlement mismatch, backup age and restore status. Logs/traces must be redacted and tenant-safe. Alerts need an accountable responder and tested action; dashboards must not expose cross-tenant details to customers or unrestricted staff.

## 6. Cost model — data required before estimates

No vendor prices are stated here. Build an auditable monthly model for at least low/base/high demand after workload assumptions exist. Include:

- Runtime compute, managed database/storage, backup/restore, network/egress, DNS/CDN/security and observability ingestion/retention.
- Messaging/worker capacity and dead-letter/replay operations if adopted.
- Identity/MFA/email verification; support/incident tooling; CI runners/artifact retention; secrets/key management.
- Per-provider wholesale charges, minimum commitments, FX, tax, transaction/settlement fees, refunds/reversals, fraud/abuse allowance, partner share, support burden and regional premiums.
- Usage drivers by SKU: active tenants/projects/resources, API calls, storage/egress, messages, compute hours, support hours, backups, seats and retention.
- Non-recurring migration, security/legal review, provider onboarding and operational staffing costs.

Separate verified vendor price, provider wholesale cost, proposed TEKORA price and approved public price. Price from dated official/contract evidence and local tax/legal review. Every estimate records date, region, currency, assumptions, usage bands, tax, support tier, confidence and owner. Set hard spend ceilings, alerts and kill switches before experiments; any paid resources require separate explicit authorization.

## 7. Required decisions and evidence

| Area | Status | Evidence/owner action |
|---|---|---|
| Hosting provider/region | PENDING | Provider due diligence, legal/privacy review, measured latency, price, support and exit |
| Environment isolation | PROPOSED | Approve sandbox/live credential, network and data boundaries |
| Availability objectives | NEEDS VERIFICATION | Select critical workflows and support hours, then measurable SLOs |
| RPO/RTO per domain | NEEDS VERIFICATION | Business impact, data loss tolerance, provider dependencies and restore evidence |
| Backup technology/retention | PROPOSED | Validate encryption, deletion/legal hold, cost and restore drill |
| CI and release controls | PROPOSED | Confirm GitHub permissions, branch protections, runner trust and artifact provenance |
| Cost ceiling | BLOCKED | Owner/commercial approval after workload and provider evidence |
| Production topology | PENDING | Depends on approved stack, provider/legal review, security model and capacity |

