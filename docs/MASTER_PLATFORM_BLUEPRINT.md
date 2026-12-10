Warning: truncated output (original token count: 36613)
Total output lines: 1299

# TEKORA — Master Platform Blueprint

**Working brand:** TEKORA  
**Tagline:** Technology, Connected.  
**Document role:** Authoritative product-definition and engineering-intent baseline  
**Project stage:** Discovery and documentation; no implementation claimed  
**Status convention:** Proposed/working items remain distinguishable from confirmed decisions and verified facts.

---

## 1. Executive vision

TEKORA is a unified technology services platform intended to connect technology services, infrastructure, digital products, developer capabilities, customer operations and managed services through one coherent ecosystem.

The platform should allow individuals, businesses, institutions and developers to discover, evaluate, purchase, configure, integrate, operate, monitor, pay for and manage technology services. It should also give internal teams a secure operational environment to sell, deliver, provision, support, maintain and govern those services.

TEKORA is not simply:
- a company brochure;
- a hosting storefront;
- a directory that redirects customers to unrelated third-party systems;
- a single-provider control panel;
- a promise that every listed service is owned or directly operated by TEKORA.

It is a **unified customer experience and service control plane** across company-delivered, managed, integrated, resold and partner-delivered capabilities. The delivery model for each offer must be explicit and truthful.

## 2. Brand and project boundaries

### 2.1 Working identity
- Name: **TEKORA**.
- Tagline: **Technology, Connected.**
- The name was selected as the strongest working option for pronunciation in Swahili and English, memorability, distinctiveness, premium character and breadth across technology services.
- Other considered names included KIVORA, TAVORA, NUVORA and ZENVORA.
- NEXORA is a separate existing user project and must not be reused.
- Domain, trademark, BRELA/company-name, social-handle, linguistic and market-conflict validation is **PENDING**. Do not state the brand is registered, legally clear or available.

### 2.2 Discovery boundary
Current work is to define and design the platform. Company ownership, legal structure, equity, commercial ownership and related governance questions are deferred until after the platform definition. Do not force those discussions into this stage.

A separate Wi-Fi management system was discussed independently; it is not automatically part of TEKORA. Integration or inclusion requires explicit approval.

## 3. Product surfaces and actors

### 3.1 Public website and service marketplace
Public-facing service discovery and trust layer:
- company/platform overview and value proposition;
- searchable, filterable service catalog and categories;
- service detail pages with delivery model, regions, dependencies, plans, pricing, limits, SLA/availability disclosures and prerequisites;
- comparison and configuration journeys;
- documentation, developer resources, status information, support and contact;
- account creation and conversion paths;
- clear distinction between available, preview, waitlist, partner-delivered, sandbox-only and unavailable services.

### 3.2 Customer portal
Authenticated customer experience:
- personal and organization accounts, teams, roles and workspaces;
- projects and environments;
- service discovery, quote/order, checkout and payment;
- subscriptions, invoices, receipts, control numbers and transaction history;
- provisioning and service lifecycle;
- resources, infrastructure map, configuration and credentials;
- usage, quotas, limits, billing, cost and alerts;
- API keys, integrations, webhooks and developer workspace;
- support tickets, service health, notifications and audit activity;
- renew, scale, suspend, cancel, restore and transfer workflows where supported.

### 3.3 Unified Developer Hub
An integrated developer environment described in Section 10: API catalog, documentation, sandbox, request testing, SDKs, webhook tooling, credentials, usage and test-to-live progression.

### 3.4 Internal Operations Platform
Controlled staff-facing workspaces:
- identity, roles, staff access and audit;
- CRM, leads, sales, quotes, contracts and customer onboarding;
- catalog, product, plan and pricing governance;
- orders, fulfilment, provisioning and service lifecycle;
- provider/partner operations and integrations;
- finance, billing, payment reconciliation and refunds;
- support, incidents, SLAs and escalations;
- engineering, change, release, infrastructure and asset management;
- security, compliance evidence, risk and incident response;
- reporting, analytics, approvals and policy administration.

### 3.5 Actor groups
Customers/individuals; organizations and organization administrators; developers; resellers/partners; support agents; sales/customer-success staff; finance staff; service operators; engineers/SRE; security/compliance staff; catalog/pricing administrators; privileged platform administrators. Exact roles and permission matrices are **PENDING requirements engineering**.

## 4. Delivery and service ownership models

Every catalog item and order must identify its delivery model:
1. **Owned/operated:** TEKORA directly operates the relevant service capability.
2. **Managed:** TEKORA manages a customer's service or infrastructure, potentially on external infrastructure.
3. **Integrated:** TEKORA provides a unified interface/workflow while an external provider performs part of the service.
4. **Resold:** TEKORA sells an authorized third-party service under agreed commercial terms.
5. **Partner-delivered:** an approved partner performs the service or a material portion.

Do not infer direct ownership, accreditation, SLA, region, capability or support entitlement from a catalog listing. Provider agreements, credentials, approvals, geographic coverage, rate limits, outage behavior, support boundaries, data handling and commercial constraints must be explicit.

A hybrid model is a working direction, not a final commercial/legal decision.

## 5. Service catalog — 22 draft categories

The following catalog is a broad discovery baseline. It is not yet a verified final catalog, a promise of availability, or proof of operational capability. Requirements engineering must decompose each service into product, plan, workflows, acceptance criteria, dependencies, risks and delivery model.

### 01. Domains, DNS & Internet Services
- Domain search, registration, transfer, renewal, contact management, locks, privacy, forwarding, lifecycle, expiry, recovery and portfolio management.
- DNS zone and record management; CRUD; bulk operations; templates; history/versioning; rollback; BIND import/export; propagation checks.
- Advanced DNS: GeoDNS, weighted, latency-based, failover, health checks, multi-provider and private DNS where providers support them.
- DNSSEC and domain security; certificate/SSL/TLS inventory, provisioning integrations, renewal and expiry monitoring.
- Brand protection, typosquatting, phishing, abuse and domain reputation monitoring.
- DNS monitoring, drift detection, diagnostics, IP/ASN, reverse DNS, reputation, CIDR, BGP and network intelligence integrations.
- CDN/edge integration; APIs, webhooks, SDKs, CLI and Terraform workflows.
- Domain lifecycle/recovery center; migration assistant with preflight and rollback; DNS templates and one-click integrations; approval workflows; multi-provider DNS management; portfolio risk dashboard.
- Email DNS security assistant for SPF, DKIM, DMARC, MTA-STS and TLS-RPT.
- RDAP-first domain lookup with fallback where appropriate.
- Tanzania `.tz` registration pathway only through authorized registrar/registry relationships and verified current TCRA/registry rules.
- Constraints: do not claim registrar or certificate authority status without accreditation/authorization. DNS failover is not necessarily instant; TTL, resolver caching and provider behavior matter. TLD lifecycle and recovery policies vary.

