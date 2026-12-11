# TEKORA Phase 02 — Requirements Baseline

**Phase:** 02 — Requirements Engineering  
**Status:** ACCEPTED — Phase 02 baseline approved by the project owner on 2026-12-10. Individual requirements remain PROPOSED where external evidence or separate product decisions are required.  
**Provenance:** additive decomposition of user-originated scope and approved project rules in the Master Platform Blueprint, Sections 1–27 and 33; Comprehensive Discovery Addendum; Category Deep Dive; Developer Free Domain Program; provider, pricing, design and architecture companions.  
**Scope:** requirements documentation only. No application implementation, provider activation, live payment, price publication, external testing or production change is authorized.

## 1. Baseline rules

1. Preserve all 22 categories and every candidate workstream. Candidate SKUs remain proposals until demand, technical, provider, legal, commercial and operational evidence is approved.
2. This baseline distinguishes USER-ORIGINATED scope, ASSISTANT PROPOSAL, EXTERNAL OBLIGATION and NEEDS VALIDATION. Requirements are PROPOSED pending owner acceptance unless an explicit approval is recorded.
3. Existing identifiers are append-only. The free developer hostname specification reserves `CAT-01-FN-001`, `CAT-01-SEC-001`, `CAT-02-FN-001`, `CAT-11-FN-001`, `CAT-12-FN-001`, `CAT-13-SEC-001`, `CAT-14-OPS-001`, and `CAT-18-COM-001`; this baseline preserves those IDs and uses subsequent IDs for broader category requirements.
4. Provider/country facts in source documents are evidence leads. E1 public documents do not establish eligibility, contract, authorization, legal compliance or operational readiness. No requirement here approves a provider.
5. Candidate personas in Blueprint §24.4 remain unvalidated. Use them to discover actors; do not treat them as approved customer segmentation.
6. The 18-field contract in Blueprint §26.0 applies to each concrete SKU. This Phase 02 baseline defines category workstream requirements and acceptance; SKU-specific configuration schemas, state transition tables, data/API contracts, prices, runbooks and measurable NFR thresholds remain unresolved where stated below.

## 2. Requirement record contract

Each ID in §5 inherits the following record, with its category-specific actor, trigger, flow, failure cases, data and acceptance criteria defined in the category row. A requirement cannot become APPROVED until the owner accepts its source, priority and measurable acceptance.

| Field | Baseline rule |
|---|---|
| ID / parent / provenance | Stable child ID under CAT-01–CAT-22; cite the category sections and source documents listed in §5. Preserve earlier user wording. |
| Actor / segment | Use the actor stated in the category row. Candidate segment remains NEEDS VERIFICATION until customer evidence exists. |
| Preconditions / trigger | Apply authentication, tenant/resource authorization, eligibility, required approvals, provider capability and verified commercial terms before the stated action. Exact product prerequisites remain TBD per SKU. |
| Main flow | Discover → compare → configure → quote/order → verified payment or approved credit/manual invoice path → fulfil/provision → verify → operate/use/support → renew/change/cancel/export/recover, as applicable to that product. |
| Alternate/error/recovery | Preserve provider-specific pending, rejected, partial, degraded, timeout and UNKNOWN outcomes. Reconcile ambiguous upstream results before retry; support controlled manual review and compensation. |
| Business rules / invariants | Separate category/product/SKU/provider offer/price version; separate order, payment, control number, invoice, subscription, entitlement, usage and settlement states; no public claim beyond evidence. |
| Data / tenant scope | Scope all customer data to the explicit person/org/project/environment/resource owner. Minimize collection; identify purpose, classification, source, region, retention, export, deletion and legal hold before implementation. |
| API / event / UI | Candidate paths and flows in source docs are not approved contracts. Define endpoint/schema/event, roles/scopes, idempotency, error, limits, retry/replay and screen states in Phase 04/design work. |
| Security / operations | Least privilege, audit, secret references, abuse controls, health separation, runbooks and recovery are required. No live provider or security testing without separate approval. |
| Priority / release | No MVP classification is approved. Candidate release class remains PROPOSED; deferment never removes long-term scope. |
| Owner / status | Accountable role is named below; individual owner is TBD. IDs are PROPOSED until owner review. |
| Acceptance / evidence | Use the category acceptance statement below plus TST IDs in Addendum §9. Acceptance is not DONE until a test method, result and inspectable evidence exist. |

## 3. Shared requirements and workflow baseline

`PLT-001`–`PLT-024` remain the canonical shared parent requirements and `PLT-025` remains the proposed free-developer-hostname parent. They are not duplicated or renumbered here. The child requirements in §5 inherit the relevant parents below.

