# Phase 04 — Platform Architecture & Engineering Design

**Date:** 2026-12-10  
**Status:** OWNER-APPROVED BASELINE — DEC-TECH-001–012 approved at the conceptual baseline level on 2026-12-10; exact versions and production/provider choices remain open.  
**Scope:** Platform-wide architecture design, not application implementation.

## 1. Purpose and decision boundary

This package translates the accepted Phase 02 requirements and proposed Phase 03 design into reviewable architecture for the four connected surfaces: public marketplace, customer portal, Developer Hub, and internal operations. It preserves the full 22-category scope and the company-operated TEKORA control plane while allowing services to be owned, managed, integrated, resold, partner-delivered, or hybrid.

The owner authorized opening Phase 04 on 2026-12-10 while carrying Phase 03 gaps as tracked follow-ups. After the baseline was presented for review, the owner instructed: “complete push and continue with next phase.” This is recorded as approval to proceed with DEC-TECH-001–012 at the conceptual baseline level and to open Phase 05. This does not close Phase 03, approve an MVP or provider, select exact dependency versions, approve identity-provider build/buy, or authorize live credentials, paid/production infrastructure, external services or production operations.

DEC-TECH-001–012 are **APPROVED at the conceptual baseline level**. Provider, legal, hosting-region, data-retention, capacity, cost, recovery objectives and operational staffing evidence remain **NEEDS VERIFICATION** or separately **PENDING/BLOCKED** as identified below.

## 2. Evidence basis and preservation

Inputs reviewed: `AGENTS.md`; Master Platform Blueprint Sections 24–27 and 29–41; accepted Phase 02 baseline; Phase 03 report, baseline and participant reports P-01–P-03; Comprehensive Discovery Addendum; Architecture/API/Event/Data Contracts; Technical Decision Register; Engineering Environment and OpenCode Runbook; Implementation Execution Playbook; provider due diligence; privacy/security and pricing frameworks; and repository audit notes.

Phase 03 carry-forward items: CUS-01 onboarding remains partial; study sample is three developer-context participants and is not representative; interactive browser/reflow/accessibility/theme/font review and owner design approval remain open. Treat the API reference and credential design as candidate inputs only. These gaps affect portal UX and identity/credential requirements and must be revisited before implementation or design approval.

## 3. Candidate architecture

### 3.1 Deployment shape

**APPROVED baseline:** begin with a modular monolith organized around explicit bounded contexts. Deploy a web experience and an application/API runtime as the initial logical components only if the approved framework/runtime requires it. Keep background work behind an internal job/worker boundary. Do not create independently deployed microservices, Kubernetes, service mesh, CQRS infrastructure, or event sourcing without measured need and a separately approved ADR.

The system of record is a relational transactional store. A cache or coordination service is optional and must never own durable business state. A message broker is optional until a concrete asynchronous workflow justifies it. Object storage is behind an adapter. Every external provider is behind a capability-aware adapter; provider-specific states and limits remain inspectable without leaking raw provider semantics into customer domain states.

### 3.2 Context map