### 02. Web Hosting, Application Hosting & Compute
Shared/reseller hosting; VPS; dedicated servers; application hosting for WordPress/CMS, PHP, Java, Node.js, Python, .NET and static applications; resource allocation; staging/cloning; backups; SSH/SFTP; cron; logs; scaling; migration; recovery; deployment and runtime configuration.

### 03. Cloud Infrastructure & Virtualization
Virtual machines, bare metal, virtual networks, storage, snapshots, load balancers, high availability, autoscaling, multi-cloud resource views, provisioning, topology, configuration drift, cost and capacity management. Provider-specific limits and regions must be visible.

### 04. Containers, Kubernetes & Runtime
Docker workloads; image registries; managed/self-managed Kubernetes; clusters and node pools; Helm; ingress; secrets integration; autoscaling; container security scanning; GitOps; workload observability; backup and recovery. Kubernetes is not mandatory where simpler runtime is sufficient.

### 05. Networking & Connectivity
Virtual networks, VLANs, subnets, IPAM, public/private IPs, VPN, SD-WAN, routing, load balancing, bandwidth and QoS, Wi-Fi, private connectivity, BGP, network topology, diagnostics and monitoring. Do not merge an independent Wi-Fi management project without approval.

### 06. Database Services
Managed SQL/NoSQL; PostgreSQL, MySQL, MariaDB, SQL Server and other justified engines; Redis as cache/data service where appropriate; provisioning; backup; replication; failover; migration; query/performance monitoring; access/security; point-in-time recovery. Engine availability depends on providers and operational support.

### 07. Storage, Backup & Disaster Recovery
Object, block and file storage; S3-compatible APIs; snapshots; backup policies; retention; replication; restore; RTO/RPO objectives; immutable backups; ransomware-resilient design; restore testing and disaster-recovery planning. A backup is not verified until restore tests succeed.

### 08. Email Infrastructure
Business mailboxes, domains, aliases, groups, SMTP/IMAP/POP, transactional and bulk email APIs, delivery analytics, SPF/DKIM/DMARC/MTA-STS/TLS-RPT, spam/malware protection, migration, archive, sender reputation, bounce and suppression management, consent and deliverability diagnostics.

### 09. SMS, Voice & Omnichannel Communication
SMS/OTP, voice, virtual numbers, IVR, WhatsApp Business integrations, push notifications, unified APIs, templates, analytics, sender identity, consent, delivery receipts and provider fallback where contractually and technically supported.

### 10. Payment Infrastructure, Billing & Fintech Integrations
Payment gateway integrations; mobile money, bank and card channels; invoices, receipts, subscriptions and recurring billing where supported; metering; refunds/reversals; reconciliation; webhooks; audit and provider integrations.
**Control Number Management is a distinct first-class capability**, not just a payment field:
- create/assign and uniquely map a control number to customer, organization, invoice, order or subscription;
- lifecycle statuses, validity/expiry, renewal, cancellation and replacement;
- duplicate prevention and idempotent processing;
- paid, unpaid, pending, expired, cancelled, partially paid, overpaid, underpaid and unmatched states where provider/business rules permit;
- reconciliation of control-number records against provider/bank statements and received transactions;
- audit trail for generation, assignment, status changes, callbacks, manual review and reconciliation;
- provider-side verification, authenticated callbacks and signed webhooks; screenshots are never proof of payment;
- handle delayed callbacks, duplicate notifications, reversals, refunds, timeouts and provider outages.
Do not assume TEKORA is a licensed payment processor, bank, custodian or financial institution. Verify provider contracts, regulatory permissions, geography and Tanzania requirements before live money movement.

### 11. Developer Tools & API Infrastructure
API gateway/management; searchable API catalog and portal; authentication; scopes; rate limits; quotas; webhooks; API monetization; SDKs and documentation; event brokers; isolated sandbox; version lifecycle; schema registry; contract tests; API analytics and developer onboarding.

### 12. Software Development, DevOps & Deployment
GitHub/GitLab integrations; CI/CD; build/deploy pipelines; runners; environments; infrastructure as code; QA automation; artifact management; releases; rollback; preview deployments; SBOM and supply-chain security. Integrations require scoped access and explicit consent.

### 13. Cybersecurity & Information Security
Website, API, network, server, cloud and container security; IAM; WAF/DDoS integrations; vulnerability management; authorized penetration testing; malware/threat detection; SIEM integrations; incident response; forensics; privacy and governance. Security testing requires written authorization and scope. Tooling does not imply certification.

### 14. Monitoring, Observability & SRE
Infrastructure/APM; logs, metrics and traces; uptime and synthetic monitoring; database/network/container observability; alerts and incidents; status pages; SLI/SLO/SLA tracking; cost and capacity; AI-assisted diagnostics; dependency maps; error budgets and on-call workflows.

### 15. AI, ML & Automation Infrastructure
Model gateway; LLM and multimodal provider integrations; model/provider comparison; GPU/CPU compute; training/fine-tuning; model registry/evaluation/inference; embeddings/vector databases/RAG; agents; workflow/no-code automation; guardrails/security; monitoring/cost; human approval; prompt/version management. AI must respect permissions, data boundaries and evidence.

### 16. Media, Video & Realtime Infrastructure
Image/audio/video storage and transformation; transcoding; VOD/live streaming; HLS/DASH; WebRTC; conferencing and virtual classrooms; WebSockets; presence; private media; CDN; analytics; recording policies; subtitles and transcription. Respect consent, privacy, retention and regional restrictions.