| Shared concern | Parent IDs | Required rule for category requirements |
|---|---|---|
| Four surfaces, catalog and honest delivery model | PLT-001, PLT-002, PLT-004, PLT-019 | Publish a capability only with status, actual operator, limitations, responsibility, supported regions and evidence. |
| Tenant, provider and resource boundary | PLT-003, PLT-005, PLT-012, PLT-013, PLT-014 | Enforce resource ownership; preserve provider-specific behavior; govern data and secrets; staff access is least-privilege and audited. |
| Financial and fulfilment lifecycle | PLT-006, PLT-007, PLT-008, PLT-009, PLT-010 | Use independent state machines, idempotency, UNKNOWN/reconciliation, immutable quote/price snapshots and usage provenance. |
| Localization, UX, support and recovery | PLT-011, PLT-015, PLT-016, PLT-017, PLT-018, PLT-020, PLT-022 | Design accessible Swahili/English states; notify with consent; link incidents; disclose TEKORA vs provider health; expose pending/error/recovery. |
| Data lifecycle, audit and release safety | PLT-021, PLT-023, PLT-024 | Define retention/export/deletion/backup expiry; secret-free audit; migration compatibility and rollback evidence. |

### Shared workflow IDs

The canonical `WF-01`–`WF-18` definitions in the Addendum apply as follows: discover/compare (WF-01), org/workspace onboarding (WF-02), quote/order (WF-03), provisioning (WF-04), configure (WF-05), renewal/cancel/downgrade (WF-06), usage/billing (WF-07), refunds/reversals (WF-08), support/incident (WF-09), export/deletion (WF-10), provider onboarding/change (WF-11), API credentials (WF-12), deployment (WF-13), backup/restore (WF-14), domain lifecycle (WF-15), communications send (WF-16), device lifecycle (WF-17), professional-services engagement (WF-18). Each category row names the applicable subset and category-specific failure paths.

## 4. Cross-cutting acceptance and state rules

- Authentication is not authorization. Every read/write checks principal, tenant, project, environment and resource ownership server-side.
- External commands carry idempotency/correlation identifiers. Same key with different payload is rejected. Duplicate/out-of-order events do not repeat side effects.
- Timeout after a provider request is UNKNOWN until a provider query, callback or reconciliation establishes the result. Never tell a customer that an unknown action failed or succeeded.
- Order, fulfilment/provisioning, payment attempt, control number, invoice, subscription, entitlement, usage and settlement have separate states and linked histories.
- Payment is confirmed only from authenticated provider evidence or a verified provider-side query. A control number, screenshot or customer assertion is not proof of settlement.
- No free trial silently converts to paid; no surprise overage. Free/sandbox offers require a versioned entitlement, hard limits and explicit end-of-limit behavior.
- Public pages distinguish available, preview, sandbox-only, partner-dependent, waitlist and unavailable. Provider, region, pricing, SLA, certification and legal claims require current evidence and approval.
- Every mutation has pending, success, partial, unknown, error and recovery behavior where applicable; consequential/destructive actions require impact disclosure, authorization, audit and recovery/compensation plan.
- Data/API models, performance targets and availability objectives remain TBD until Phase 04 has evidence; no arbitrary latency/SLA/RPO/RTO values are invented here.

## 5. Category requirement register

All IDs below are PROPOSED; actor, owner, release class and provider evidence require owner/domain validation. Candidate families are from `MASTER_SKU_PRICING_CATALOGUE.md`, Blueprint §§26–27 and the Category Deep Dive. `FN` defines category capability; `SEC` defines category control; `OPS` covers failures and operator lifecycle; `COM` preserves commercial/rights constraints; `ACC` defines evidence needed for acceptance. Each ID inherits §2 and the applicable PLT/WF parents.

### CAT-01 — Domains, DNS & Internet Services

**Candidate families:** domain search/registration/transfer/renewal; DNS zones/records; advanced DNS and DNSSEC; certificates; domain/IP/network intelligence; CDN/edge; migration/recovery; SPF/DKIM/DMARC diagnostics; `DEVELOPER-SUBDOMAIN`. **Candidate actors:** account/org administrator, developer, domain owner, operator. **Source:** Blueprint §§26.1, 27.3; Deep Dive §01; Free Domain Program; SKU Wave 01.