| Context | Owns | Dependencies / integration boundary |
|---|---|---|
| Identity & Access | Principals, sessions, MFA, roles, policies and authorization decisions | Identity issuer; no business billing or provider secrets |
| Customer & Organization | Organizations, memberships, invitations, verification | Identity; tenant root for customer data |
| Workspace & Projects | Workspaces, projects, environments, ownership and scoped access | Customer/Organization; environment separation |
| Catalog & Offers | Categories, products, product versions, delivery model, provider capability references, offers and eligibility | Provider capability registry; no price approval authority |
| Pricing & Quotes | Versioned price books, quote lines/snapshots, discount approvals, fees/tax inputs | Catalog, commercial evidence and approval workflow |
| Orders | Customer intent, order and line snapshots, lifecycle | Quote, payment/credit policy, provisioning request |
| Provider Registry & Integrations | Provider legal/contract status, capabilities, adapters, accounts, credential references, webhook intake and health | Restricted operator boundary; secret manager reference only |
| Provisioning & Resources | Desired/observed resource state, operation workflow, resource dependencies, drift and compensation | Orders, provider adapters, resource inventory |
| Billing & Finance | Invoices, credit notes, receivables, ledger/reconciliation records and settlement cases | Pricing snapshots, payments, control numbers; finance segregation |
| Payments | Payment attempts, provider transactions, refunds/reversals and authoritative observations | Provider adapter; never grants entitlement directly |
| Control Numbers | Issuance, payer reference, expiry/replacement/cancellation and status reconciliation | Provider adapter; independent from payment and invoice state |
| Subscription & Entitlements | Subscription terms and access grants/effective periods | Verified payment or approved credit/manual-invoice policy |
| Metering & Usage | Provenance-bearing usage events, aggregation, corrections and rating inputs | Product meters, resources; price book version reference |
| Workflow & Approvals | Approval policies, dual-control decisions, operator action requests | Finance, security, provisioning and catalog publishing |
| Developer Hub | API applications, TEKORA-issued tokens, webhook endpoints/deliveries, docs and sandbox policy | Project-scoped IAM; provider credentials are out of scope |
| Notifications | Templates, consent/preferences, delivery attempts and suppression | Domain events; delivery provider adapters |
| Support & Incidents | Cases, incident timeline, escalation, customer-visible updates | Tenant-safe references to orders/resources/providers |
| Audit & Data Governance | Append-only actor/action/evidence metadata, classifications, retention and legal holds | All contexts; no secret payloads |
| Analytics & Reporting | Derived read models and operational/commercial reporting | Read-only feeds; no source-of-truth mutation |

These are logical boundaries, not a commitment to packages or deployables. Shared tables across contexts are discouraged; cross-context writes go through an owning service boundary and explicit contract.

### 3.3 Dependency and control-plane flow

Identity and organization membership scope every customer action. Workspace/project/environment scopes resources and credentials. Catalog capability and offer eligibility produce a versioned quote; an accepted quote creates an immutable order snapshot. An approved payment, credit, or invoice policy permits entitlement and provisioning orchestration independently. Provider observations update resources and the specific financial or fulfilment aggregate they evidence. Notifications and analytics consume sanitized events. Operators use approval workflows and auditable tools rather than editing provider or finance records directly.

The visual infrastructure map, AI assistant, automation studio, multi-provider failover and reseller marketplace remain candidate capabilities. They require verified data, permission-filtered reads, explicit action approval and per-provider feasibility. No inferred topology or AI-generated action may become authoritative state.

### 3.4 Logical ERD and invariants

This is a logical model, not a physical schema. IDs are opaque. Tenant scope and lifecycle constraints require explicit database and service enforcement.