### 17. Data Engineering & Analytics
Ingestion; ETL/ELT/CDC; pipelines; warehouse/lake; orchestration; BI/reporting; data quality; lineage/governance; streaming/batch; data science; data contracts; schema evolution and pipeline observability.

### 18. Business Applications & Digital Productivity
ERP, CRM, HRM, project management, collaboration, documents, workflow, engagement, e-commerce, application marketplace, managed updates, cross-application identity/synchronization/reporting. Avoid implying every application is internally built.

### 19. IT Consulting, Managed IT & Professional Services
Technology strategy; software engineering; managed IT/helpdesk; cloud/network/database/DevOps services; training; audits; SLA/contracts; quotations; schedules; work logs; delivery evidence and customer acceptance.

### 20. IoT, Smart Systems & Connected Infrastructure
Device provisioning/identity; MQTT/connectivity; telemetry; smart building/industrial/fleet solutions; automation; firmware/OTA; digital twins; simulators; device certificates; fleet monitoring and cost. Security lifecycle and device ownership must be explicit.

### 21. Digital Trust, Compliance & Identity
IAM, SSO, MFA, OAuth/OIDC/SAML; identity verification integrations; PKI; digital signatures; consent/privacy; compliance evidence; vendor risk; identity lifecycle; access certification and data-subject requests. Do not claim formal certification or regulated identity authority without evidence.

### 22. Licensing, Software Distribution & Digital Products
License creation/activation/validation; downloads/private repositories; Docker/Maven/npm/Python/NuGet registries; software marketplace; publisher management; updates; SBOM/signing; offline activation policies; license seats; vendor onboarding and entitlement management.

## 6. Shared platform engines

Define bounded contexts, ownership, APIs/events and data responsibility for:
1. Customer & Organization.
2. Product & Service Catalog.
3. Pricing & Offers.
4. Order Management.
5. Provisioning & Automation.
6. Provider Integration.
7. Billing & Financial.
8. Usage & Metering.
9. Subscription & Entitlement.
10. Support & Service Desk.
11. Monitoring & Observability.
12. Security & Compliance.
13. Notification.
14. Workflow & Approval.
15. Partner & Reseller.
16. Analytics & Intelligence.
17. Resource & Asset Registry.
18. Policy & Governance.

Shared engines must avoid duplicated domain logic across 22 categories. Define ownership and data boundaries before implementation.

## 7. Platform differentiators and cross-service capabilities

- **Unified Control Plane:** one coherent place to see and manage services, resources, subscriptions, orders, usage, health and lifecycle.
- **Infrastructure Visual Map:** resource topology, dependencies, regions/providers, status and relationships, based on verified inventory.
- **AI Infrastructure Assistant:** explain and recommend from authorized logs, metrics, traces and configuration; show evidence and respect access controls; never invent telemetry.
- **Intelligent Cost Optimization:** usage/cost visibility, forecasts and recommendations; disclose estimate assumptions and provider billing differences.
- **Multi-cloud and multi-provider operations:** normalized experience with explicit provider-specific capabilities and limitations.
- **Visual Automation Studio:** governed workflows, triggers, approvals, retries, audit and human-in-the-loop.
- **White-label/reseller ecosystem:** partner workspaces, delegated scopes, pricing and customer boundaries.
- **Third-party marketplace:** vetted providers, service descriptions, delivery responsibility, contracts and support boundaries.
- **Intelligent provisioning:** orchestration with idempotency, rollback/compensation and visible progress.
- **Unified billing and usage:** consistent customer experience while retaining provider-specific source evidence.

These are intended differentiators, not claims of existing implementation.

## 8. Customer journeys and lifecycle

### 8.1 Core service journey
Account → organization/workspace/project → discover service → compare plan/configuration → quote/order → payment or approved credit/billing → invoice/receipt → provisioning/provider integration → configuration/credentials → dashboard/monitoring → usage/cost → scale/renew/suspend/cancel/restore → support and audit.

### 8.2 Failure-aware lifecycle
Represent draft, awaiting approval, awaiting payment, payment pending, provisioning, active, degraded, suspended, failed, expired, cancellation pending, cancelled, recovery and archived states as appropriate. Do not use one generic status for all categories. Make responsible provider, next action, expected waiting and support path clear.

### 8.3 Organization and project model
Support personal and organization accounts, multiple memberships, role scopes, workspaces, projects and environments. Enforce tenant/org/project/resource ownership at every API and data access boundary. Detailed role matrix and hierarchy remain for requirements engineering.

## 9. Developer Hub specification

### 9.1 API catalog
Search/filter APIs by product, provider, category, version, authentication, region, sandbox/live support and lifecycle status. Include verified capability and prerequisite metadata.

### 9.2 Isolated sandbox
Separate sandbox credentials, data, endpoints and quotas from live environments. Clearly label simulated provider behavior. Never allow sandbox artifacts to cause real financial or production side effects.

### 9.3 API request workspace
Methods, URLs, headers, query/path parameters, body, auth, response, latency, history, collections, environment variables, scripts/assertions, schema validation and import/export. Protect secrets in saved collections and logs.

### 9.4 Documentation and SDKs
Interactive, versioned API docs; quickstarts; guides; code samples; changelogs; error references; webhook examples; SDKs for Java, PHP, Node.js, Python, .NET, Kotlin, Swift and other justified languages. Generate from verified schemas where possible.

### 9.5 Integrations and operations
Project integrations, sandbox/live separation, scoped credentials, rotation/revocation, webhooks, delivery attempts, signature verification, inspection and replay, provider health, usage, errors, quotas and billing. Fallback routing only where provider contracts and technical capabilities permit.

### 9.6 Mock/simulation engine
Clearly label simulated flows for payment initiated/success/failure/pending/reversed/timeout, duplicate events, invalid/expired control number, webhook delivery and provider errors. Simulations must be deterministic, isolated and auditable.

### 9.7 AI developer assistant
Ground responses in approved documentation, schemas, examples and verified provider capability. Cite source/version, say when information is missing, avoid leaking secrets or other tenants' data, and require confirmation for consequential actions.