- `CAT-01-FN-001` (existing proposed ID): reserve and manage a TEKORA-controlled developer hostname with verified ownership and lifecycle. Preconditions: suffix control/terms approved; account/project eligible. Flow: validate label and policy → reserve atomically → provision DNS → verify TLS → activate → renew, suspend, delete and quarantine. Failures: collision/race, DNS/TLS UNKNOWN, stale target, expiry, abuse appeal. Acceptance: no duplicate reservation; not READY until DNS and HTTPS verified; unallocated hosts never route.
- `CAT-01-FN-002`: allow an authorized domain owner to discover, manage or transfer supported domain/DNS products only for an evidenced TLD/provider capability. Acceptance: ownership check precedes sensitive change; preview/diff and rollback evidence exists; TLD-specific lifecycle and renewal terms are visible.
- `CAT-01-SEC-001` (existing proposed ID) and `CAT-01-SEC-002`: prevent cross-tenant DNS/domain changes, takeover, unsafe records, secret leakage and shared-origin trust. Reject unsupported TLD/record/action; require step-up approval for transfer, registrant, nameserver and DNSSEC changes.
- `CAT-01-OPS-001`: map provider statuses and timeouts to pending/UNKNOWN/reconciliation; alert on expiry, drift, certificate and provider outages; retain audit and a safe decommission/quarantine runbook.
- `CAT-01-COM-001`: keep registration, renewal, transfer, DNS, query, premium routing and free subdomain offers separate by unit, eligibility, provider cost, taxes and renewal snapshot. No `.tz` sale until an authorized route is verified.
- `CAT-01-ACC-001`: prove TLD eligibility, ownership authorization, DNS import/export, rollback, expiry alert, DNSSEC/certificate lifecycle, unknown-host rejection, takeover prevention and provider outage handling with authorized tests and evidence.

### CAT-02 — Web Hosting, Application Hosting & Compute

**Families:** shared/reseller; managed CMS; static; app runtime; VPS/dedicated; build/deploy; staging; website care; migration; backup/restore. **Actors:** customer/org admin, developer, service operator. **Source:** Blueprint §§26.2, 27.3; Deep Dive §02; Wave 01.

- `CAT-02-FN-001` (existing proposed ID): optionally connect eligible developer hostnames to supported preview/hosting targets without conflating hostname allocation and hosting.
- `CAT-02-FN-002`: let an authorized customer select a supported runtime/plan, configure project, deploy, observe health/usage, scale, restore, migrate or cancel. Acceptance: order eligibility and capacity precede provisioning; deploy history, health verification and rollback are visible.
- `CAT-02-SEC-001`: isolate customers and runtimes; scope SSH/repository credentials; protect secrets; deny untrusted build access to protected environments; enforce quotas and safe suspension.
- `CAT-02-OPS-001`: represent partial provisioning, build/deploy failure, DNS/TLS delay, quota exhaustion, node outage, corrupt backup and restore mismatch; reconcile provider resources and support idempotent suspend/resume/cancel.
- `CAT-02-COM-001`: separate hosting account/site/instance, build-minute, compute, storage and egress units; define hard quotas, renewal, backup, support and explicit opt-in for paid usage.
- `CAT-02-ACC-001`: verify plan limits, isolation, scoped credentials, deploy/rollback, capacity-aware resize, backup restore, metering reconciliation and teardown in an isolated environment.

### CAT-03 — Cloud Infrastructure & Virtualization

**Families:** VM, bare metal/GPU candidates, network, IP, volume, image, snapshots, load balancer, autoscaling, governance/migration. **Actors:** org/project admin, infrastructure operator. **Source:** Blueprint §§26.3, 27.3; Deep Dive §03; consolidated pricing Waves 02–04.

- `CAT-03-FN-001`: enable an authorized project owner to request, inspect, resize, snapshot, restore, stop/start and delete only a listed provider/region resource type after capability and quota checks.
- `CAT-03-SEC-001`: prevent cross-project control; deny unsafe public exposure and unencrypted options unless explicitly permitted; require approval for destructive actions; protect SSH keys and provider credentials.
- `CAT-03-OPS-001`: reconcile desired/observed state, duplicates, orphan resources, timeout-after-create, capacity and region outages; never retry an ambiguous non-idempotent request blindly.
- `CAT-03-COM-001`: identify instance dimensions, region, IP, egress, snapshot, storage and management as distinct cost units; show estimates and hard spend limits without representing estimates as provider quotes.
- `CAT-03-ACC-001`: demonstrate authorization, provider-state reconciliation, duplicate prevention, quota reservation, estimate assumptions, restore and deletion safeguards in a validated sandbox.

### CAT-04 — Containers, Kubernetes & Runtime

**Families:** registry, container runtime, Kubernetes clusters/node pools, Helm, ingress, GitOps, policy, build runners and observability. **Actors:** project admin, developer, platform operator. **Source:** Blueprint §§26.4, 27.3; Deep Dive §04; Waves 02–04.

- `CAT-04-FN-001`: let an authorized project deploy a supported image/workload to an explicitly offered runtime, inspect rollout/health, scale, upgrade and roll back.
- `CAT-04-SEC-001`: enforce namespace/workload isolation, RBAC, image provenance, secret references, admission policy, network policy and least-privilege runner access.
- `CAT-04-OPS-001`: cover failed rollout, image pull, node pressure, CNI/CSI fault, certificate expiry, upgrade failure, backup/restore and control-plane outage; keep Kubernetes optional where simpler runtimes suffice.
- `CAT-04-COM-001`: separate control plane, worker/node, CPU/memory, storage, registry, build and egress units; disclose managed responsibility and support.
- `CAT-04-ACC-001`: verify quota enforcement, tenant isolation, image traceability, upgrade preflight, rollback, restore and health based on observed workload state.