```mermaid
erDiagram
  IDENTITY ||--o{ MEMBERSHIP : participates
  ORGANIZATION ||--o{ MEMBERSHIP : includes
  ORGANIZATION ||--o{ WORKSPACE : owns
  WORKSPACE ||--o{ PROJECT : contains
  PROJECT ||--o{ ENVIRONMENT : separates
  ENVIRONMENT ||--o{ RESOURCE : scopes
  CATEGORY ||--o{ PRODUCT : classifies
  PRODUCT ||--o{ PRODUCT_VERSION : versions
  PRODUCT_VERSION ||--o{ OFFER : offered_as
  OFFER ||--o{ SKU_VERSION : priced_by
  SKU_VERSION ||--o{ QUOTE_LINE : snapshots
  QUOTE ||--o{ QUOTE_LINE : contains
  QUOTE ||--o| ORDER : accepted_as
  ORDER ||--o{ ORDER_LINE : contains
  ORDER ||--o{ PROVISIONING_OPERATION : fulfills
  RESOURCE ||--o{ PROVISIONING_OPERATION : changes
  PROVIDER ||--o{ PROVIDER_ACCOUNT : contracts
  PROVIDER_ACCOUNT ||--o{ PROVIDER_CAPABILITY : exposes
  PROVIDER_ACCOUNT ||--o{ PROVIDER_TRANSACTION : records
  ORDER ||--o{ INVOICE : billed_by
  INVOICE ||--o{ PAYMENT_ATTEMPT : settled_by_attempt
  PAYMENT_ATTEMPT ||--o{ PAYMENT_OBSERVATION : observed_as
  INVOICE ||--o{ CONTROL_NUMBER : referenced_by
  CONTROL_NUMBER ||--o{ CONTROL_NUMBER_OBSERVATION : observed_as
  PROVIDER_ACCOUNT ||--o{ SETTLEMENT_BATCH : reports
  SETTLEMENT_BATCH ||--o{ SETTLEMENT_LINE : contains
  SETTLEMENT_LINE }o--o{ PAYMENT_ATTEMPT : reconciles
  ORDER ||--o{ SUBSCRIPTION : may_create
  SUBSCRIPTION ||--o{ ENTITLEMENT : grants
  RESOURCE ||--o{ USAGE_EVENT : emits
  PROJECT ||--o{ API_CREDENTIAL : scopes
  PROJECT ||--o{ WEBHOOK_ENDPOINT : configures
  WEBHOOK_ENDPOINT ||--o{ WEBHOOK_DELIVERY : receives
  IDENTITY ||--o{ AUDIT_EVENT : acts
```

Key invariants:
- Organization, workspace, project, environment and resource ownership are explicit; all reads and writes enforce tenant/resource scope server-side.
- Product capability, product version, commercial offer, SKU/price version, provider offer and quote/order snapshot are distinct records.
- Provider credential material is not stored in customer or general business tables; references are opaque, access-controlled and auditable.
- Orders, provisioning operations, payment attempts, payment observations, control numbers, invoices, subscriptions, entitlements, usage and settlements retain independent IDs, state machines and histories.
- Payment success is evidence from an authenticated provider callback or authoritative provider query; control number, screenshot and user claim are not proof.
- UNKNOWN provider outcomes remain unresolved and require reconciliation before retry, provisioning or customer claims.
- Issued invoice and accepted quote totals are immutable; corrections use linked adjustment/credit records.
- Settlement allocation permits partial/unmatched/multiple-line outcomes where provider contracts support them; no forced match.
- Meter records retain source, unit, event time, ingestion time, correction provenance and rating version.
- Audit records capture actor, tenant, action, target, time, reason, correlation, evidence reference and outcome, without secrets or unnecessary PII.

### 3.5 API and event boundary

The existing `ARCHITECTURE_API_EVENT_DATA_CONTRACTS.md` remains the proposed baseline. Candidate public API rules: `/api/v1`, JSON UTF-8, UTC timestamps, decimal-string money plus ISO currency, opaque identifiers, cursor pagination, stable error codes with RFC 9457-compatible envelopes, server-side authorization, scoped idempotency keys, optimistic concurrency, rate limits and documented retry/deprecation behavior. These are candidates until Requirements/Architecture approval and API schemas are reviewed.

Candidate bounded API groups: identity/session; organizations/memberships; workspaces/projects/environments; catalog/offers/quotes; orders/resources/provisioning operations; invoices/payments/control numbers/subscriptions/usage; API applications/credentials/webhooks; support/incidents; and operator-only provider, approvals, reconciliation and audit tools. Exact paths and request/response schemas require endpoint-level contracts; resource names in earlier docs are not implementation commitments.

Candidate command/read boundaries for contract review (no route is implemented or final):