### 9.8 Test-to-live journey
Create project → choose stack and integrations → issue sandbox credentials → test APIs and mocks → inspect webhooks → use docs/SDKs → validate security and usage → configure provider credentials/approvals → request live access → explicit review/approval → live enablement. Do not imply a sandbox automatically guarantees live access.

## 10. Internal operations requirements

- **Identity and staff access:** role separation, least privilege, MFA for privileged users, scoped access, joiner/mover/leaver, audit.
- **CRM and sales:** lead/customer records, opportunities, quotations, follow-ups, contracts and onboarding.
- **Catalog and pricing:** approvals, versioning, eligibility, regions, terms, taxes/fees and effective dates.
- **Orders and provisioning:** queues, dependencies, retries, idempotency, compensation, manual intervention and customer status.
- **Provider operations:** credentials in secrets manager, provider contracts/capabilities, health, quotas, costs and incidents.
- **Finance:** invoices, receipts, collections, refunds/reversals, reconciliation, ledger/audit and approvals.
- **Support:** tickets, priority, SLA, escalation, knowledge base, customer communication and resolution evidence.
- **Engineering/infra:** resource registry, topology, changes, deployments, incidents, capacity, backup and recovery.
- **Security/governance:** vulnerabilities, access review, audit, risk, policy, retention, incident response and compliance evidence.
- **Partners:** onboarding, due diligence, delegated access, resale agreements, revenue/pricing rules and customer ownership boundaries.
- **Analytics:** service adoption, reliability, costs, margins where authorized, support performance and operational trends.

## 11. UI/UX and visual design system

Premium UX is a foundational product requirement, not a final polish exercise. It must be professional, polished, modern, welcoming, intuitive, consistent and efficient, reducing friction and helping users enjoy using the platform.

### 11.1 Research and benchmarking
Research actual relevant patterns from:
- Stripe — payments, billing, subscriptions, developer workflows.
- Vercel — developer, project, environment and deployment workflows.
- Cloudflare — DNS, network, security and infrastructure control.
- DigitalOcean — cloud infrastructure and resource management.
- Supabase — developer onboarding and integrated DX.
- Twilio — communication APIs, logs and usage.
- Linear — information hierarchy, navigation and focused UX.

For each feature, inspect real pages/workflows and evaluate information architecture, navigation, visual hierarchy, typography, content density, interaction, form/table behavior, loading/empty/error/success states, responsiveness, accessibility, performance and recovery. Document source, date, observed pattern, suitability, adopted/adapted/rejected choice and rationale. Reference sites are inspiration, not requirements authority. Do not copy proprietary source, artwork or identity.

### 11.2 Global design system
One coherent platform design system across all 22 categories; category accents may distinguish services but must not create disconnected applications. Define:
- brand identity, palette, semantic colors and service accents;
- design tokens for spacing, sizing, radius, elevation, borders, typography and motion;
- global shell, navigation, breadcrumbs, search, notifications, account/workspace switcher;
- responsive layouts and reusable components;
- forms, validation, tables, filters, charts, cards, status indicators, dialogs, command/search patterns;
- onboarding, help, empty/loading/error/success states and recovery;
- light, dark and system themes; optional accent/density/dashboard customization where appropriate.

### 11.3 Provisional visual direction
Starting palette only; contrast and visual tests are required before final approval:
- Primary blue: `#315EFB`
- Teal: `#14B8A6`
- Deep navy: `#101828`
- Background: `#F7F8FC`
- Surface: `#FFFFFF`
- Border: `#E6EAF0`

Provisional service accents:
- payments `#0F9F83`;
- cloud `#3478F6`;
- developer/API `#7158E8`;
- AI `#8957D5`;
- cybersecurity `#D97706`;
- communications `#0EA5E9`;
- data `#0D9488`;
- media `#D9468F`;
- IoT `#CA8A04`;
- business apps `#3B69C9`;
- licensing `#64748B`.

Do not use color alone to convey status or chart meaning. Validate contrast in both themes.

### 11.4 Typography — mandatory research
Do not default to generic/common fonts merely because they are popular. Research and deliberately select a distinctive, premium, highly legible typography system. Evaluate separate roles for:
- display/headings;
- body/long-form content;
- UI labels and controls;
- numbers, metrics and tabular data;
- code and technical content.

Assess readability, visual character, Swahili and special-character coverage, responsive rendering, accessibility, weight availability, performance, licensing, fallback behavior and consistency. Test actual screens, forms, dense tables, charts, mobile layouts and long content. Document exact families, weights, roles and rationale. Typography selection remains a research/approval deliverable, not a guessed fixed choice.

### 11.5 Accessibility and responsive behavior
Target WCAG-aligned accessible patterns: semantic structure, keyboard operation, visible focus, contrast, labels/errors, screen-reader support, adequate touch targets, reduced motion, zoom/reflow, chart alternatives and non-color status cues. Test mobile, tablet and desktop. UX review is required per major workflow and module.

## 12. Architecture and engineering direction

These are selected working defaults for planning, not verified installed dependencies or final architecture. Validate supported releases, compatibility, cost, skills, deployment constraints and operational burden in Phase 04.

| Concern | Working direction |
|---|---|
| Web | Next.js, React, TypeScript |
| Styling | Tailwind CSS + custom design system |
| Component foundation | Evaluate and customize shadcn/ui |
| Backend | Java 21+ + Spring Boot |
| Security | Spring Security; OAuth 2.0/OIDC as appropriate |
| Persistence | Spring Data JPA/Hibernate |
| Primary database | PostgreSQL |
| Cache | Redis |
| Messaging | RabbitMQ |
| Migrations | Flyway |
| API | REST + OpenAPI; WebSockets where justified |
| Gateway | Evaluate Spring Cloud Gateway |
| Object storage | S3-compatible abstraction |
| Infrastructure | Docker, Terraform, Ansible; Kubernetes only when justified |
| Observability | OpenTelemetry, Prometheus, Grafana, centralized structured logs/alerts |
| Testing | JUnit 5, Testcontainers, Vitest, Playwright, API/integration/E2E/security/performance |
| CI/CD | GitHub Actions |