### CAT-05 — Networking & Connectivity

**Families:** internet/dedicated links, VPC/VNet, subnet/IPAM, VPN, SD-WAN, firewall, load balancing, monitoring, onsite. Wi-Fi remains excluded absent separate approval. **Actors:** org/network admin, authorized network operator. **Source:** Blueprint §§26.5, 27.3; Deep Dive §05; Waves 02–04.

- `CAT-05-FN-001`: let an authorized operator propose, validate, approve, apply and observe an IP/routing/firewall/VPN/connectivity change, with customer-visible topology and test evidence.
- `CAT-05-SEC-001`: default deny; constrain public exposure and broad routes; protect VPN keys; enforce scoped network roles and approved change windows.
- `CAT-05-OPS-001`: handle overlapping CIDR, route leak, key expiry, provider/carrier outage, partial push, propagation, rollback and onsite escalation.
- `CAT-05-COM-001`: preserve site, committed Mbps, tunnel, device/license, installation, travel and service terms as distinct quote/provider cost components.
- `CAT-05-ACC-001`: verify ownership/topology source, config diff approval, reachability, rollback and failure detection in authorized lab/provider scope; no live network change without separate approval.

### CAT-06 — Database Services

**Families:** managed SQL/NoSQL engines, Redis/cache, storage, backups/PITR, replicas/HA, migration and DBA. **Actors:** project admin, developer/DBA, database operator. **Source:** Blueprint §§26.6, 27.3; Deep Dive §06; Waves 02–04.

- `CAT-06-FN-001`: let an authorized project request a supported engine/version/topology, configure private access and roles, observe health, upgrade, migrate, restore or retire it.
- `CAT-06-SEC-001`: require private-by-default networking, TLS, scoped identities, secret rotation, tenant isolation and audit; Redis is not silently used as durable source of record.
- `CAT-06-OPS-001`: address capacity/connection exhaustion, replica lag, migration drift, accidental deletion, failed upgrade/failover and corrupt restore; expose backup age and recovery evidence.
- `CAT-06-COM-001`: distinguish compute, storage, backup/PITR, replica, IOPS/query and DBA units; no production SLA or restore claim without evidence.
- `CAT-06-ACC-001`: verify role boundaries, backup/PITR restoration, failover/RPO evidence, migration recovery and telemetry redaction against the selected engine/provider.

### CAT-07 — Storage, Backup & Disaster Recovery

**Families:** object/block/file/archive, operations, egress, snapshots, protected backup, restore, replication and DR planning/testing. **Actors:** org/project admin, recovery operator. **Source:** Blueprint §§26.7, 27.3; Deep Dive §07; Waves 02–04.

- `CAT-07-FN-001`: let an authorized owner configure storage/access/lifecycle/backup policies and request restore/export/deletion with retention, region and recovery objectives disclosed.
- `CAT-07-SEC-001`: private-by-default access, least privilege, separate backup administration, protected keys, immutable copies where available and audited retention changes.
- `CAT-07-OPS-001`: detect backup failure, corruption, key loss, replication lag, ransomware, unavailable dependency and egress shock; maintain restore sequencing and failback evidence.
- `CAT-07-COM-001`: separate capacity, operation, retrieval, egress, retention and restore labor; do not imply durability or RPO/RTO without provider evidence and a tested plan.
- `CAT-07-ACC-001`: complete integrity-checked restore drills, retention/deletion checks and measured recovery evidence for the selected workload/provider.

### CAT-08 — Email Infrastructure

**Families:** mailbox, archive, transactional, marketing, dedicated IP, migration, DNS/email security and deliverability. **Actors:** domain/org admin, sender, mail operator. **Source:** Blueprint §§26.8, 27.3; Deep Dive §08; Waves 02–04.

- `CAT-08-FN-001`: let an authorized admin onboard a domain/mailbox or sending API, configure authentication, manage consent-based sends, inspect delivery events, migrate/export and close service.
- `CAT-08-SEC-001`: prevent open relay and unauthorized sender use; enforce suppression/unsubscribe, consent, credential scopes, rate/abuse limits and PII-minimal logs.
- `CAT-08-OPS-001`: handle DNS-auth failure, throttling, reputation block, queue backlog, duplicate send, delayed webhook, compromise and migration loss.
- `CAT-08-COM-001`: separate mailbox seat/storage, accepted send, campaign, dedicated IP, migration and security services; disclose quota, term and support; promise no inbox placement.
- `CAT-08-ACC-001`: verify sender authentication, suppression/opt-out, duplicate behavior, event mapping, credential revocation and export/migration reconciliation.

### CAT-09 — SMS, Voice & Omnichannel Communication

