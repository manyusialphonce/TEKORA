# Phase 03 — Formative Session 01 (Developer Context)

**Date:** 2026-12-10
**Status:** PARTIAL — one consented participant completed this chat session; protocol coverage is incomplete and the sample is not representative.
**Mode:** Moderated asynchronously in this chat against static SVG concept sheets. No recording, external system, live credential, provider account or real payment was used.
**Participant:** P-01, self-selected developer context. This anonymized code is used in this report; no identifying participant details are included.

## Consent and limits

The participant consented to one 15–20 minute formative session using synthetic scenarios and anonymous task notes. This is one participant, not representative research or market-segment validation. The concepts are static images, so clicks, task time, completion path, device behavior and actual interaction were not observable. Confidence rating, device, assistive technology and accessibility preferences were not collected. Do not infer any of these.

## Task observations

### Task 1 — Safe project setup and API documentation

**Outcome:** PARTIAL / not completed against the task acceptance criteria.

The task asked the participant to set up a project for safe API testing, identify the sandbox-only signal and locate API documentation. The participant said to “do for all not sandbox only,” and would search for the API documentation, expecting “the complete page.” When asked what “all” meant, the participant clarified: “dont work only for sandbox work for all possible.” They did not describe how they would choose a safe environment or verify that a project was sandbox-only.

**Observation:** The participant read the sandbox framing as potentially limiting product/API coverage. Search was expected to lead to the complete documentation page, not a fragment or sandbox-only documentation subset.

**Design follow-up / prototype change:** The DEV-01 concept now presents the full API reference structure (endpoints, auth/scopes, examples and response codes), says search opens the full reference, and lists sandbox/live modes and provider constraints per API. Live support remains conditional on verified provider capability and approval.

**Retest A with P-01:** The participant expected a complete API reference after selecting a search result and correctly read mode support as API-specific, including sandbox-only, both, or live access subject to approval. This matches the revised concept. The retest is one participant's interpretation, not general validation.

**Retest A2 with P-01:** After the full-page visual refinement, the participant reviewed the updated concept and said, “Looks complete.” This closes the participant's completeness concern for this static illustration. It does not establish provider-specific documentation completeness or general usability; those require actual API contracts and broader user evidence.

### Task 2 — Credential scope and revocation

**Outcome:** NOT COMPLETED against the displayed concept; interpretation mismatch surfaced.

The participant described a “dedicated least-privileged API token,” checking exact scope/permissions, revoking it in the provider dashboard, and verifying it was disabled and requests using it failed authentication. The participant clarified that they meant an underlying provider token, not a TEKORA-issued token. They expected the result to include an updated TEKORA API catalogue, verified changes and no unnecessary credential access.

**Observation:** The concept depicts a customer-facing sandbox credential with TEKORA reveal/revoke controls. The participant described a provider-held integration secret and provider-dashboard revocation. These are different credentials, actors and control planes. No provider token was exposed or used in the concept. The expected relationship between token revocation and API catalogue updates remains unclear.

**Design follow-up / prototype change:** The DEV-02 concept now labels the credential as TEKORA-issued, shows illustrative scopes, and says provider integration secrets are managed by authorized TEKORA operators. Never show provider secrets in a customer credential inspector. Further design work must explain provider-side revocation/verification and what catalog metadata changes when provider capability or access changes. The participant's expectation of an API catalogue update remains unclear.

**Retest B with P-01:** The participant correctly distinguished the customer token from the provider credential and identified reveal/copy, audit, revoke and sandbox status. The concept states reveal requires permission, is audited, and request history redacts secrets. The participant noted that the specific customer roles permitted to reveal it are unspecified. Define the organization/project role mapping under IAM and retest with other participants.

### Task 3 — Unknown provider outcome and safe recovery

**Outcome:** COMPLETED WITH NEUTRAL FOLLOW-UP.

The participant would check the provider dashboard/API logs, webhook delivery history and transaction status. After a neutral probe about retry safety, they said they would avoid retrying to prevent duplicates and check transaction status. They did not specify the exact provider evidence/state needed to establish that a retry is safe.

**Observation:** The participant identified relevant evidence sources and avoided an immediate retry while the outcome was unknown. Their mention of transaction status may refer to an upstream operation; it must not conflate payment transaction and provisioning state.