### 12.1 Architecture principles
- Start with a modular monolith and explicit bounded contexts.
- Define module ownership, domain models, contracts, events, dependencies and data boundaries.
- Extrac…22613 tokens truncated…terprise:** requires more complex scale, compliance, integration or operating model.
- **Partner-dependent:** cannot launch until provider authorization, contract, technical access and support path are confirmed.
- **Deferred/unsupported:** intentionally excluded for now with rationale, customer impact and reconsideration trigger.

Prioritization must consider customer value, demand evidence, strategic fit, technical complexity, operational burden, gross margin/cost exposure, provider dependency, legal/regulatory risk, security impact, time-to-validate and cross-category leverage. Do not prioritize only by implementation ease or feature count. Keep the complete long-term catalogue visible while clearly communicating what is actually available.

### 27.7 Evidence and completion standard

Each category must maintain a traceability matrix linking user-originated idea, approved requirement, product/SKU, workflow, UI screen, API/event, data entity, permission, provider dependency, test case, documentation and acceptance evidence. Proposed enhancements must be labelled as proposals; externally dependent facts must cite current authoritative provider/regulator documentation during the relevant phase. A document update alone does not complete research or implementation. Mark each line item DONE only with inspectable evidence; otherwise use PARTIAL, BLOCKED, MISSING, BROKEN or NEEDS VERIFICATION.

### 27.8 Second-pass audit outcome

**Status: PARTIAL — deeper category product discovery required.** All 22 categories have a structured baseline in Section 26 and deeper candidate decomposition in Section 27. However, the final SKU catalogue, country/provider capability matrix, legal validation, detailed state machines, API contracts, data schemas, price books, SLA commitments and measurable per-product acceptance criteria remain discovery deliverables. This is intentional: they must be verified and approved rather than fabricated. No implementation phase is authorized by this section.

---

## 28. All-category product discovery deep dive and global design-system specification

The following companion specifications are mandatory extensions to this Blueprint:

- [Category Deep Dive — All 22 Services](CATEGORY_DEEP_DIVE_22_SERVICES.md): decomposes each service category into product families, customer journeys, lifecycle, technical/commercial contracts, data, security, operational failure modes and acceptance evidence. It preserves partner/legal/provider uncertainty and records remaining discovery deliverables.
- [Global Design System — Color, Typography & UX](DESIGN_SYSTEM_COLOR_TYPOGRAPHY_UX.md): defines the proposed visual direction, global color tokens, 22 restrained service accents, theme behavior, typography candidates and specimen strings, information architecture for all four surfaces, interaction/component rules, accessibility/performance requirements and design approval gates.

### 28.1 Binding design principles

The public marketplace, customer portal, developer hub and internal operations must share one coherent design language and component foundation. Category identity is expressed through restrained accents and content-specific workflows, never through 22 disconnected mini-apps. Color, typography, accessibility, responsive behavior, interaction states, information architecture and performance are requirements from the beginning.

### 28.2 Color and typography status

The companion design specification records a proposed cobalt/teal and neutral palette, semantic status tokens, category accents, and Light/Dark/System themes. These are **PROPOSED**, not contrast-certified. The candidate type system (Manrope, Source Sans 3 and IBM Plex Mono, with Geist alternatives for evaluation) is **PROPOSED**, not selected. Contrast matrices, font specimens, Swahili/Latin Extended glyph tests, licensing, payload measurements and responsive rendering must be completed before design approval.

### 28.3 Accessibility and UX acceptance

Target WCAG 2.2 AA. Verify text/non-text contrast, keyboard operation, visible focus, semantic structure, assistive technology announcements, zoom/reflow, reduced motion, touch targets, accessible charts and mobile/tablet/desktop journeys. Automated scans are supplementary and do not constitute proof of conformance. Each key flow requires usability evidence and explicit empty/loading/error/pending/success/recovery states.

### 28.4 Product discovery status

The all-category deep dive is a stronger candidate-product baseline, not a final catalogue. Demand validation, provider/region/contracts, Tanzania legal/tax validation, SKU/price/cost/margin, state diagrams, API/event contracts, data/retention schemas, service ownership, support/SLA capacity, acceptance tests and runbooks remain open.

**Overall status remains PARTIAL.** No application implementation or production capability is implied. Continue discovery phases and require explicit user approval before implementation.


---

## 29. Provider, country and integration due diligence

Companion register: [Provider, Country & Integration Due Diligence](PROVIDER_COUNTRY_INTEGRATION_DUE_DILIGENCE.md).

This register records public evidence and explicitly separates it from provider approval. TCRA public guidance states .tz registration is performed through accredited registrars; TEKORA must establish accreditation or a lawful partner/reseller path before making .tz registration claims. BoT/OAG materials identify the national payment-system regulatory framework, including updated published legislation/regulations; the precise TEKORA role must be legally classified. PDPA and PDPC materials require a data-protection compliance workstream. Twilio's published Tanzania SMS guidelines indicate sender-ID registration constraints and no two-way SMS support on that route. All provider offers remain candidates pending contract, region, cost, support, security and legal diligence.

## 30. Product catalogue, SKU and pricing framework

Companion register: [Product Catalogue, SKU & Pricing Framework](PRODUCT_CATALOGUE_SKU_PRICING_FRAMEWORK.md).

The catalogue hierarchy, versioned SKU fields, metering schema, billing models and price governance are specified. Candidate MVP packages are hypotheses, not an approved launch catalogue. No public prices or margins are approved. Pricing must account for provider costs, FX, tax, support, infrastructure, refunds, fraud, partner share and operational overhead. A quote must preserve a versioned price snapshot.

## 31. Architecture, API, event and data contracts

Companion register: [Architecture, API, Event & Data Contracts](ARCHITECTURE_API_EVENT_DATA_CONTRACTS.md).

A modular-monolith baseline, bounded contexts, API conventions, event envelope, data governance and candidate state machines are documented. These are design proposals pending formal Architecture phase approval. Order, invoice, payment attempt, control number, subscription, entitlement, usage and settlement remain distinct aggregates. Upstream timeouts create UNKNOWN/reconciliation states, not assumed failures.

## 32. Color, typography and UX validation