**Families:** SMS/OTP, WhatsApp, voice/number/IVR, push, unified events and authorized sender registration. **Actors:** org developer/admin, communications operator, recipient. **Source:** Blueprint §§26.9, 27.3; Deep Dive §09; Wave 01; provider due diligence.

- `CAT-09-FN-001`: let an authorized project send an eligible channel/template to a permitted destination, observe accepted/sent/delivered/failed states, receive callbacks and manage opt-outs.
- `CAT-09-SEC-001`: protect OTP/recipient data; mitigate pumping, enumeration and toll fraud; enforce consent, destination/rate caps and signed replay-resistant callbacks.
- `CAT-09-OPS-001`: distinguish accepted from delivered; handle sender rejection, delayed/out-of-order receipt, duplicate retry, unsupported destination and outage; fallback only when contracts and semantics permit.
- `CAT-09-COM-001`: meter provider-defined SMS segments, voice minutes, number rental and channel/template fees independently; require explicit budgets and verify Tanzania sender/network eligibility.
- `CAT-09-ACC-001`: verify consent/opt-out, OTP expiry/replay, idempotent messages, callback authenticity, segment billing and provider outage behavior in sandbox.

### CAT-10 — Payment Infrastructure, Billing & Fintech Integrations

**Families:** payment API/channel, invoice/receipt, subscription/usage billing, control numbers, refund/reversal, payout/settlement and reconciliation. **Actors:** payer/customer, finance operator, authorized provider. **Source:** Blueprint §§26.10, 27.3; Deep Dive §10; architecture contracts; Tanzania due diligence.

- `CAT-10-FN-001`: support an authorized payment/billing workflow with unique mapping to customer/org/order/invoice/subscription, provider status verification, payment receipt, refund/reversal and settlement reconciliation only for evidenced capabilities.
- `CAT-10-SEC-001`: enforce signature/raw-body/replay/idempotency, protected secrets, least privilege and dual approval for manual finance adjustments/refunds; never treat screenshot or issued control number as payment proof.
- `CAT-10-OPS-001`: keep order, payment attempt, control number, invoice, subscription, entitlement and settlement states independent; manage duplicate/delayed callback, UNKNOWN, partial/under/overpayment, unmatched settlement, reversal and outage.
- `CAT-10-COM-001`: separate provider pass-through, TEKORA fee, tax, payout/collection fee, credit, refund and subscription; live collection/control-number activity BLOCKED until qualified legal classification, provider contract and explicit authorization.
- `CAT-10-ACC-001`: sandbox tests cover duplicate/forged/replayed/delayed events, trusted status query, amount mapping, expiry, reconciliation, refund/reversal and strict sandbox/live isolation.

### CAT-11 — Developer Tools & API Infrastructure

**Families:** API catalog/gateway, requests, keys/OAuth, webhook, logs, edge, teams, support, sandbox, SDK/docs/schema registry. **Actors:** developer, org admin, API operator. **Source:** Blueprint §§26.11, 27.3; Deep Dive §11; Waves 02–04.

- `CAT-11-FN-001` (existing proposed ID): expose developer hostname allocation, DNS verification, TLS status, target configuration and lifecycle in Developer Hub, with no implication of free hosting.
- `CAT-11-FN-002`: let a developer discover an API/version, create a scoped sandbox app/credential, make a documented request, configure a webhook and inspect usage/errors before a separately approved live-access path.
- `CAT-11-SEC-001`: reveal secrets once, scope/rotate/revoke credentials, enforce quotas and tenant boundaries, verify webhook destination/signature/replay, redact sensitive logs.
- `CAT-11-OPS-001`: represent delivery attempts, retry/dead-letter/replay controls, API retirement, rate limits and provider outage; sandbox reset and test data remain deterministic and isolated.
- `CAT-11-COM-001`: distinguish request, compute, egress, webhook, log retention, team seat and support-tier meters; enforce hard quotas and explicit opt-in for paid use.
- `CAT-11-ACC-001`: revoked keys fail; cross-tenant app access is denied; documented sandbox call and SDK example work against approved contracts; webhook replay and rate limits are controlled.

### CAT-12 — Software Development, DevOps & Deployment

**Families:** repo integration, CI/build runner, preview deployment, environment, artifact, IaC, release/rollback, managed DevOps. **Actors:** developer, repo/org admin, release operator. **Source:** Blueprint §§26.12, 27.3; Deep Dive §12; Waves 02–04.

