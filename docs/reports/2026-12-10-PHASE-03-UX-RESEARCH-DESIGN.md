# Phase 03 — UX Research & Design

**Date:** 2026-12-10
**Branch:** `codex/phase-03-ux-design`
**Status:** PARTIAL — public benchmark review, two synthetic concept sheets, candidate contrast calculations, font specimen evidence and a study protocol are prepared; one consented participant has contributed partial task observations, with the session and remaining evidence still open.
**Scope:** design research and documentation only; no application UI implementation.

## 1. Objective and acceptance criteria

Phase 03 requires honest UX research, role journeys, information architecture, coherent design tokens, deliberate typography, responsive/accessibility behavior, prototypes, and usability evidence. This pass prepares the research record, a four-surface IA, four critical journeys, a 15-screen acceptance inventory, two concept sheets covering that inventory, candidate light/dark contrast calculations, inspected font candidates and a study protocol.

The gate is not met: concepts were rendered only as desktop SVG artifacts, not reviewed as interactive prototypes at mobile/tablet/desktop or Light/Dark/System; authenticated reference consoles were not accessed; three developer-context participants contributed asynchronous task observations, but CUS-01 remains incomplete and role coverage is narrow; the complete component/state contrast matrix, browser font shaping/fallback and product performance verification, keyboard/screen-reader/forced-colors/reflow review, and owner approval are outstanding. These gaps are recorded as such rather than treated as done.

## 2. Baseline and plan

Work started from Phase 02 commit `2e19437` on `codex/phase-03-ux-design`. The Phase 00 untracked repository report was preserved. Reviewed the required global design specification, 22-category deep dive, UX validation, Comprehensive Discovery Addendum, accepted requirements baseline, free developer hostname scope, Blueprint, provider due diligence, SKU/pricing framework and architecture contracts.

The plan was to research Stripe, Vercel, Cloudflare, DigitalOcean, Supabase, Twilio and Linear through public official product documentation/changelogs, record observed patterns and limitations, map them into TEKORA IA and journeys, assess the proposed type/color direction, and leave unresolved tests and design decisions visible.

## 3. Research performed and evidence

Public vendor material was opened and reviewed on 2026-12-10. No authenticated vendor account was accessed. Evidence and adoption decisions are detailed in `docs/design/PHASE_03_UX_RESEARCH_DESIGN_BASELINE.md` §2.