**Design follow-up:** Preserve distinct provider request, webhook, payment transaction and TEKORA fulfilment timelines. Explain that UNKNOWN requires reconciliation; describe the provider-confirmed outcome or idempotency evidence required before a retry. Retest without prompting on a broader sample.

### Task 4 — Payment/control-number understanding

**Outcome:** COMPLETED independently.

The participant explained that a control number is a payment reference, not proof of payment, and that PENDING means submitted/initiated but not confirmed successful. Before provisioning, they would verify that the reference maps to the correct customer/invoice/service; obtain provider or authoritative API confirmation; match transaction ID, amount, currency and reference; require a final provider-confirmed paid/success state; prevent duplicate provisioning; and record confirmation, timestamp, reference and decision in an audit trail. They explicitly rejected control numbers, screenshots and pending status as sufficient evidence. If payment remains pending, they would wait, recheck and notify the customer without activating service.

**Observation:** Strong comprehension of independent payment, control-number and fulfilment decisions in this task. The participant identified authorization evidence, matching, idempotency and audit needs without a follow-up. This is one self-reported task response, not proof of a functioning design or general user understanding.

### Task 5 — Operations finance exception

**Outcome:** COMPLETED independently.

For an unmatched settlement, the participant would verify the settlement reference/transaction ID, provider settlement report, amount/currency/date, associated customer or merchant account, success/reversal/duplicate/delay status, reconciliation logs and API responses. They would not manually mark paid/matched, alter amounts or balances, delete/overwrite records, trigger refunds/transfers/provisioning, or remove audit history. Before correcting an exception, they require official provider confirmation, a bank/settlement statement, matching references and amounts, reconciliation evidence, authorized finance/operations approval and an audit record of the decision. Their summary was “Verify first, preserve financial integrity, obtain approval, and only then make an auditable correction.”

**Observation:** Strong stated safeguards for this synthetic finance exception. This single response does not validate the screen or operational policy with finance users generally.

### Task 6 — Public service offer (PUB-02 / J-01)

**Outcome:** COMPLETED independently.

The participant would establish the actual operator, accountable service/support parties, scope, eligibility, requirements, geographic coverage, terms, implementation timeline, escalation path, security/privacy/data responsibilities and an authorized provider. They would treat any amount as indicative until the authorized operator confirms it as approved, and would not quote, invoice or collect payment from the displayed amount alone. Their next actions were to contact the operator through an official channel, request complete documentation, verify the amount and written pricing approval, confirm contractual responsibilities, and obtain authorization before proceeding.

**Observation:** The participant used the concept's unconfirmed operator and quote-required status appropriately and required verification before commercial commitment. This is one participant's stated response.

### Remaining tasks

**MISSING:** time/confidence measures, structured observation measures for every task, independent accessibility/device contexts, synthesis across a larger sample and broader retest. The CUS-01 setup task remained partial. No other participant sessions have been run.

### Session wrap-up

The participant identified API documentation completeness, credential scope/revocation, authoritative payment confirmation and evidence-based settlement correction as the main risks. They prioritized payment verification and credential security and requested clear status, explanation, confirmation and verification for each action. They expect a secure, transparent and navigable platform spanning all supported modes, subject to provider capability. These are design signals from P-01 only.

## Implications and evidence status

This session surfaced two high-value design risks: sandbox labeling can be read as an overall API/product limitation, and “API credential” can refer either to a customer credential or an underlying provider secret. The revised concepts addressed these issues for P-01 on retest and clarified audited, permission-gated reveal and request-history redaction; exact role mapping still needs definition. A static screen cannot validate responsive behavior, keyboard access, screen-reader semantics, theme changes or actual revocation. The findings are qualitative signals from P-01 only; they do not approve personas, product scope, provider capability or design.

**Phase 03 remains PARTIAL.** Recruit 4–7 additional consenting participants per the study protocol, capture time/confidence and accessibility/device context, synthesize findings into design revisions and retest. Product/design owner review and the documented responsive, accessibility, theme and typography verification remain open.

## Publication status

The initial attempt to publish participant-session observations was rejected because consent to anonymous notes did not authorize public release. The participant later explicitly authorized publication of the anonymized report on the public TEKORA GitHub repository. The report and related Phase 03 status files were then published through the authenticated GitHub API. Remote file blob hashes match the local versions. No other participant identities or data were included.