- `CAT-12-FN-001` (existing proposed ID): support a safe preview/deployment integration only after provider capabilities and terms are verified.
- `CAT-12-FN-002`: let an authorized repository/project configure a pipeline, build/test/scan, promote an artifact through approved environments and inspect health/release/rollback history.
- `CAT-12-SEC-001`: use minimal repo scopes and isolated ephemeral runners; untrusted PRs cannot access protected secrets; require protected approvals for production/destructive IaC.
- `CAT-12-OPS-001`: handle malicious dependencies, runner failure/escape, secret leakage, partial deploy, migration incompatibility, rollback failure and provider termination; preserve build/release provenance.
- `CAT-12-COM-001`: separate engineering/milestone quote, runner minutes, artifact storage, deployment environment and managed-operations retainer; never promise capacity/support without evidence.
- `CAT-12-ACC-001`: verify least repository scope, secret isolation, artifact provenance, approval, runner cleanup, health gate, rollback and target-state reconciliation in a test repository.

### CAT-13 — Cybersecurity & Information Security

**Families:** posture/assessment, authorized scan/penetration test, WAF/endpoint/SIEM integration, incident response, governance/advisory. **Actors:** asset owner, security professional, approver, incident lead. **Source:** Blueprint §§26.13, 27.3; Deep Dive §13; due diligence.

- `CAT-13-FN-001`: manage a security engagement from asset ownership/scope/Rules of Engagement through assessment, finding evidence, remediation, retest and closure.
- `CAT-13-SEC-001` (existing proposed ID): detect/report/investigate/suspend/appeal abuse impacting shared developer hostnames; preserve minimal evidence and audit.
- `CAT-13-SEC-002`: enforce written authorization, exact targets/exclusions, safe limits, test window, emergency stop, evidence access/retention and tester/approver separation before any external test.
- `CAT-13-OPS-001`: handle out-of-scope impact, instability, sensitive evidence, scanner overload, false positives, incident containment approval and retest.
- `CAT-13-COM-001`: quote by scope/assets/time/tooling/staffing and liability; no certification or 24/7 incident-response promise without legal authority and operational capacity.
- `CAT-13-ACC-001`: prove scope is enforced, authorization audited, findings reproducible, evidence access controlled, remediation retested and no out-of-scope target contacted.

### CAT-14 — Monitoring, Observability & SRE

**Families:** host/metric/log/trace/synthetic/alert/incident/status/on-call/SRE. **Actors:** service owner, operator, incident commander, customer viewer. **Source:** Blueprint §§26.14, 27.3; Deep Dive §14; Waves 02–04.

- `CAT-14-FN-001`: collect and expose tenant-scoped telemetry, health, alert and incident history with source/time and provider-vs-platform status distinctions.
- `CAT-14-OPS-001` (existing proposed ID): monitor developer hostname DNS/TLS/target health, quotas/cost, abuse and orphaned targets with actionable alerts/runbooks.
- `CAT-14-SEC-001`: minimize and scrub PII/secrets; scope telemetry access; audit exports; protect alert credentials and prevent cross-tenant queries.
- `CAT-14-OPS-002`: handle telemetry gaps, alert noise, cardinality/retention exhaustion, ingestion lag, clock skew and false-green states; link incident ownership and recovery.
- `CAT-14-COM-001`: meter host, series/sample, ingest/retention, synthetic check and support coverage separately; SLO/SLA only after measured/contract evidence.
- `CAT-14-ACC-001`: authorized synthetic fault produces correctly scoped evidence/alert; PII redaction, tenant isolation and provider/platform health separation are verified.

### CAT-15 — AI, ML & Automation Infrastructure

**Families:** model gateway/inference, embedding/RAG/vector, training/fine-tuning/evaluation, GPU, agent/workflow/automation. **Actors:** developer, data owner, model operator, approver. **Source:** Blueprint §§26.15, 27.3; Deep Dive §15; Waves 02–04.

- `CAT-15-FN-001`: let an authorized project select an evidenced model/version/capability, configure a sandbox request or evaluation, inspect cost/quality/provenance and deploy only after review.
- `CAT-15-SEC-001`: preserve tenant ACLs in retrieval; isolate secrets/data; constrain tools; defend against prompt injection/data leakage; require human approval for consequential actions.
- `CAT-15-OPS-001`: handle provider/model retirement, incompatible fallback, quota/cost runaway, stale index, evaluation failure and unknown tool outcome; preserve model/prompt/data lineage.
- `CAT-15-COM-001`: meter model/version-specific tokens, media, GPU, vector storage/ops and workflow tools; disclose provider retention and budget caps; no generic price assumption.
- `CAT-15-ACC-001`: prove version traceability, permissions-aware retrieval, tool allowlists, approval, budget limit, fallback disclosure and evaluation evidence before release.

### CAT-16 — Media, Video & Realtime Infrastructure

**Families:** media upload/transformation, storage, VOD/live, CDN, WebRTC/TURN/SFU, recording, transcription/subtitles. **Actors:** content owner, organizer, participant, operator. **Source:** Blueprint §§26.16, 27.3; Deep Dive §16; Waves 02–04.