- Vercel documents a resizable/collapsible sidebar, consistent team/project tabs, project filters and a mobile bottom bar ([navigation redesign](https://vercel.com/changelog/dashboard-navigation-redesign-rollout)); project pages link deployments, configuration and observability ([project docs](https://vercel.com/docs/projects)).
- Cloudflare documents profile/account/zone separation and context-based navigation ([accounts and zones](https://developers.cloudflare.com/fundamentals/concepts/accounts-and-zones/)); its 2026 changelog documents keyboard search, context switching, pinning and navigation shortcuts ([shortcuts](https://developers.cloudflare.com/changelog/post/2026-05-04-keyboard-shortcuts/)).
- DigitalOcean describes project purpose/environment and resource organization ([projects](https://docs.digitalocean.com/products/projects/details/features/)) and pre-order configuration/cost summaries ([Droplet creation](https://docs.digitalocean.com/products/droplets/how-to/create/)).
- Supabase documents distinct organization and project navigation, member/billing context, service setting placement and compatibility redirects ([organization/project navigation](https://supabase.com/changelog/33670-upcoming-breaking-change-to-dashboard-navigation), [service settings](https://supabase.com/changelog/37655-dashboard-navigation-updates-project-settings)).
- Twilio documents filterable message logs and a drill-down delivery timeline with errors and request inspector ([messaging logs](https://www.twilio.com/docs/messaging/features/messaging-logs)).
- Linear documents favorites, command-menu navigation and saved view preferences ([favorites](https://linear.app/docs/favorites), [display options](https://linear.app/docs/display-options), [issue actions](https://linear.app/docs/creating-issues)).
- Stripe describes its dashboard as the place for payments, refunds, disputes and integration monitoring ([dashboard](https://support.stripe.com/topics/dashboard?locale=en-GB)); Workbench groups API exploration, shell, event destinations and integration health ([Workbench](https://docs.stripe.com/workbench)).

The research supports design patterns, not TEKORA provider approval or business commitments. Product marketing pages and public docs do not establish actual customer-specific behavior, accessibility conformance or Tanzania eligibility.

## 4. Files changed

- `docs/design/PHASE_03_UX_RESEARCH_DESIGN_BASELINE.md` — source log, adopt/adapt/reject rationale, candidate roles, four-surface IA, four journeys, 15-screen matrix, preliminary color calculation, typography proposal and validation gates.
- `docs/design/prototypes/phase-03-core-flow-concepts.svg` — four low-fidelity concepts for marketplace discovery, workspace overview, pending payment/control number and operations UNKNOWN recovery. All sample data is explicitly synthetic and marked as such.
- `docs/design/prototypes/phase-03-screen-inventory.svg` — eleven additional low-fidelity concepts covering the rest of the 15-screen inventory: public home/quote, workspace setup/provisioning timeline, full API reference and clarified customer-token/provider-secret boundary, webhook history, operations queues/finance exception, preferences and mobile navigation. Synthetic sample content is marked as such.
- `docs/design/prototypes/phase-03-api-reference-mobile.svg` — static 390px mobile concept for the complete API reference, with provider-evidenced per-API modes and no assumption that Live is universally available.
- `docs/design/prototypes/phase-03-api-reference-interactive.html` — self-contained API-reference design prototype with responsive CSS, in-page navigation, native disclosures and Light/Dark/System selector; no external scripts or network calls.
- `docs/design/PHASE_03_USABILITY_STUDY_PROTOCOL.md` — consent, synthetic-data safeguards, task scripts, observation sheet, analysis guidance and stop conditions; three participant sessions are documented.
- `docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md` — anonymized, partial notes from one consented participant, including independent public-offer task and DEV-01/DEV-02 concept retests; static concept and sample limitations are explicit.
- `docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md` — anonymized, partial notes from a second consented developer participant; public release was authorized and session limitations are explicit.
- `docs/reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md` — anonymized, partial notes from a third consented developer participant; public release was authorized and session limitations are explicit.
- `docs/reports/2026-12-10-PHASE-03-UX-RESEARCH-DESIGN.md` — this report.
- `README.md` — current Phase 03 status.
- `docs/MASTER_PLATFORM_BLUEPRINT.md` — Phase 03 progress entry.

No app/module README applies. Phase 00 report remains untouched.

## 5. Technical effects and verification

- Runtime, app/API/database/provider/configuration effects: **none**.
- Automated product tests/build/lint/typecheck: **not run**; the audited baseline has no application source or test suite and this is design research.
- `convert -background white docs/design/prototypes/phase-03-core-flow-concepts.svg -resize 1600x1040 /tmp/tekora-phase03-concepts.png` — rendered and visually reviewed the four-flow sheet.
- `convert -background white docs/design/prototypes/phase-03-screen-inventory.svg -resize 1600x2040 /tmp/tekora-phase03-screen-inventory-v4.png` — exit code 0; XML parse succeeded and the opened complete API-reference view plus DEV-02 permission/redaction labels were visually reviewed. Both sheets are synthetic artifacts, not captured product screenshots.
- `convert -background white docs/design/prototypes/phase-03-api-reference-mobile.svg /tmp/tekora-api-reference-mobile.png` — exit code 0; XML parsed and the 390px static mobile reference was visually inspected. No 320px reflow, browser interaction, assistive-technology or device test was performed.
- Python `HTMLParser` structural scan — document language set, one `h1`, 17 internal anchors with no missing targets, no external scripts and no network calls detected. Browser preview was blocked because the CUA browser refused the local `file:` URL and only allows HTTP(S). No alternate route was attempted; interactive behavior, browser layout, keyboard use and theme switching remain **NEEDS VERIFICATION**.
- `python3` with `xml.etree.ElementTree` parsed both SVG files — exit code 0 for each.
- `fontTools` inspected temporary candidate TTF cmap tables, variable axes, specimen coverage and SHA-256; candidate sizes, license links and WOFF2 subset payload sizes are recorded in the UX baseline. A local specimen was rendered and visually reviewed at desktop size. These are candidate artifacts only; no fonts were packaged in the repository and no browser/product performance test was run.
- A local script calculated listed foreground/background WCAG relative-luminance ratios for candidate Light and Dark tokens and a spot-check of static SVG text/status pairs and card strokes. Text pairs exceed their applicable numeric threshold in the checked examples; pale `#E1E5EC`/`#D5DAE4` strokes are only 1.26:1/1.40:1 on white and cannot be the sole boundary for interactive controls. This is not the complete adjacency/component/state matrix or an accessibility conformance result.
- `git diff --check` — exit code 0 for the current worktree; no whitespace errors reported. A local commit could not be created because `.git` is read-only in this workspace.
- No screen-reader/keyboard session, performance measurement or real-device viewport review was completed. One static 390px mobile API reference was inspected; a self-contained HTML prototype was structurally checked but could not be opened in the browser because the local `file:` URL was blocked by browser policy. 320px reflow and 200% zoom remain unverified. Three participants completed asynchronous chat tasks, all in a developer context. CUS-01 setup remains partial; P-01's task 3 followed a neutral prompt, while P-01's tasks 4, 5 and PUB-02/J-01 and P-02/P-03's tasks 1–6 were completed independently. P-01 judged the opened full API-reference concept complete; P-02 and P-03 independently described information needed before a first request. This does not verify actual provider documentation coverage. DEV-02 communicates permission-gated, audited reveal and request-history redaction; the organization/project role mapping for reveal remains unspecified. See the published [session reports](2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md), [session 02 report](2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md), and [session 03 report](2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md); this sample is not representative or full protocol coverage.

## 6. Security, privacy, performance, accessibility and reliability

No application runtime code or provider integration was added. A standalone HTML design prototype contains local CSS/JavaScript only and makes no network calls. P-01, P-02 and P-03's anonymized session observations were documented and published after each participant explicitly authorized public release. No real credentials, customer records or payments were used. The proposed UX surfaces tenant/project/resource context, safe action/permission framing, provider-vs-platform health, secret redaction, financial lifecycle separation and explicit UNKNOWN states. Security/authz behavior still requires architecture and implementation evidence. The WCAG 2.2 AA target remains a target; the incomplete contrast, focus, theme and responsive matrices are not a conformance claim. Font payload, LCP/CLS, offline/slow-network behavior and recovery UX remain unmeasured.

## 7. Statuses, blockers and risks

- Public reference research: **DONE** for cited official public documentation/changelogs; authenticated console and full visual inspection are **NEEDS VERIFICATION**.
- Candidate roles, four-surface IA, journey maps and screen acceptance inventory: **PROPOSED**; user validation is **MISSING**.
- Light/Dark sample text/status/border/focus calculations: **PARTIAL**; failures are documented and candidate replacements calculated. Real token adjacency, non-text controls, all states, charts, opacity and forced-colors remain **NEEDS VERIFICATION**.
- Screen inventory visual concepts: **DONE** for desktop static SVG coverage of 15 listed screens across two sheets; responsive interactive prototypes, theme states and component behavior remain **NEEDS VERIFICATION**.
- Fonts: **PARTIAL** for exact temporary candidate font files, source license text, sampled glyph coverage, desktop specimen and WOFF2 subset sizes. Browser fallback/shaping, mobile/table usability, final pinned files and LCP/CLS remain **NEEDS VERIFICATION**.
- Usability protocol: **DONE** as a proposed research instrument. Participant evidence is **PARTIAL** (P-01, P-02 and P-03, three asynchronous developer-context sessions with incomplete protocol/context measures); broader role/sample coverage, CUS-01 completion, timed tasks, device/AT context, synthesis and retest are **MISSING**. The user-provided 1–2 additional developers have participated; the protocol's 4–7 additional-participant target and broader role coverage remain unmet.
- Design-owner approval: **PENDING**.
- Phase 03 exit gate: **PARTIAL**; Phase 04 remains inactive.

Residual risks include unvalidated role terminology, finance/control-number comprehension, insufficient mobile treatment for high-density operations, inaccessible token combinations, and assuming vendor-specific concepts map to TEKORA. Owners: product/design owner for research and design approval; accessibility reviewer for contrast/assistive review; engineering/design for font packaging and performance evidence.

## 8. Documentation and change-set review

The design baseline records all observed patterns with source URLs and explicitly marks authenticated workflow and empirical UX gaps. README and Blueprint record Phase 03 as PARTIAL and Phase 04 inactive until the design gate passes. No application implementation or launch is claimed.

**Local commits:** Phase 01 `91059fb`; Phase 02 `2e19437`; the latest local Phase 03 commit is `b9cb8be`. Changes after that commit remain in the local worktree because `.git` is read-only. Git transport also remains unavailable (DNS failure in the sandbox; HTTPS authentication unavailable in the elevated retry). Phase 03 documentation and concept changes were published as API-created commits on the same branch after explicit participant authorization for each public session report; fetched remote contents were compared with local files. Remote branches: [Phase 01](https://github.com/manyusialphonce/TEKORA/tree/codex/phase-01-catalog-gap-analysis), [Phase 02](https://github.com/manyusialphonce/TEKORA/tree/codex/phase-02-requirements), [Phase 03](https://github.com/manyusialphonce/TEKORA/tree/codex/phase-03-ux-design). Three developer-context participants are documented; the sample is not representative.

## 9. Exit-gate recommendation

**PARTIAL — do not advance to Phase 04 yet.** P-01 judged the latest full-reference concept complete; P-02 and P-03 independently listed the information needed before a first request. All three developer sessions reinforce payment, credential, recovery, finance and offer safeguards. CUS-01 remains partial; broader role/sample coverage, the role mapping for credential reveal, interactive responsive/theme prototypes, full accessibility review, in-browser font/performance verification and owner approval remain. Complete those inputs and update the evidence register before closing Phase 03.