Companion register: [Color, Typography & UX Validation](COLOR_TYPOGRAPHY_UX_VALIDATION.md).

A preliminary WCAG contrast calculation found several proposed light-theme text pairings pass; #14B8A6 against white is 2.49:1 and fails both normal and large-text thresholds. Use it only as a non-essential decorative accent on white until a valid pairing is specified. Full theme matrix, focus/border/chart checks, font licensing/specimen/performance and usability evidence remain outstanding. The prototype screen set and design approval checklist are mandatory.

**Section 29–32 status: PARTIAL.** These deliverables improve discovery maturity but do not constitute legal advice, provider approval, final pricing, production API implementation, completed UX research or implementation authorization.


---

## 33. Comprehensive discovery addendum and traceability baseline

The additive [Comprehensive Discovery Addendum](COMPREHENSIVE_DISCOVERY_ADDENDUM.md) extends, and does not replace, any previous Blueprint section or companion document. It must be read together with Sections 1–32 and all linked documents.

### 33.1 Shared platform requirement IDs

The addendum establishes PLT-001–PLT-024 for shared platform requirements, including the four platform surfaces, catalogue/SKU separation, tenant and resource ownership, delivery-model transparency, provider abstraction, independent financial and fulfilment lifecycles, idempotency, UNKNOWN/reconciliation, versioned pricing, metering provenance, Tanzania localization, privacy governance, secrets, staff approvals, notifications, support/incident linking, WCAG 2.2 AA, global design system, publication evidence, recovery states, data lifecycle, health separation, audit and release rollback.

### 33.2 All-category traceability

CAT-01–CAT-22 establish stable parent IDs for every existing category. Child requirements must be assigned using the documented functional, non-functional, operations, security, commercial/legal and acceptance ID conventions. Each child must trace to origin, actor, product/SKU, workflow, UI, API/event, entity, permission, provider/region, data governance, security, observability, tests, acceptance evidence, owner, status and change history.

These IDs add traceability; they do not change the category definitions or reduce the long-term catalogue.

### 33.3 Workflows, state machines and data contracts

The addendum provides independent candidate lifecycles for order, provisioning, payment attempt, control number, invoice, subscription, entitlement, usage, settlement, provider resource and support incident; cross-category workflows WF-01–WF-18; transition invariants; shared API/event conventions; and a logical entity inventory. These are proposed design baselines pending domain review and Phase 04 approval. In particular, a control number being issued is not evidence of payment, entitlement is not a payment record, and upstream timeout must not be treated as definite failure.

### 33.4 Provider evidence and Tanzania gates

Provider evidence maturity is classified E0–E5, from unresearched through public documentation, technical validation, commercial validation, legal validation and operational approval. Candidate providers remain unapproved until evidence is recorded. The Tanzania-specific gates cover .tz registrar/partner eligibility, payment-system legal classification, PDPA/PDPC duties, authorized cybersecurity testing, communications sender identity and consent, tax/e-invoicing advice, and consumer/commercial terms. This is not legal advice or proof of provider authorization.

### 33.5 UX, MVP, test and risk baselines

The addendum adds shared navigation, screen IDs and acceptance expectations for public, customer, developer, operations and global settings/error states; evidence-based MVP scoring and decision records; 35 mandatory test scenario IDs; 26 initial risks; and 14 open decision IDs. These are discovery controls, not proof that prototypes, tests, risk treatments or MVP decisions have been completed.

### 33.6 Preservation and status

All prior requirements, 22 category definitions, proposals, decisions, limitations and unresolved items remain in force. The addendum is additive and versioned. Do not delete a requirement because it is not selected for MVP. Do not mark work DONE without inspectable evidence.

**Status: PARTIAL / PROPOSED.** Parent IDs and discovery baselines are added; child-level traceability, provider E2–E5 evidence, legal classification, approved SKU/MVP decisions, final ERD/OpenAPI/AsyncAPI, prototypes, usability evidence, executable tests and formal phase approvals remain outstanding. Application implementation remains NOT STARTED and NOT AUTHORIZED.


---

## 33. Developer Free Domain & Preview Environment Program

The additive specification in `docs/DEVELOPER_FREE_DOMAIN_PROGRAM.md` records the user-requested free-domain capability for junior developers, students, freelancers and project builders. Preserve this as a first-class cross-category product spanning Domains/DNS (CAT-01), Hosting/Compute (CAT-02), Developer Tools/API (CAT-11), DevOps/Deployment (CAT-12), Cybersecurity (CAT-13), Observability (CAT-14) and Developer Hub/Business Applications as applicable. It defines free managed subdomains, DNS/TLS lifecycle, optional deployment targets, eligibility, abuse/takedown/appeal, tenant isolation, expiry/quarantine, API/events, cost controls, UX and acceptance tests.

**Important distinction:** free hostname/subdomain does not mean free registrable domain, hosting, compute, database, email, bandwidth or SLA. Example suffixes are illustrative only. Do not promise a suffix until TEKORA ownership/control and provider/registry terms are verified. Prefer a dedicated registrable domain for untrusted preview content to isolate it from account/staff origins; security review must approve the final trust boundary. Wildcard DNS must be paired with an active-hostname allowlist and must not route arbitrary unallocated names.

Proposed traceability additions: PLT-025; CAT-01-FN-001; CAT-01-SEC-001; CAT-02-FN-001; CAT-11-FN-001; CAT-12-FN-001; CAT-13-SEC-001; CAT-14-OPS-001; CAT-18-COM-001. These are PROPOSED and require child decomposition, cost/provider/legal validation, MVP scoring and approval. The full specification is mandatory reading before implementing this capability. No implementation or launch is claimed.


## Section 34 — OpenCode implementation environment and execution controls

TEKORA now maintains an implementation environment package for OpenCode. The package supplements rather than replaces this Blueprint, the 22-category specifications, the design system, provider due diligence, product catalogue, architecture contracts and Developer Free Domain specification.