- `CAT-16-FN-001`: let an authorized owner upload/process/store/deliver media or create a realtime room with scoped participants, access, recording and retention choices.
- `CAT-16-SEC-001`: protect private media with signed expiring access; enforce participant roles, content ownership, recording consent and private storage.
- `CAT-16-OPS-001`: handle interrupted upload, transcode failure, playback stall, TURN capacity, network degradation, recording corruption, token leak and egress spike.
- `CAT-16-COM-001`: separate participant/viewer minutes, recording, transcoding profile, storage, delivery/TURN egress and moderation; cost estimate before activation; no unverified regional QoE claim.
- `CAT-16-ACC-001`: validate resume/playback matrix, room authorization, recording integrity/consent, retention, network impairment and recovery in an authorized test workload.

### CAT-17 — Data Engineering & Analytics

**Families:** connectors, ingestion/batch/stream/CDC, transforms, orchestration, warehouse/lake, quality/lineage, dashboards/reporting. **Actors:** data owner, engineer, analyst, operator. **Source:** Blueprint §§26.17, 27.3; Deep Dive §17; Waves 02–04.

- `CAT-17-FN-001`: let an authorized data owner connect a source, declare purpose/classification, map schema, ingest/transform/validate/publish, monitor freshness and perform controlled replay/export/deletion.
- `CAT-17-SEC-001`: least-privilege source credentials, tenant/row/column controls, masking, purpose limitation, retention and deletion propagation.
- `CAT-17-OPS-001`: handle schema drift, duplicate/late CDC, checkpoint loss, backfill, stale dashboard, failed deletion and source outage with lineage/provenance preserved.
- `CAT-17-COM-001`: distinguish ingest volume/events, compute/run, warehouse time, scan, storage, dashboard seats and managed pipeline work; state quotas and cost caps.
- `CAT-17-ACC-001`: verify replay/idempotency or reconciliation, breaking-schema detection, lineage, freshness/quality alert, access control and deletion evidence.

### CAT-18 — Business Applications & Digital Productivity

**Families:** APP/module seat, workflow, storage, integration, implementation; CRM/ERP/HRM/collaboration/documents/third-party and managed open source. **Actors:** org admin, app user, publisher/operator. **Source:** Blueprint §§26.18, 27.3; Deep Dive §18; Waves 02–04.

- `CAT-18-FN-001`: let an authorized organization discover a clearly identified TEKORA-built, managed, integrated or partner app; review permissions/terms; provision, assign seats, integrate, update, export and offboard.
- `CAT-18-SEC-001`: enforce tenant isolation, least-privilege OAuth scopes, SSO/access lifecycle, token rotation and safe publisher access.
- `CAT-18-OPS-001`: handle publisher/API retirement, terms/price change, sync failure, incomplete export, seat overage, update rollback and offboarding.
- `CAT-18-COM-001` (existing proposed ID) and `CAT-18-COM-002`: record free-tier eligibility, quota, renewal/expiry/cost allocation separately from vendor license, seat/module, integration and support charges; never imply resale rights.
- `CAT-18-ACC-001`: permission/cost disclosure precedes order; access is revoked on offboarding; sync errors recover; export and publisher rights/support evidence are recorded.

### CAT-19 — IT Consulting, Managed IT & Professional Services

**Families:** assessment/discovery, software engineering, managed service desk/site, onsite, project/milestone, retainer, training/migration. **Actors:** customer sponsor, service manager, engineer, finance approver. **Source:** Blueprint §§26.19, 27.3; Deep Dive §19; Waves 02–04.

- `CAT-19-FN-001`: manage lead/discovery/scope/quote/contract/kickoff, staffing/milestones/change requests/deliverables/customer acceptance/handover and closure.
- `CAT-19-SEC-001`: require written authorization, time-bound access, least privilege, confidentiality/data terms, approved change window, evidence handling and access revocation.
- `CAT-19-OPS-001`: track dependencies/customer delay, scope change, access block, failed migration/change rollback, acceptance dispute and support escalation.
- `CAT-19-COM-001`: preserve scope, deliverable, milestone, engineer time, approved expense, retainer, travel and coverage as versioned quote/contract terms; do not promise unstaffed hours/SLA.
- `CAT-19-ACC-001`: no work begins before approved scope; change approvals, milestone evidence, time/billing reconciliation, customer acceptance and closure/access revocation are traceable.

### CAT-20 — IoT, Smart Systems & Connected Infrastructure

**Families:** device registry/onboarding, connectivity, telemetry, gateway, fleet, install, twin/rules, firmware/OTA. **Actors:** device owner, fleet operator, field engineer, safety approver. **Source:** Blueprint §§26.20, 27.3; Deep Dive §20; Waves 02–04.

