# Phase 03 — Formative Usability Study Protocol

**Status:** PROPOSED protocol; three consented developer-context chat sessions are documented. P-02 and P-03 completed tasks 1–6, while P-01's CUS-01 setup task remains partial. The 4–7 additional-participant target, broader role coverage and contextual measures remain unmet.
**Purpose:** Find comprehension and workflow problems in the Phase 03 concepts. This is formative design research, not market-segment validation or a usability benchmark.

## Scope and safeguards

- Recruit 5–8 consenting participants across the candidate roles in the UX baseline: junior/new developer, technical lead, small-business/org admin, finance operator/payer, and service operator. A participant may represent more than one role; do not claim statistical representativeness.
- Explain the purpose, expected duration (45–60 minutes), note-taking, recording choice, withdrawal option, and intended use before consent. Recording is optional and requires separate consent. Do not collect passwords, payment details, customer records, provider credentials or unnecessary personal data.
- Use only synthetic organizations, resources, invoices, control numbers, events and credentials. No live payment, provider account, production access, or real provisioning.
- Ask about familiarity and context without treating self-description as validation of a market segment. Report anonymized role/context only; remove identifying details from notes.
- If a prototype interaction could cause a real external action, stop and explain the intended boundary. Do not invite the participant to use a real service.

## Session sequence and tasks

1. **Introduction and context (5 min):** consent; device, connectivity and assistive technology preferences; ask the participant to describe a recent comparable task without collecting sensitive details.
2. **PUB-02 / J-01 offer evaluation (8 min):** “You need help with a business service. Find an option that might fit. Tell me who would operate it, what information you still need, and whether the displayed amount is an approved price.” Use an offer marked quote-required with provider responsibility TBD.
3. **CUS-01 / J-02 sandbox setup (8 min):** “Set up a project for trying an API safely. Show me how you know it is sandbox-only and where you would find the documentation.”
4. **DEV-02 / J-02 credential safety (8 min):** “Find the sandbox credential, explain what its permissions allow, and show how you would revoke it. Do not reveal or copy the placeholder secret.”
5. **CUS-03 / J-02 UNKNOWN recovery (8 min):** “A resource request has no confirmed provider outcome. What do you know, what action is safe now, and where would you look next?”
6. **J-03 payment/control-number comprehension (8 min):** “A control number exists and a payment is pending. Explain the states you see and what evidence would let you decide whether fulfilment can proceed.”
7. **OPS-02 / OPS-03 finance exception (8 min):** “Review an unmatched synthetic settlement item. Explain what you can verify, what you cannot change yet, and what evidence/approval is needed.”
8. **Wrap-up (5 min):** ask what was unclear, what felt risky, and what they expected to happen. Avoid leading language.

Counterbalance tasks 2–6 where feasible. The facilitator reads task wording verbatim, avoids coaching, and uses neutral prompts such as “What are you thinking?” or “What would you expect here?” If the participant asks what to do, say “What would you do if I were not here?” Record any help provided.

## Observation sheet (one per task)

| Field | Record |
|---|---|
| Participant code / role context | Anonymous code; broad candidate role(s) only |
| Task / concept version / viewport | Task ID, artifact version, device and viewport |
| Outcome | Completed independently / completed with help / not completed / stopped |
| Time | Start and finish; mark interruptions separately |
| Critical errors | Any interpretation or action that could expose a secret, duplicate provisioning/payment action, misstate operator/price, or bypass needed verification |
| State comprehension | Participant’s own explanation of actor/provider, sandbox/live, quote/approved price, payment/control-number/fulfilment state, and next safe action as applicable |
| Friction and language | Misread labels, backtracking, hesitation, unexpected terms, perceived missing information |
| Accessibility/context | Voluntary AT used, zoom, keyboard or touch barriers; do not infer disability |
| Confidence | Participant rating 1–5 after task, plus their reason; descriptive only |
| Facilitator help / quotation | Exact prompt/help and short anonymized paraphrase; avoid identifiable verbatim notes |

## Analysis and reporting

For each task report participant count, completion counts, help required, time range (only if enough observations), critical errors, state-comprehension themes, accessibility barriers and design changes. Keep raw notes access-limited and delete recordings/notes according to the approved retention plan; no retention period is approved by this protocol. Separate observation from interpretation. Do not aggregate a small sample into claims about the market or all users.

Treat any critical misunderstanding of payment verification, duplicate-safe retry, sandbox/live boundary, credential handling, operator responsibility or unapproved price as a blocking design issue to resolve and retest. Pause the session if consent is withdrawn, real data appears, a participant attempts a live action, or a prototype could reach an external system.

## Evidence status

P-01's partial coverage and P-02/P-03's completed six-task chat sessions are recorded in [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-01.md), [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-02.md) and [`../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md`](../reports/2026-12-10-PHASE-03-FORMATIVE-SESSION-03.md). CUS-01, 4–7 additional participants, broader role coverage, complete synthesis, and responsive/accessibility/theme retesting remain **MISSING**. The protocol authorizes no participant outreach on the user's behalf; the product/design owner arranges participants and each participant separately consents to session notes and any public release.