| Capability | Candidate operation | Required scope and security | Idempotency / concurrency | Failure and recovery semantics |
|---|---|---|---|---|
| Catalog discovery | `GET /api/v1/catalog/categories`, `/products`, `/offers` | Public fields only; unpublished/contract-only offers filtered by policy | Read-only cursor pagination | Return provider/mode/eligibility limitations; do not expose unsupported regions or claims |
| Quote | `POST /api/v1/quotes` | Authenticated organization/project; quote eligibility and price version checked server-side | Idempotency key per principal and quote operation | Preserve submitted inputs; return validation/availability reasons; do not create order on timeout without lookup |
| Order submission | `POST /api/v1/orders` | Organization role with order permission; environment and offer eligibility enforced | Idempotency key; immutable quote snapshot | Ambiguous acceptance is UNKNOWN and resolved by operation lookup; no duplicate order |
| Payment initiation | `POST /api/v1/invoices/{id}/payment-attempts` | Finance-capable organization role; invoice ownership; verified payment route | Idempotency key per invoice/attempt; provider key if supported | Pending/unknown remain explicit; no entitlement until authoritative final evidence |
| Control-number request | `POST /api/v1/invoices/{id}/control-numbers` | Invoice and payer scope verified; route-specific authorization | Idempotent issuance/replacement intent; uniqueness per provider reference | Provider pending/unknown is reconciled; issuing a reference is not payment |
| Resource view | `GET /api/v1/projects/{id}/resources` | Project membership and resource policy checked for every item | Read-only cursor | Redact provider/internal data; no cross-tenant enumeration |
| Provisioning command | `POST /api/v1/resources/{id}/operations` | Resource owner and operation permission; policy/approval where consequential | Idempotency key and resource version/ETag | Persist operation identity before provider call; UNKNOWN reconciled before retry |
| Developer credential | `POST /api/v1/projects/{id}/api-credentials` / revoke route | Project owner/admin with narrow credential permissions; environment-specific scopes | Idempotent create/revoke; one-time reveal | Secret shown once, audit reveal; revocation must invalidate authorization and be verifiable |
| Webhook delivery inspection | `GET /api/v1/projects/{id}/webhook-deliveries` | Project-scoped role; payload redaction and retention policy | Read-only cursor | Replay is a separate elevated command requiring evidence, policy and audit |
| Operator reconciliation | internal-only settlement/reconciliation command | Finance role plus independent approval for sensitive correction; dual control | Idempotent decision reference and optimistic version | Preserve original records; represent unmatched/disputed; never force a match |

All mutations require stable validation errors and safe correlation IDs. Exact OAuth scopes, role names, rate limits, retention, payload schemas, pagination limits and deprecation policy remain TBD until the permission matrix and endpoint contracts are approved. The customer-facing TEKORA API token and provider credential are separate trust domains; no customer endpoint may reveal underlying provider secret material.

### 3.5.1 Candidate event contract

The candidate envelope is:

```json
{
  "event_id": "opaque-id",
  "event_type": "payment.status_observed.v1",
  "schema_version": 1,
  "occurred_at": "RFC3339 timestamp",
  "received_at": "RFC3339 timestamp",
  "producer": "payments-context",
  "tenant_id": "opaque-tenant-id",
  "aggregate_type": "payment_attempt",
  "aggregate_id": "opaque-id",
  "aggregate_version": 3,
  "correlation_id": "opaque-id",
  "causation_id": "opaque-id",
  "idempotency_key": "opaque-key-reference",
  "data_classification": "CONFIDENTIAL",
  "payload": {
    "normalized_status": "PENDING",
    "provider_reference": "redacted-reference",
    "evidence_reference": "restricted-evidence-id"
  }
}
```

The sample uses synthetic placeholders and is not a final schema. Provider secrets, raw authorization data and unnecessary personal data are excluded. Preserve raw provider observations in a restricted evidence store only when necessary and contractually permitted; customer-visible state derives from a versioned normalization mapping and evidence strength. Delivery is at-least-once where a broker/webhook requires retry; consumers must be idempotent. Ordering is guaranteed only per aggregate if the selected transport supports it. Dead-letter replay requires an operator, reason, policy check and audit event.

### 3.5.2 Core sequence and state boundaries

