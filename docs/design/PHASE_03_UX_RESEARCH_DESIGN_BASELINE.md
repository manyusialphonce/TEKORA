# TEKORA Phase 03 — UX Research & Design Baseline

**Phase:** 03 — UI/UX Research & Design
**Status:** PROPOSED / NEEDS VALIDATION — evidence-based baseline prepared; no product design is approved for implementation.
**Scope:** public research, information architecture, journeys, design-system direction and acceptance inventory.
**Research date:** 2026-12-10.

Four critical-flow concepts are rendered in [`prototypes/phase-03-core-flow-concepts.svg`](prototypes/phase-03-core-flow-concepts.svg), the rest of the screen inventory is covered in [`prototypes/phase-03-screen-inventory.svg`](prototypes/phase-03-screen-inventory.svg), and mobile/API-reference prototypes are in [`prototypes/phase-03-api-reference-mobile.svg`](prototypes/phase-03-api-reference-mobile.svg) and [`prototypes/phase-03-api-reference-interactive.html`](prototypes/phase-03-api-reference-interactive.html). All account, resource, payment, event and queue values in the concept sheets are explicitly synthetic illustrations; they are not real customer/provider data or live screenshots. The API catalogue and credential concepts were revised after P-01 feedback and retested with that participant; broader validation remains open. [`PHASE_03_USABILITY_STUDY_PROTOCOL.md`](PHASE_03_USABILITY_STUDY_PROTOCOL.md) contains the participant session plan and evidence sheet.

## 1. Purpose and boundaries

This baseline applies one coherent experience to the public marketplace, customer portal, developer hub and internal operations platform. It refines the accepted Phase 02 requirement baseline without choosing an MVP, approving customer segments, promising a provider capability, approving prices or starting application implementation. All proposed labels, flows, type, colors and screen structures remain open to user research and accessibility validation.

The repository's Phase 02 requirements and the following documents were reviewed before design work: `docs/DESIGN_SYSTEM_COLOR_TYPOGRAPHY_UX.md`, `docs/CATEGORY_DEEP_DIVE_22_SERVICES.md`, `docs/COLOR_TYPOGRAPHY_UX_VALIDATION.md`, `docs/COMPREHENSIVE_DISCOVERY_ADDENDUM.md`, `docs/requirements/PHASE_02_REQUIREMENTS_BASELINE.md`, `docs/DEVELOPER_FREE_DOMAIN_PROGRAM.md`, `docs/MASTER_PLATFORM_BLUEPRINT.md` §§24–27, `docs/PROVIDER_COUNTRY_INTEGRATION_DUE_DILIGENCE.md`, `docs/PRODUCT_CATALOGUE_SKU_PRICING_FRAMEWORK.md` and `docs/ARCHITECTURE_API_EVENT_DATA_CONTRACTS.md`.

## 2. Reference research log

Research used official public documentation and changelogs accessed on 2026-12-10. These sources describe current workflows and include public product screenshots/demos where noted. We did not sign into any product account; authenticated dashboard details, dynamic states and mobile screen behavior remain unverified unless the cited public source documents them.