- `CAT-20-FN-001`: let an authorized owner claim/onboard a device, assign identity, configure connectivity/telemetry, issue an authorized command, stage firmware and transfer/decommission ownership.
- `CAT-20-SEC-001`: unique device identity, topic/resource ACL, command authorization, replay protection, signed firmware, credential revocation and human override for consequential actions.
- `CAT-20-OPS-001`: handle cloned identity, offline device, duplicate telemetry, unsafe command, bricked OTA, broker outage, rollout rollback and field recovery.
- `CAT-20-COM-001`: separate device, SIM/connectivity/data, event, gateway, storage, install/hardware and managed fleet units; identify provider/coverage/warranty limitations.
- `CAT-20-ACC-001`: verify unauthorized device actions fail, OTA signature/rollback, stale telemetry visibility, decommission credential revocation and safe simulator labeling.

### CAT-21 — Digital Trust, Compliance & Identity

**Families:** IAM/SSO/MFA, verification integration, PKI/certificates, signatures, consent/privacy, audit/compliance evidence. **Actors:** person/admin, relying organization, identity/security operator. **Source:** Blueprint §§26.21, 27.3; Deep Dive §21; Waves 02–04.

- `CAT-21-FN-001`: distinguish proofing, authentication, authorization, signature and evidence workflows; disclose assurance/source/jurisdiction; support consent, access lifecycle, recovery and data-subject requests.
- `CAT-21-SEC-001`: protect MFA/recovery, keys/certificates, consent and identity data; least privilege, audit, revocation and privacy minimization.
- `CAT-21-OPS-001`: handle false match, provider outage, recovery takeover, expired/compromised certificate, identity lifecycle drift and retention/legal-hold conflict.
- `CAT-21-COM-001`: distinguish verification event, authentication/OTP channel, signature, certificate and advisory/evidence service; no formal certification or legal-trust claim without authorization.
- `CAT-21-ACC-001`: verify assurance disclosure, access/recovery controls, certificate lifecycle, consent, privacy/export/retention and audit; regulatory/legal approval remains prerequisite where applicable.

### CAT-22 — Licensing, Software Distribution & Digital Products

**Families:** publisher onboarding, package/download registry, license/subscription/activation/add-on/support/migration, updates and digital products. **Actors:** publisher, customer/org license admin, developer, operator. **Source:** Blueprint §§26.22, 27.3; Deep Dive §22; Waves 02–04.

- `CAT-22-FN-001`: verify publisher rights and artifact evidence before listing/distribution; manage version channels, license issuance/activation/seat transfer/renewal/revocation/offline grace and retirement.
- `CAT-22-SEC-001`: signed artifacts, SBOM/malware/vulnerability controls, protected activation tokens, abuse detection and privacy-minimal telemetry.
- `CAT-22-OPS-001`: handle duplicate activation, clock rollback, offline revocation delay, rights dispute, malicious update, key leakage, vendor termination and takedown.
- `CAT-22-COM-001`: distinguish vendor license cost, TEKORA setup/support, tax, renewal, publisher settlement, refund and entitlement; require territory/resale rights.
- `CAT-22-ACC-001`: verify rights before publication, artifact signature, activation limits, offline disclosures, renewal/revocation, refund and takedown paths.

## 6. Requirement traceability and unresolved decisions

| Trace | Status | Owner role / resolution |
|---|---|---|
| PLT-001–PLT-025 to category children | PROPOSED | Product/requirements owner TBD; maintain parent-to-child map in this baseline; owner approves origin/status. |
| CAT-01–CAT-22 to product families/workflows | PROPOSED | Product/domain owner TBD per category; candidate families preserved; validate segments and SKU boundaries. |
| WF-01–WF-18 to actor, state, failure, notification, audit and test | PROPOSED | Requirements owner TBD; category mapping in §3/§5; formal sequence/state diagrams are Phase 04. |
| TST-001–TST-035 to acceptance criteria | PROPOSED | Quality/security/operations owners TBD; tests are planned evidence, not existing implementation. |
| RSK-001–RSK-026 to requirements | OPEN | Risk owners TBD; RSK-003 remains BLOCKING; assign treatment and residual-risk acceptance. |
| DEC-001–DEC-014 | PENDING | Project owner/qualified functional decision owner; demand, MVP, providers, legal, pricing, design and operations choices remain open. |

No MVP score or release classification is inferred. Unknown segment, provider, configuration, state transition, data retention, API schema, performance target, price, tax, support SLA, RPO/RTO and legal status stays TBD / NEEDS VERIFICATION / BLOCKED with the owner roles in §§2 and 5.

## 7. Phase 02 baseline approval gate

The project owner accepted this requirements baseline on 2026-12-10, closing the Phase 02 baseline approval gate. Acceptance covers the documented sources, category completeness, priority treatment and preservation of unresolved decisions. It does not approve individual provider, legal, pricing, MVP, SKU, API, architecture or customer-segment decisions; those remain explicitly proposed or TBD pending their own evidence and approvals. Phase 03 UX research/design is active under the user's instruction to continue.