```mermaid
sequenceDiagram
  actor Customer
  participant API as TEKORA API
  participant Order as Orders
  participant Finance as Payments/Control Numbers
  participant Provider as Provider Adapter
  participant Provision as Provisioning
  participant Resource as Provider Service
  Customer->>API: Submit accepted quote (idempotency key)
  API->>Order: Validate tenant, eligibility, immutable quote
  Order-->>API: Order accepted / stable order ID
  API->>Finance: Apply approved payment or credit path
  Finance->>Provider: Initiate payment/control-number operation
  Provider-->>Finance: Pending, success, failure or ambiguous timeout
  Finance->>Finance: Record provider observation; reconcile UNKNOWN
  Finance-->>Provision: Eligibility signal only after verified policy condition
  Provision->>Provider: Idempotent provisioning command
  Provider->>Resource: Create/configure supported resource
  Provider-->>Provision: Authoritative operation result
  Provision->>Provision: Verify health; compensate or manual review on partial failure
  Provision-->>API: Resource state and evidence reference
  API-->>Customer: Separate order, payment, control-number and fulfilment states
```

```mermaid
stateDiagram-v2
  [*] --> Pending
  Pending --> Succeeded: authoritative provider evidence
  Pending --> Failed: authoritative provider failure
  Pending --> Unknown: timeout / ambiguous response
  Unknown --> Reconciling: status query / report / operator evidence
  Reconciling --> Succeeded: matched final success
  Reconciling --> Failed: matched final failure / not processed
  Reconciling --> Pending: provider still processing
  Reconciling --> ManualReview: conflicting or insufficient evidence
  ManualReview --> Reconciling: additional evidence / approved decision
```

The state diagram is for an external operation observation only; it does not merge payment, control number, invoice, order, entitlement or provisioning state machines. Retry and entitlement transitions must be specified per provider contract and product policy.

Events are versioned, tenant-scoped and emitted through an outbox if asynchronous messaging is approved. Each event includes unique event ID/type/schema version, occurred/received timestamps, producer, tenant, aggregate/version, correlation/causation, idempotency and data classification. Consumers deduplicate through inbox records. Webhooks verify signatures over raw bytes, enforce supported timestamp/replay controls, persist delivery identity and attempt state, and redact payloads. Poison events go to a controlled dead-letter/manual-review path; replay requires authorization and audit.

First contract set for detailed Phase 04 review: `order.submitted`, `provisioning.requested`, `provisioning.observed`, `payment.status_observed`, `control_number.status_observed`, `invoice.issued`, `settlement.imported`, `settlement.match_decided`, `entitlement.state_changed`, `usage.recorded`, `provider.health_changed`, `webhook.delivery_changed`, `approval.decided`, and `audit.recorded`. Schema, ordering, retention, delivery guarantees and provider mappings remain TBD. Do not promise exactly-once delivery; require idempotent effects and reconciliation.

### 3.6 Provider capability model

Provider registry entries need legal entity/contract evidence, service and delivery model, supported products/features, regions, currencies, quotas, auth type/scope, rate limits, sandbox/live status, webhook signature/replay semantics, idempotency support, timeout/retry rules, health/support state, data-processing/retention terms, price/cost evidence, effective dates and review owner. Evidence classes E0–E5 remain as defined in the Addendum. E1 public documentation is not onboarding approval. Adapter behavior is capability-specific; absence of support must be explicit. Provider failover is allowed only after consistency, portability, cost, DNS/TTL, RTO/RPO and rollback evidence.

### 3.7 Data classification and tenancy

Use proposed classes PUBLIC, INTERNAL, CONFIDENTIAL, RESTRICTED, with the exact taxonomy and retention schedule requiring privacy/security and legal review. Tenant business data, platform security telemetry, provider secret references and secret values have separate access and retention boundaries. For every entity record purpose, controller/processor role, lawful basis, source, region, recipient/subprocessor, retention trigger, legal hold, export/deletion and backup expiry. Tanzania is the initial context, but hosting/data-residency requirements and cross-border transfers require legal validation; do not assume local-only storage is mandatory or automatically compliant.

