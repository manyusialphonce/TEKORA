# TEKORA — Support Readiness Plan

**Date:** 23 December 2026  
**Status:** PARTIAL — Pending production launch authorization

## 1. Support model

Per DEC-010, support is business-hours email only with no contractual numeric SLA.

| Channel | Availability | Response Time | Escalation |
|---|---|---|---|
| Email | Business hours (TZ, Mon-Fri) | Best effort | Manager escalation |
| Web portal | 24/7 (self-service) | N/A | Email escalation |
| Phone | Not available | N/A | N/A |
| Chat | Not available | N/A | N/A |

## 2. Support tiers

| Tier | Responsibility | Escalation Path |
|---|---|---|
| Tier 1 | General inquiries, account access, basic troubleshooting | Tier 2 |
| Tier 2 | Technical issues, billing questions, integration support | Tier 3 |
| Tier 3 | Security incidents, data loss, provider outages | Management |

## 3. Support workflow

1. Customer submits support request via email or web portal
2. Support agent creates support case in system
3. Case is triaged and assigned to appropriate tier
4. Agent investigates and responds to customer
5. Case is resolved or escalated as needed
6. Case is closed with resolution notes

## 4. Support SLAs (target, not contractual)

| Priority | Definition | Target Response | Target Resolution |
|---|---|---|---|
| Critical | Service unavailable, data loss | 4 business hours | 1 business day |
| High | Major functionality impaired | 8 business hours | 2 business days |
| Medium | Minor functionality impaired | 1 business day | 3 business days |
| Low | Cosmetic issues, feature requests | 2 business days | 5 business days |

**Note:** These are targets, not contractual SLAs. No numeric SLA is authorized per DEC-010.

## 5. Escalation matrix

| Level | Role | Contact | Availability |
|---|---|---|---|
| Tier 1 | Support agent | support@tekora.io | Business hours |
| Tier 2 | Senior support engineer | support-eng@tekora.io | Business hours |
| Tier 3 | Engineering manager | eng-manager@tekora.io | On-call |
| Executive | CTO | cto@tekora.io | On-call for critical incidents |

## 6. Support documentation

| Document | Location | Status |
|---|---|---|
| User guide | docs/user-guide.md | Not created |
| FAQ | docs/faq.md | Not created |
| Troubleshooting | docs/troubleshooting.md | Not created |
| API reference | apps/web/app/docs/page.tsx | Implemented (Phase 07) |

## 7. Feedback collection

- Support cases tagged with category and priority
- Monthly review of support trends
- Customer satisfaction survey (optional, post-resolution)

## 8. Limitations

- No 24/7 support
- No phone support
- No chat support
- No guaranteed response times
- No guaranteed resolution times
- Support limited to platform functionality, not customer applications