| Reference | Observed public pattern | Adopt for TEKORA | Adapt or reject |
|---|---|---|---|
| Stripe Dashboard and Workbench ([Dashboard overview](https://support.stripe.com/topics/dashboard?locale=en-GB), [Workbench](https://docs.stripe.com/workbench), [Workbench walkthrough](https://www.youtube.com/watch?v=9m7H1ptNwpk)) | Account activity at a glance; payments/refunds/disputes/integration management; integration debugging groups overview, errors, shell and object inspector; payment product offers separate Express/Custom dashboard experiences. | Put evidence and current state at top; link an object to its event history and diagnostics; keep sandbox vs live unmistakable; compose task-specific finance and developer views. | Do not copy Stripe labels or assume financial-provider authority. TEKORA must separate payment, control-number, invoice, subscription, entitlement and settlement state. |
| Vercel dashboard ([navigation redesign](https://vercel.com/changelog/dashboard-navigation-redesign-rollout), [project model](https://vercel.com/docs/projects), [deployments](https://vercel.com/docs/deployments)) | Resizable/collapsible sidebar; consistent team/project tabs; project filter; deployment overview links settings, deployments, logs and usage; mobile bottom navigation is documented. | Persistent workspace/project context; resource overview that joins deploy/activity/health; preserve deep links and show preview/production environment in the page context. | Adapt mobile bottom navigation to a small number of user-pinned destinations; reject a one-project-per-app assumption because TEKORA has broader organizations and products. |
| Cloudflare dashboard ([accounts, zones and profiles](https://developers.cloudflare.com/fundamentals/concepts/accounts-and-zones/), [keyboard shortcuts](https://developers.cloudflare.com/changelog/post/2026-05-04-keyboard-shortcuts/), [account home](https://developers.cloudflare.com/changelog/post/2025-03-26-account-home-updates/)) | Distinct profile, account and zone contexts; context-aware product navigation; quick search, pinned pages, account/zone switching, keyboard navigation; account home surfaces starred domains and quick actions. | Make scope context explicit in a persistent switcher; keep global user settings out of organization/resource settings; support safe search and opt-in pinning. | Do not reproduce provider-specific zone taxonomy; never let context switching change tenant authorization silently. |
| DigitalOcean ([Projects features](https://docs.digitalocean.com/products/projects/details/features/), [create project](https://docs.digitalocean.com/products/projects/how-to/create/), [create Droplet](https://docs.digitalocean.com/products/droplets/how-to/create/)) | Projects organize resources across apps, clients or environments; project onboarding asks purpose/environment; resource creation reviews configuration and cost. Public docs distinguish project-based, related and independent resources. | Provide a readable resource map, purpose/environment context, grouped resources and a configuration summary with estimated costs and assumptions before ordering. | Adapt project grouping to TEKORA's org→project→environment/resource hierarchy. Do not show unverified provider cost as a quote or assume every resource belongs to one project. |
| Supabase ([organization/project navigation](https://supabase.com/changelog/33670-upcoming-breaking-change-to-dashboard-navigation), [settings placement](https://supabase.com/changelog/37655-dashboard-navigation-updates-project-settings)) | Organization is a distinct hub for billing/members while project views are scoped; separate organization/project sidebars; service-specific configuration moved to the service area while older links redirect. | Separate organization, project and personal settings; locate settings with the service they affect; maintain redirects/deep links after information-architecture changes. | Avoid letting historical routes produce duplicate or competing navigation; announce scope and preserve breadcrumbs when crossing contexts. |
| Twilio Console ([Messaging logs](https://www.twilio.com/docs/messaging/features/messaging-logs), [delivery troubleshooting](https://help.twilio.com/articles/55716144092827-How-do-I-troubleshoot-why-a-message-was-not-delivered)) | Filterable event table drills into an individual message detail page with status, ordered delivery steps, errors and request inspector; product status and provider-reported delivery are distinct. | Make each activity row open a traceable timeline with timestamps, event source, error meaning and next safe action; filter by time, status, provider and object ID. | Do not equate accepted/sent with delivered. Provider-specific event semantics and retention must remain visible. |
| Linear ([favorites](https://linear.app/docs/favorites), [display options](https://linear.app/docs/display-options), [issue navigation](https://linear.app/docs/creating-issues)) | Keyboard command menu, favorites, configurable list/board display, keyboard selection/actions and saved view preferences. | Offer optional keyboard shortcuts, focusable command search, pinned views and table density/filter preferences for expert users. | Never make shortcuts the only path; avoid dense issue-tracker patterns on customer financial/service workflows; keep preferences local/personal unless explicitly saved as team defaults. |

Pattern synthesis: the strongest common structure is explicit account/workspace context → project/resource context → focused object page → event/diagnostic history. TEKORA will apply this across product domains while preserving its own user language, provider boundaries, financial state separation and original visual identity.

## 3. Candidate roles and needs

These are design-research roles, not approved market segments. Validate task language, literacy, devices, connectivity and frequency with prospective users.

| Candidate role | Primary design need | High-risk misunderstanding to test |
|---|---|---|
| New or junior developer | Discover eligible tools, create a sandbox project, get a free hostname if approved, make a first safe request/deployment. | Free hostname is not free hosting; sandbox activity cannot affect live service. |
| Developer / technical lead | Manage environments, scoped credentials, deployments, logs, usage and webhooks efficiently. | A provider-observed state and TEKORA's own state can differ; a retry may duplicate work. |
| Small-business owner / org admin | Understand fit, responsible provider, prerequisites, price evidence, order state and support boundary. | Estimate is not final price; partner service responsibility can differ from TEKORA. |
| Finance operator / payer | Reconcile invoice, payment attempt, control-number lifecycle and settlement with evidence. | Control number issued or screenshot supplied does not prove paid/settled. |
| TEKORA service operator | Resolve provisioning, provider, support and payment exceptions with safe scoped actions and audit. | Unknown upstream outcome is not a failure; manual actions require role and evidence. |

## 4. Proposed information architecture

### Public marketplace

Home; Services (all 22 categories); category detail; product/offer detail; compare/configure; request quote/order; delivery model/provider responsibility; availability/region; pricing status and assumptions; requirements/prerequisites; docs/API/sandbox; service status; security/privacy/trust; support/contact; sign-in/onboarding.

Discovery pages must distinguish category, product, SKU and provider offer. Each published offer states actual operator/delivery model, evidence status, prerequisites, included/excluded items, support boundary, region, price status and next step. Do not display unapproved prices, coverage, legal claims or SLAs.

### Authenticated customer and developer workspace

Workspace shell: organization switcher, project/environment context, global search/command menu, activity/notification entry, help, profile and theme controls.

Organization: overview; members/roles; billing profile; orders/quotes/contracts; invoices/payments/control numbers/subscriptions; support/incidents; security/audit; organization settings.

Project: overview; products/resources; deployments/activity; usage/budgets; integrations/credentials/webhooks; docs/API/sandbox; support; project settings. Resource details own resource configuration, provider status, timeline, usage and safe actions. Service-specific settings live with that service; org/profile settings are not duplicated into resource pages.

Developer hub: API/service catalogue; quickstarts/reference/SDKs; projects/environments; sandbox credentials and simulators; request/event inspector; usage/limits; webhooks/delivery/replay; access request and live/sandbox boundary; changelog/deprecation/status.

### Internal operations

Role-scoped operations shell: assigned work/approvals; scoped customer/project/resource lookup; order and provisioning queue; provider capabilities/health; finance and control-number reconciliation; professional-services delivery; support/incidents/SLA evidence; security reviews/audit; catalog/SKU/price governance; capacity/cost/reliability.

Staff search is read-limited by default and every privileged view/action shows customer scope, reason, permissions and audit behavior. Internal navigation does not confer permission.

## 5. Core journey maps

### J-01 — Discover and order a service

1. Search/browse category and compare offers.
2. Inspect delivery model, operator, evidence state, region, prerequisites, exclusions, support and price status.
3. Configure a quote; show assumptions and unresolved provider-dependent items.
4. Review immutable quote/order summary, tax/fees only where validated, renewal/usage and explicit paid conversion.
5. Submit and show distinct order, payment/control-number and fulfilment timelines.
6. On pending or UNKNOWN, explain what is known, whether any retry is safe, and expected reconciliation/support path.

Acceptance: a participant can correctly identify operator, what is/isn't included, estimated vs approved charge, next state and safe support/retry action without relying on color.

### J-02 — Developer first success (sandbox/free hostname candidate)

1. Choose Developer Hub and see sandbox/live indicator on every relevant screen.
2. Create/select organization and project; clarify role and environment scope.
3. Find API/service docs and required permission/scopes.
4. Create a scoped sandbox credential; reveal once; copy with accessible confirmation; revoke/rotate later.
5. Make a sample request against deterministic simulation; inspect request, response, quota and errors.
6. Configure a webhook test target and inspect signed event/retry state.
7. If hostname program is approved, request an eligible subdomain; show DNS/TLS pending/verified, expiry and abuse/renewal rules. Hosting and paid resources remain separate choices.

Acceptance: user distinguishes simulation from live and hostname from hosting; can revoke credential and recover a failed request without exposing secrets.

### J-03 — Payment/control-number understanding

1. Select an order/invoice and see payment attempt plus separately issued control number.
2. Display payee, reference, amount/currency, issue/expiry, provider and instructions only after verification.
3. Show payment state as pending until authenticated provider evidence/query confirms it.
4. Show partial, unmatched, duplicate, expired, unknown and reversal states with distinct explanations.
5. Reconciliation links matching source event and audit trail; never offer a “mark paid” action without authorized dual-control policy.

Acceptance: user does not interpret an issued control number, pending callback, screenshot or claim as settlement; can identify expiry and support path.

### J-04 — Operations exception recovery

1. Filter assigned queue by age, severity, customer/resource, provider and state.
2. Open one case with TEKORA state, upstream/provider state, last verified time, correlation ID and event timeline.
3. Read impact, retry safety, idempotency, customer communication status and required permission/approval.
4. Perform safe read/reconcile or request approval; show before/after and audit event.
5. Confirm customer-visible status only after evidence; attach runbook/support follow-up.

Acceptance: operator can separate platform and provider health, avoid unsafe duplicate side effect, and leave an auditable outcome.

## 6. Screen acceptance inventory

| Screen ID | Primary purpose | Required states/evidence |
|---|---|---|
| PUB-01 | Marketplace home and 22-category browsing | Loading/empty/error; search/filter; category vs offer; verified vs preview/unavailable labels. |
| PUB-02 | Category/offer detail and comparison | Delivery/operator, region, inclusion/exclusion, requirements, price evidence/assumptions, provider limitations, accessible compare. |
| PUB-03 | Quote/order review | Editable summary, fee/tax provenance, immutable snapshot, consent and no silent paid conversion. |
| CUS-01 | Organization/project onboarding | No-org state, invite, role, project/environment context and recovery. |
| CUS-02 | Customer overview | Current verified health, pending work, usage/cost source, next safe actions; no fabricated metrics. |
| CUS-03 | Resource detail and provisioning timeline | TEKORA/provider health separation, pending/partial/UNKNOWN, retry safety, event timestamps and support route. |
| CUS-04 | Billing and Control Number centre | Quote/order/invoice/payment/control number/subscription/settlement separate; expiry, unmatched and reconciliation. |
| DEV-01 | Developer Hub/API catalogue and complete API reference | Search opens the full reference: overview, endpoints/methods, auth/scopes, parameters/headers, request/response examples, errors, rate limits, versions/guides, per-API sandbox/live support and provider approval limits. |
| DEV-02 | Credential/request inspector | Secret reveal once, revoke/rotate, redacted request history, deterministic sandbox. |
| DEV-03 | Webhook endpoint and delivery history | Signature guidance, retry schedule, delivery/UNKNOWN, safe replay controls and event source. |
| OPS-01 | Operations queues/approvals | Tenant scope, filters, aging, permissions, approval reason, no cross-tenant enumeration. |
| OPS-02 | Provider health/reconciliation detail | Capability/region, source and observed time, independent platform/provider health, retry/recovery. |
| OPS-03 | Finance exception and audit | Match evidence, duplicate/partial/unmatched/reversal, dual control and immutable history. |
| GLOB-01 | Search, notifications, help and profile | Keyboard and pointer access, theme/system, language/locale, timezone, focus return, privacy controls. |
| MOB-01 | Mobile navigation and critical flows | One-handed reach, no horizontal overflow, persistent context/state labels, responsive tables and dialogs. |

Every screen requires loading, empty, validation, permission-denied, pending, success, partial, UNKNOWN, provider-unavailable, recoverable/non-retryable error, destructive confirmation, focus-visible and disabled states as applicable. No color-only status; no success before authoritative confirmation.

## 7. Visual system and typography proposal

### Direction and component principles

Direction: premium technical editorial, calm and precise, human and locally legible. Use neutral surfaces, restrained blue for primary action, semantic color only for state, and small category accents. Avoid 22 separate category themes, excessive card nesting, neon gradients and decorative data visualizations. Prefer clear typography, readable resource tables, strong hierarchy, visible source/freshness and contextual next actions.

Use persistent context breadcrumbs/switchers; 4px spacing base; restrained 8–12px corners; readable 65–75ch long-form width; responsive table-to-card or horizontal-scroll decisions per data meaning; clear button hierarchy; labels outside fields; safe confirmation with impact/reversibility; no color-only state. Keyboard shortcuts are optional enhancements and documented in a command menu.

### Preliminary color-pair calculation

Computed using the WCAG 2.x relative-luminance contrast formula on 2026-12-10 for the existing proposed token colors. Thresholds: normal text 4.5:1, large text 3:1, essential UI boundary/focus graphic 3:1. Values are evidence about these specific pairs only; they are not full theme approval.

| Proposed foreground/token | On white | On #F7F8FC | Assessment |
|---|---:|---:|---|
| Brand primary #315EFB | 5.09:1 | 4.80:1 | Passes normal text numerically; still test state, hover and disabled pairs. |
| Brand deep #1736A8 | 9.86:1 | 9.29:1 | Passes normal text numerically. |
| Teal #14B8A6 | 2.49:1 | 2.35:1 | Fails normal and large text; retain only as non-text accent on these backgrounds. |
| Ink #101828 | 17.75:1 | 16.72:1 | Passes normal text numerically. |
| Secondary #475467 | 7.69:1 | 7.24:1 | Passes normal text numerically. |
| Muted #667085 | 4.97:1 | 4.69:1 | Passes normal text narrowly on canvas; verify opacity/compositing and small type. |
| Success #067647 | 5.69:1 | 5.36:1 | Passes normal text numerically; pair with a symbol/label. |
| Warning #B54708 | 5.43:1 | 5.11:1 | Passes normal text numerically; pair with a symbol/label. |
| Danger #B42318 | 6.57:1 | 6.19:1 | Passes normal text numerically; pair with a symbol/label. |
| Info #175CD3 | 5.99:1 | 5.64:1 | Passes normal text numerically; pair with a symbol/label. |
| Border #E4E7EC | 1.24:1 | — | Fails the 3:1 UI-component boundary target when needed to identify a control. |
| Focus #84ADFF | 2.23:1 | — | Fails the 3:1 focus-indicator contrast target on white. |

Rework semantic border and focus tokens to darker/multi-ring combinations and calculate contrast in each theme, adjacent state and component. Text contrast alone does not make a control accessible. Disabled controls still need discernible affordance and reason where user action is unavailable.

### Theme proposal

Support Light, Dark and System preference. Define semantic surfaces and foregrounds per theme; never mechanically invert. The following dark values are calculation candidates, not approved final tokens:

| Dark token | Candidate value | Use |
|---|---|---|
| Canvas | #101828 | Main app background |
| Surface | #1D2939 | Panels, menus, tables |
| Elevated surface | #344054 | Nested/emphasized panel only |
| Primary text | #F2F4F7 | Headings/body |
| Secondary text | #D0D5DD | Supporting body/UI |
| Muted text | #98A2B3 | Non-critical metadata |
| Border / control outline | #7F8B9C | Inputs and boundaries where needed |
| Link / focus | #84ADFF | Links and 2px keyboard-focus outline |
| Primary action fill | #315EFB with #FFFFFF text and #84ADFF outline | Main action button on dark surface |
| Teal accent | #5FE9D0 | Decorative accent only, never sole status cue |
| Success / warning / danger / info | #6CE9A6 / #FEDF89 / #FDA29B / #84CAFF | Semantic state text/icons with labels |

Candidate contrast calculations use the WCAG relative-luminance formula. Text ratios are `#F2F4F7` on canvas 16.11:1/surface 13.34:1; `#D0D5DD` 12.04:1/9.97:1; `#98A2B3` 6.89:1/5.71:1. Link/focus `#84ADFF` is 7.95:1 on canvas and 6.58:1 on surface. Semantic state colors are 7.57:1 or higher on the surface. The border `#7F8B9C` is 5.13:1 on canvas and 4.25:1 on surface. A primary action button uses a distinct outline because the fill alone is only 2.89:1 against the dark surface; the white label on blue is 5.09:1. Teal `#5FE9D0` is 11.88:1 on canvas and 9.84:1 on surface, but category/status meaning must still include text/icon labels.

Light controls should use `#667085` for borders where the boundary is needed (4.97:1 on white, 4.69:1 on canvas) and `#175CD3` for visible focus (5.99:1 on white, 5.64:1 on canvas); the earlier pale border/focus proposals fail when used as the only boundary. The exact production theme still needs pair review on real components, charts, hover/active/disabled states, forced colors and actual rendered surfaces. These calculations reduce the known candidate gaps but do not constitute the full WCAG audit.

### Typography proposal

Candidate role mapping after specimen review: Manrope variable for headings; Source Sans 3 variable for body/UI; IBM Plex Mono regular/semibold for code/identifiers/numeric columns. Official sources record the font software under SIL Open Font License 1.1: [Adobe Source Sans 3 license](https://github.com/adobe-fonts/source-sans/blob/release/LICENSE.md), [Manrope license](https://github.com/google/fonts/blob/main/ofl/manrope/OFL.txt) and [IBM Plex license](https://github.com/IBM/plex/blob/master/LICENSE.txt). The exact candidate source files and current Google Fonts WOFF2 assets were inspected from temporary copies on 2026-12-10; no font files were added to the repository.

| Candidate file/weight | Observed sample coverage | Temporary file size and web payload | Finding |
|---|---|---|---|
| Manrope variable, wght 200–800 | 678 codepoints in Google Fonts TTF; includes precomposed Western accented letters but the file cmap lacks U+0301/U+0303 combining marks. Google CSS serves other subset files containing some such marks. | Variable TTF 164,700 bytes; Latin WOFF2 24,532 bytes; Latin-ext WOFF2 15,160 bytes (39,692 bytes combined before compression/transfer protocol). | Distinctive, clear display face at weight 600. Must use a cross-font fallback for decomposed combining-mark sequences and evaluate subset loading. |
| Source Sans 3 variable, wght 200–900 | 1,615 codepoints; all sampled English/Swahili, Latin Extended, currency, combining marks, punctuation and code strings present. | Variable TTF 646,340 bytes; Latin WOFF2 28,872 bytes; Latin-ext WOFF2 60,088 bytes. | Strong candidate for body/UI and reliable fallback; test subset payload and table density in context. |
| IBM Plex Mono regular, plus semibold subset | 930 codepoints for regular; all sampled code/currency/punctuation and Latin Extended strings present. | Regular TTF 135,580 bytes; Latin WOFF2 14,648 bytes and Latin-ext 13,356 bytes. Semibold Latin WOFF2 15,588 bytes and Latin-ext 14,320 bytes. | Clear identifier/code role; fixed-width layout needs short previews and overflow behavior on mobile. |

WOFF2 subset file sizes above come from Google Fonts CSS responses using a modern browser user agent (weights requested: Manrope/Source Sans 3 400+600; IBM Plex Mono 400+600). The four common Latin font files total 83,640 bytes; loading the Latin Extended versions for all required weights raises this selected set to 186,564 bytes, before HTTP headers and stylesheet overhead. The exact font package, requested weights, unicode ranges, fallback behavior, cold-cache transfer and LCP/CLS are still not approved/measured. Manrope's missing combining-mark behavior in one source TTF is a test item, not a failure of its full subset CSS family.

The local temporary specimen was rendered from instantiated 400/600 TTF files. It showed a useful heading/body/code separation and legible sample text at the rendered desktop size. It is a specimen only: no narrow mobile/table test, browser shaping/fallback test, screen reader, or real application performance measurement occurred.

Specimen strings: “Huduma za TEKORA”; “Mabadiliko ya usajili”; “Namba ya malipo”; “Shughuli zilizokamilika”; “TZS 1,250,000.50”; “M-Pesa / Airtel Money”; “DNSSEC, IPv6, OAuth 2.0, webhook_id”; “Müller, José, Łukasz”; “@#$%&/()[]{}<>”. Evaluate glyphs/combining marks, line wrapping, clipping, numeral/tabular alignment, 12–16px readability, zoom to 200%, fallbacks, variable/static axis, exact license file, WOFF2 subsets and cold-load payload/LCP/CLS before choosing. Font evidence is currently NEEDS VERIFICATION.

## 8. Accessibility, responsive and usability acceptance

Target WCAG 2.2 AA; this is a design target, not a conformance claim. Validate all semantic text, interactive boundaries, focus indicators, charts, data/status colors and themes. All functionality must work by keyboard with visible logical focus; screen-reader names, landmarks, headings, validation summaries, async announcements, dialog focus, and error association must be specified. Reflow at 320 CSS px and 200% zoom; respect reduced motion and forced-colors; avoid horizontal scrolling except for data that needs two-dimensional comparison, with an accessible alternative. Use 44×44 CSS px touch targets where practical.

A static palette spot-check on the SVG sheet found text ratios of 16.27:1 for ink `#172033` on white, 5.88:1 for muted `#5B6577` on white, 6.21:1 for blue `#244AD6` on pale blue `#EEF2FF`, 6.96:1 for amber `#8D3C09` on pale amber `#FFF4E8`, 5.13:1 for green `#067647` on pale green `#EAF6EF`, 5.94:1 for red `#B42318` on pale red `#FFF0EF`, and 5.09:1 for white on primary blue `#315EFB`. The decorative/card strokes `#E1E5EC` and `#D5DAE4` against white measure 1.26:1 and 1.40:1. They must not be the only cue identifying an interactive control; production controls need a stronger boundary and visible focus treatment. This spot-check does not assess opacity, state adjacency, theme variants or conformance.

Three consented participants contributed partial asynchronous task observations, recorded in [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md), [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md) and [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md). All three were developer-context participants; this is not representative or broad role evidence. CUS-01 remains incomplete and timing/context measures are missing. The user-provided availability of 1–2 additional developers has been used. The protocol target of 4–7 additional participants remains unmet; recruit broader roles if available, use synthetic data and no real payment/provider account. Record task completion, critical errors, time-on-task, comprehension of delivery responsibility/price/state, confidence, device, assistive-tech barriers and anonymized observations. Do not claim segment approval.

## 9. Decisions, ownership and exit gaps

| Decision / evidence | Status | Next owner/action |
|---|---|---|
| Public benchmark patterns and adoption rationale | DONE for public-source review | Product design owner to challenge adaptations during prototype review. |
| Four-surface IA, candidate roles, journeys and screen inventory | PROPOSED | Product owner and representative users validate terms and priority. |
| Proposed text/status/border/focus pairs in §7 | PARTIAL | Candidate pair calculations performed for main Light and Dark surfaces; design/accessibility reviewer verifies real component adjacency, opacity, charts, states and forced colors. |
| Dark/system theme, 15 screen concepts, responsive states | PARTIAL | Two SVG sheets cover all 15 inventory screens and 4 critical flows; a separate static mobile API-reference view is rendered at 390px. A self-contained HTML API-reference prototype adds native anchors, disclosure, a theme selector and responsive CSS, but its browser behavior has not been reviewed. P-01 said the latest desktop full-reference layout “Looks complete”; P-02/P-03 independently described the information needed before a request. The credential concept states reveal requires credential permission, is audited, and request history redacts secrets; organization/project role mapping remains TBD. No interactive reflow or 320px/200% zoom review is complete. The browser refused the local `file:` URL; manually inspect the HTML artifact and verify it with the approved browser workflow. Define role mapping under IAM, validate with additional user roles, then review all screens at mobile/tablet/desktop and Light/Dark/System. |
| Fonts / glyphs / exact licenses / payload | PARTIAL | Exact candidate font files, license texts, sample cmap and WOFF2 subset sizes inspected in `/tmp`; decide whether Manrope's combining-mark subset fallback and 186,564-byte full role/subset package are acceptable, then verify in browser on actual screens and measure cold-load performance. |
| User usability evidence | PARTIAL | P-01, P-02 and P-03 completed asynchronous chat task sessions; all three are developer-context participants. P-02 and P-03 completed tasks 1–6; P-01's CUS-01 setup remains partial. Task timing and most device/AT context are missing. The owner-provided 1–2 additional developers have participated; the 4–7 additional-participant target and broader role coverage remain outstanding. Synthesize and retest after each design iteration. |
| Design baseline approval | PENDING | Owner accepts only after evidence gaps are resolved or explicitly scoped as approved follow-on work. |

Phase 03 remains open until the owner accepts the design baseline with truthful treatment of usability, visual, typography and accessibility gaps. Phase 04 architecture remains inactive until Phase 03 exit and separate owner authorization. Application implementation is not authorized.