## 4. Technology options and ADR status

| ADR | Topic | Working recommendation | Status / evidence required |
|---|---|---|---|
| DEC-TECH-001 | Topology | Modular monolith first | APPROVED conceptual baseline |
| DEC-TECH-002 | Web | Next.js, React, TypeScript | APPROVED conceptual baseline; exact versions pinned in Phase 05 |
| DEC-TECH-003 | API | Java LTS, Spring Boot, Maven | APPROVED conceptual baseline; exact versions pinned in Phase 05 |
| DEC-TECH-004 | System of record | PostgreSQL | APPROVED conceptual baseline; hosting remains undecided |
| DEC-TECH-005 | Cache | Redis only for justified ephemeral use | APPROVED conditional; omit absent measured need |
| DEC-TECH-006 | Messaging | RabbitMQ if asynchronous workflows justify it | APPROVED conditional; omit absent measured need |
| DEC-TECH-007 | API contract | REST + OpenAPI | APPROVED conceptual baseline; schemas remain contract work |
| DEC-TECH-008 | Event consistency | Transactional outbox/inbox where async is approved | APPROVED pattern; schemas/transport remain open |
| DEC-TECH-009 | Local environment | Docker Compose for disposable dependencies | APPROVED for local/test only |
| DEC-TECH-010 | CI | GitHub Actions | APPROVED baseline; hardening remains |
| DEC-TECH-011 | Browser E2E | Playwright | APPROVED baseline; suite remains phase-scoped |
| DEC-TECH-012 | Observability | OpenTelemetry-compatible traces/metrics/logs | APPROVED baseline; data/cost controls remain |
| DEC-TECH-013 | Hosting/cloud | Compare regional, legal, cost, resilience and exit options | PENDING; provider/legal and cost evidence absent |
| DEC-TECH-014 | Identity | OIDC-compatible build/buy evaluation | PENDING; recovery, MFA, residency, availability, vendor exit and cost absent |
| DEC-TECH-015 | DNS/domain | Verified registrar/provider route | BLOCKED pending .tz eligibility and contract verification |
| DEC-TECH-016 | Payment/control number | Licensed/authorized route confirmed for TEKORA's role | BLOCKED pending legal and provider E2–E5 evidence |
| DEC-TECH-017 | Typography/design | Reopen Phase 03 carry-forward | PENDING browser/glyph/license/performance/accessibility/owner review |
| DEC-TECH-018 | Production/DR | No topology selected | PENDING capacity, cost, regional, RTO/RPO and restore evidence |

No exact tool version is selected in this proposal. Version selection requires dated official support documentation and a compatibility review at implementation kickoff. A recommendation is not approval.

## 5. Operational boundaries and observability

Define separate customer service, TEKORA platform, and upstream provider health. Candidate signals include request latency/error rates, queue age/depth where a broker exists, webhook verification/replay rejection, provider timeout/rate-limit/credential failures, UNKNOWN age, reconciliation backlog, provisioning drift, payment/settlement mismatch counts, backup age/restore evidence, and audit delivery. Metrics must avoid tenant IDs, secrets or high-cardinality PII labels. Logs contain correlation IDs and redacted references; traces redact request bodies and auth headers. Alerts require an owner, runbook and actionable threshold; thresholds are NEEDS VERIFICATION until service objectives and staffing are approved.

## 6. Phase 05 implementation entry conditions

Before foundation implementation, obtain explicit owner decisions for the minimum stack and deployment/security boundary; approve a bounded MVP while preserving the long-term 22-category scope; close or consciously carry Phase 03 UI/accessibility gaps with named owners; validate data/privacy and provider evidence for the selected flows; define measurable availability, latency, capacity, RTO/RPO, retention, support coverage and cost ceilings; agree threat model and test strategy; and approve API/data/event schemas. No implementation is authorized by this design document.