Mandatory companion documents:
- `docs/ENGINEERING_ENVIRONMENT_AND_OPENCODE_RUNBOOK.md` — local development environment, secret boundaries, Git workflow, OpenCode workflow and readiness criteria.
- `docs/TECHNICAL_DECISION_REGISTER.md` — explicit proposed technology baseline and unresolved architecture/provider decisions.
- `docs/IMPLEMENTATION_EXECUTION_PLAYBOOK.md` — phase roadmap, work-package template, test matrix, Definition of Done and owner approval gates.

OpenCode project configuration is maintained in `opencode.json`; repeatable project commands are in `.opencode/commands/`. Root `AGENTS.md` remains the authoritative project rule file. OpenCode's default session mode is planning; implementation must be invoked only for a bounded, explicitly approved scope.

**Current verified baseline:** the recursive GitHub `main` tree snapshot used for this preparation contained documentation and OpenCode configuration only; no application source tree, package/build manifest, database migration, automated test suite or CI workflow was present. OpenCode must re-audit the live checkout before acting because this is a dated snapshot.

Technical stack options in the Decision Register are PROPOSED until the owner approves them. The existence of this section does not authorize application scaffolding, dependency installation, provider onboarding, domain registration, DNS changes, cloud spend, live payments, external customer communications or public launch.

All implementation remains phase-based. The first OpenCode task is a read-only Phase 00 repository audit. Phase reports belong in `docs/reports/`; README records actual repository state; this Blueprint records intended/approved product scope. No category or prior requirement may be removed as a shortcut.


## Section 35 — Mandatory platform-wide pricing, competitive positioning and freemium policy

Pricing and monetization are critical requirements for every one of the 22 service categories, not a later administrative task. The authoritative detailed framework is `docs/PRODUCT_CATALOGUE_SKU_PRICING_FRAMEWORK.md`, Section 9 and its subsections.

TEKORA must research comparable Tanzania/East Africa and international providers, normalize specifications/allowances/regions/terms, capture dated source evidence, obtain wholesale/provider costs, calculate fully loaded cost and category-level contribution margin, then approve a versioned retail price. The proposed 3–8% undercut applies only where economically viable; parity, premium, usage-based, prepaid, subscription or quote-based pricing may be better for other products. No blanket discount is permitted.

The catalogue must support category-appropriate Free Forever, Freemium, Trial, Promotional Credits, Sandbox, Paid, Pay-as-you-go and Quote models. Free tiers have measurable limits, abuse/cost controls and disclosed end-of-limit behavior. No universal free promise, surprise overage or silent paid trial conversion is allowed. Users can upgrade when they need more capacity/features/support; trial-to-paid requires explicit and valid consent.

Required capabilities include competitor benchmark registry, provider cost quotes, FX snapshots, versioned price books, immutable quote/invoice/subscription snapshots, margin simulation, promotions, free-tier entitlements, budgets/spend caps, pricing approvals, price-change notices and customer-facing disclosure. Separate provider pass-through, TEKORA fee, taxes, payment collection/payout fees and credits.

All 22 category charging dimensions and initial free/paid hypotheses are mapped in the pricing framework. Public benchmark research remains PARTIAL; no TEKORA final customer-facing price, margin, free quota, tax treatment or payment fee is approved until commercial, provider, finance and legal validation.


---

## Section 36 — All-22-category competitive pricing benchmark matrix

The companion [Competitive Pricing Benchmark Matrix](COMPETITOR_PRICING_BENCHMARK_MATRIX.md) adds a first-pass public competitor pricing and free-to-paid monetization analysis for all 22 categories. It maps chargeable SKUs/units, available Tanzania and international price anchors, provisional competitive positioning, free-entry paths, evidence grades, cost/margin methodology and unresolved commercial/legal/provider blockers. Read it together with Section 35 and the Product Catalogue/SKU/Pricing Framework; it is additive and does not replace prior scope.

The matrix preserves the conditional 3–8% undercut hypothesis only where a like-for-like comparison and approved unit economics support it. It does not establish TEKORA retail prices, supplier costs, reseller rights, regulatory eligibility, tax treatment or launch readiness. Quote-based categories remain quote-based until written cost and operational evidence is available.

**Status: PARTIAL / DISCOVERY.** The 22-category first-pass mapping is documented; SKU-by-SKU supplier quotes, normalized 3–5 competitor comparisons where available, tax/FX, margin-floor approval, free quotas and commercial authorization remain open.


## Section 37 — SKU-level competitive pricing analysis, Wave 01

The companion [SKU-Level Competitive Pricing Analysis, Wave 01](SKU_LEVEL_COMPETITIVE_PRICING_WAVE_01.md) expands Categories 01, 02 and 09 into detailed SKU comparisons, local competitor tiers, provisional TEKORA target ranges, free-entry rules and commercial validation gates. It is additive to Sections 35–36 and preserves all 22 categories in scope. No candidate price is approved until supplier quotes, full unit economics, tax/legal review and price-book approval are complete.


## Section 38 — SKU pricing analysis, Waves 02–04

[SKU-Level Competitive Pricing Analysis — Waves 02–04](SKU_LEVEL_COMPETITIVE_PRICING_WAVES_02_04.md) maps SKU families, billable units, monetization, bounded free-entry paths and evidence gates across Categories 03–22, completing the first SKU structure pass across all 22 categories when read with Wave 01. It does not establish approved prices, supplier costs, reseller permissions, regulatory status, tax treatment, margin floors or commercial launch readiness. Quote-based/blocked items must remain so until verified.

## Pricing research and implementation source of truth

The all-category pricing evidence and SKU definitions are maintained in `docs/MASTER_SKU_PRICING_CATALOGUE.md`, supported by Wave 01 (categories 01/02/09), Wave 02 (03–08), Wave 03 (10–22), and `docs/COMPETITOR_PRICING_BENCHMARK_MATRIX.md`. These documents are additive to this Blueprint and do not reduce the 22-category scope. Pricing remains provisional; no customer-facing price, margin, provider cost, control-number fee, supplier commitment or launch authorization is implied. OpenCode must read them before pricing-related implementation and preserve the approval, legal, supplier, security and operational gates.


## Section 39 — Phase 01 master service catalog and gap analysis

