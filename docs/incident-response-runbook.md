# TEKORA — Incident Response Runbook

**Date:** 23 December 2026  
**Status:** DRAFT — Pending production launch

## 1. Purpose

This runbook defines the procedure for responding to security incidents, service outages, and other operational emergencies.

## 2. Incident classification

| Severity | Definition | Examples | Response Time |
|---|---|---|---|
| SEV-1 | Critical service outage or data breach | Platform unavailable, data exposure | Immediate (24/7) |
| SEV-2 | Major functionality impaired | API errors, slow performance | 4 business hours |
| SEV-3 | Minor functionality impaired | Cosmetic issues, non-critical bugs | 1 business day |
| SEV-4 | Low impact | Documentation issues, feature requests | 2 business days |

## 3. Incident response process

### Step 1: Detection and reporting

Any employee, customer, or monitoring system can report an incident. Reports go to support@tekora.io.

### Step 2: Triage

The on-call engineer reviews the report and assigns severity:
- SEV-1: Immediate escalation to CTO and engineering manager
- SEV-2: Escalation to engineering manager
- SEV-3: Assignment to support engineer
- SEV-4: Assignment to support agent

### Step 3: Investigation

The assigned responder investigates the incident, identifies root cause, and determines impact.

### Step 4: Containment and mitigation

Actions to stop the incident from spreading and restore service:
- Isolate affected systems
- Roll back recent changes if applicable
- Apply temporary workarounds
- Restore from backups if data is corrupted

### Step 5: Communication

Status updates to affected customers:
- Initial acknowledgment within 1 business hour
- Status updates every 4 hours during active incident
- Resolution notification with root cause summary

### Step 6: Post-incident review

Within 5 business days of resolution:
- Document root cause
- Identify contributing factors
- Define preventive actions
- Assign owners and due dates for actions

## 4. Severity-specific procedures

### SEV-1: Critical outage or data breach

1. Immediately notify CTO and engineering manager
2. Convene incident response team
3. Take affected systems offline if data exposure is suspected
4. Preserve evidence for forensic analysis
5. Notify affected customers within 24 hours
6. Document all actions taken

### SEV-2: Major functionality impaired

1. Notify engineering manager
2. Investigate root cause
3. Implement fix or workaround
4. Deploy fix to production
5. Monitor for recurrence

### SEV-3: Minor functionality impaired

1. Assign to support engineer
2. Investigate and fix
3. Deploy fix in next release cycle
4. Notify affected customers

### SEV-4: Low impact

1. Log in issue tracker
2. Address in next sprint
3. No customer notification required

## 5. Contact information

| Role | Name | Contact | Availability |
|---|---|---|---|
| CTO | — | cto@tekora.io | 24/7 (on-call) |
| Engineering Manager | — | eng-manager@tekora.io | Business hours + on-call |
| Security Lead | — | security@tekora.io | Business hours |
| Support Lead | — | support@tekora.io | Business hours |

## 6. Incident documentation

All incidents must be documented in the operational audit log (apps/api/src/main/java/tz/tekora/api/operations/OperationalAuditLogRepository.java) with:
- Incident ID
- Severity
- Detection time
- Resolution time
- Root cause
- Actions taken
- Follow-up items
