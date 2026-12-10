# Phase 03 — Formative Session 02 (Developer Context)

**Date:** 2026-12-10
**Status:** PARTIAL — one consented participant completed the chat tasks; protocol context and broader sample requirements remain incomplete.
**Mode:** Asynchronous chat review of synthetic static SVG concepts. No recording, provider account, live credential or real payment was used.
**Participant:** P-02, developer context. Notes are anonymized. Consent was given for the session and anonymous notes; public release has not been authorized.

## Consent and limits

P-02 consented to a 15–20 minute session using synthetic scenarios and anonymous notes, with no recording or real credentials/payments. Tasks were answered asynchronously in chat. Task timing was not measured. P-02 reported confidence 4/5. Device, browser and assistive-technology context were not specified. Do not infer them.

## Task observations

### Task 1 — Prepare to integrate the Service Status API (DEV-01)

**Outcome:** COMPLETED independently.

Before a first request, P-02 would search for Service Status API v1, open the complete reference and review its overview, endpoints and methods, auth/scopes, modes/environment URLs, request example, parameters/headers, response, error codes, rate limits, version and provider approval. They would start in Sandbox if available, configure credentials securely, and only then send a test request. They would not proceed until endpoint, permissions and environment were confirmed.

**Observation:** The participant named the page information needed to form and troubleshoot an authenticated request. They treated mode support as API-specific and did not assume every API supports Live. This is a single static-concept response, not proof of documentation coverage for real APIs.

### Task 2 — Identify credential ownership and controls (DEV-02)

**Outcome:** COMPLETED independently.

P-02 identified the displayed secret as a masked TEKORA-issued Sandbox token with illustrative `service.read` and `webhook.test` scopes. TEKORA issues and owns the customer token. Reveal/copy temporarily exposes it and should be audited; revoke invalidates that TEKORA credential. Underlying provider credentials belong in a restricted operator-side integration/secrets area, separate from the customer token. P-02 noted the concept does not name the exact customer roles permitted to reveal a token.

**Observation:** The distinction between customer-facing TEKORA tokens and provider-held credentials was understood. The permission check and audit cue were recognized; role-to-permission mapping still needs definition under IAM.

### Task 3 — Resolve an UNKNOWN provider outcome

**Outcome:** COMPLETED independently.

P-02 would treat a timeout as unresolved, inspect the original request/transaction record and references, then check the provider dashboard, status API or reconciliation evidence. They would avoid blind retries, assuming timeout means failure, creating a second transaction, editing/deleting records, or provisioning/releasing funds while the outcome is uncertain. A retry requires provider evidence the original operation failed or was not processed, a status lookup with no successful or pending transaction, matched IDs/references, and documented idempotent retry safety.

**Observation:** The participant described a reconciliation path and duplicate-prevention criteria without a follow-up. They did not conflate timeout with failure.

### Task 4 — Interpret a control number and Pending payment

**Outcome:** COMPLETED independently.

P-02 described a control number as an invoice/payment reference, not proof of payment. Pending means final provider success is unconfirmed. Before provisioning, require provider-confirmed final success, matching transaction ID and invoice/reference, amount/currency/customer, no duplicate/reversal/pending condition, and a recorded audit result. While pending, leave the service unprovisioned, recheck provider status and notify the customer; a screenshot or control number alone is insufficient.

### Task 5 — Investigate an unmatched settlement

**Outcome:** COMPLETED independently.

P-02 would compare provider settlement reports with TEKORA transactions and reconciliation logs; match IDs, references, invoice/control numbers, amounts, currency, dates and customer/merchant details; and check pending, delayed, reversed, duplicate or already-settled states. They would not force a match, edit amounts/balances/references, delete records, trigger refunds/transfers/provisioning, or remove audit history. Correction requires authoritative provider evidence, an explanation and proposed correction, authorized finance/operations approval and an audit trail preserving original state and reason.

### Task 6 — Evaluate a public service offer

**Outcome:** COMPLETED independently.

P-02 would identify the operating provider, accountable technical/operations owner, payment provider and support/maintenance party, without assuming TEKORA operates the offer. They requested scope, eligibility, geography, delivery timeline, price/taxes/fees, terms, cancellation/refunds, support/escalation and data/security responsibilities. A displayed amount is indicative until the authorized operator confirms price, currency, fees and terms in writing. Next steps are to contact the official operator, obtain full service terms and accountability, confirm price and payment/support arrangements, and proceed only after authorization.

### Session wrap-up

P-02 rated confidence **4/5** and said actual implementation testing would be needed for full confidence. Highest risks were complete API documentation, token ownership and permissions, payment proof, UNKNOWN recovery, settlement correction and service/operator/pricing transparency. They prioritized payment and transaction safety, clear state distinctions, verification evidence, safe retry guidance and explicit credential controls. Device and assistive-technology context were not specified.

## Implications and evidence status

P-02's responses reinforce P-01's findings about API documentation completeness, per-API mode support, credential ownership separation, authoritative payment verification, UNKNOWN reconciliation, financial approvals and offer transparency. P-02 recognized the permission/revocation boundary but could not identify the specific reveal-eligible customer roles because the concept does not specify that mapping. The latest DEV-01 concept was judged complete by P-01; P-02 independently described the information needed before a first request.

This adds one developer participant, bringing the completed chat sample to two participants. It does not satisfy the protocol target of 4–7 additional participants and is not representative. Neither task time nor device/browser context was measured. The static concepts do not validate interactive behavior, responsive layouts, accessibility, actual provider documentation, token revocation or transaction behavior.

**Phase 03 remains PARTIAL.** Continue with the available additional developer participants, complete CUS-01 setup coverage, define credential role permissions, and perform the documented responsive, accessibility, theme and font-performance reviews before recommending phase closure. P-02 explicitly authorized public release of this anonymized report; it was published on the TEKORA Phase 03 branch.