The owner authorized Phase 01 documentation and discovery on 10 December 2026 after reviewing the Phase 00 repository audit. The additive [Phase 01 Master Service Catalog & Gap Register](PHASE_01_MASTER_SERVICE_CATALOG_GAP_REGISTER.md) consolidates candidate families and SKU labels across CAT-01–CAT-22, maps the Section 26.0 specification contract, and records shared evidence gaps and dependencies.

**Phase 01 status: DONE** for the approved catalog and gap-analysis deliverable. **Product-discovery status remains PARTIAL**: per-SKU specification detail, demand evidence, provider E2–E5 validation, legal/commercial verification, pricing approval, measurable acceptance and MVP selection remain open and are mapped in the register. No application implementation or provider launch is authorized by Phase 01. Do not advance to Phase 02 without separate explicit owner approval.


## Section 40 — Phase 02 Requirements Engineering baseline

The proposed category-level requirements baseline is maintained in [`docs/requirements/PHASE_02_REQUIREMENTS_BASELINE.md`](requirements/PHASE_02_REQUIREMENTS_BASELINE.md). It decomposes the shared PLT requirements, all 22 CAT parent categories, WF-01–WF-18 workflows and the additive free developer hostname scope into stable child IDs, actors, flows, failure/recovery expectations, tenant/security/commercial invariants and candidate acceptance evidence.

The owner accepted the requirements baseline on 10 December 2026. Acceptance closes the Phase 02 baseline approval gate; it does not approve individual product requirements, MVP scope, candidate segments, SKU boundaries, providers, pricing, legal interpretations, technical stack, performance objectives, APIs or data schemas. Those remain PROPOSED or TBD pending their separate evidence and decisions.

**Phase 02 status: DONE** for the accepted Requirements Engineering baseline. SKU-specific contracts, detailed transition tables, API/event schemas, UX states, measurable runtime targets and external evidence remain open for later authorized work. Phase 03 UX research/design is now active under the user's instruction to continue. Application implementation remains NOT STARTED and NOT AUTHORIZED.


## Section 41 — Phase 03 UX research and design

Phase 03 research and design progress is recorded in [`docs/design/PHASE_03_UX_RESEARCH_DESIGN_BASELINE.md`](design/PHASE_03_UX_RESEARCH_DESIGN_BASELINE.md), with evidence in [`docs/reports/2026-12-10-PHASE-03-UX-RESEARCH-DESIGN.md`](reports/2026-12-10-PHASE-03-UX-RESEARCH-DESIGN.md). It records official public benchmark research for Stripe, Vercel, Cloudflare, DigitalOcean, Supabase, Twilio and Linear; the proposed four-surface information architecture; candidate role needs; core journeys; a screen acceptance inventory; candidate Light/Dark contrast calculations; inspected temporary font candidate files and subset payload evidence; two synthetic SVG concept sheets covering the 15 listed screens, a static mobile API reference and a self-contained HTML API-reference design prototype; a formative usability-study protocol in [`docs/design/PHASE_03_USABILITY_STUDY_PROTOCOL.md`](design/PHASE_03_USABILITY_STUDY_PROTOCOL.md); and partial observations from three consented developer-context participants in [`docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md`](reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md), [`docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md`](reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md) and [`docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md`](reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md). P-01 judged the latest static full-reference concept complete; P-02 and P-03 independently described the information needed before a first request. DEV-01 depicts endpoints, auth/scopes, parameters/headers, request/response examples, error codes, rate limits, version/guides and per-API mode support; this does not verify actual provider documentation coverage. All participants distinguished TEKORA-issued and underlying provider credentials and emphasized payment verification, UNKNOWN recovery, financial controls and service/operator/pricing transparency. The HTML prototype was structurally checked but not reviewed in a browser because the local-file URL was blocked; interactive behavior and 320px reflow remain unverified. CUS-01 setup remains partial; the customer role mapping for credential reveal, broader role/sample coverage and accessibility/theme/font/performance evidence remain open. These are discovery artifacts and do not claim an approved design or representative user study.

**Status: PARTIAL / PROPOSED.** Authenticated dashboard screens were not accessed; three asynchronous developer-context sessions provide incomplete and non-representative evidence, with CUS-01 setup still partial. Broader user-role coverage, screen-reader/keyboard and responsive/theme prototype review, the complete component/state contrast matrix, browser font shaping/fallback and application performance verification, and owner design approval remain open. Concept sheets use synthetic data, clearly marked as illustrative. Phase 04 was opened with these gaps carried forward by the owner's explicit 2026-12-10 authorization recorded below. No application implementation is authorized.

### Owner-authorized carry-forward to Phase 04 (2026-12-10)

The owner explicitly authorized opening Phase 04 while carrying the Phase 03 gaps above as tracked follow-up work. This instruction overrides the phase sequencing restriction only for beginning Phase 04 documentation/design; it does not change Phase 03's PARTIAL status, satisfy its UX/design exit criteria, or authorize implementation. The Phase 04 architecture and engineering design work is tracked in [the Phase 04 report](reports/2026-12-10-PHASE-04-TECHNICAL-ARCHITECTURE.md). Its topology, stack, contracts and deployment documents remain proposals until separately reviewed and approved.

## Section 42 — Phase 04 technical architecture and engineering design

Phase 04 design artifacts are recorded in [Platform Architecture](architecture/PHASE_04_PLATFORM_ARCHITECTURE.md), [Threat Model](architecture/PHASE_04_THREAT_MODEL.md), and [Deployment, Recovery & Cost Plan](architecture/PHASE_04_DEPLOYMENT_RECOVERY_COST.md), with status and evidence in [the Phase 04 report](reports/2026-12-10-PHASE-04-TECHNICAL-ARCHITECTURE.md).

**Phase 04 status: PARTIAL / PROPOSED.** The candidate modular-monolith context map, logical ERD, API/event boundaries, first-pass threat inventory, and deployment/recovery/cost evidence plan are documented. The owner has not approved the architecture or stack. Hosting/identity, provider/legal/privacy evidence, cost/capacity assumptions, service objectives and RPO/RTO remain pending or blocked. Phase 03 gaps remain active follow-ups. No application implementation, provider activation, infrastructure spend or production operation is authorized. Phase 05 cannot begin until the Phase 04 decisions and evidence are reviewed and the owner explicitly approves the next phase.
