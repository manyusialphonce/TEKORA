# TEKORA — Disaster Recovery Plan

**Date:** 23 December 2026  
**Status:** DRAFT — Pending production launch

## 1. Purpose

This document defines procedures for recovering from catastrophic failures including data loss, infrastructure failure, and security incidents.

## 2. Recovery objectives

| Metric | Target | Notes |
|---|---|---|
| RPO (Recovery Point Objective) | 24 hours | Maximum acceptable data loss |
| RTO (Recovery Time Objective) | 4 hours | Maximum acceptable downtime |

**Note:** These are targets, not guaranteed SLAs. Actual recovery capabilities depend on infrastructure provider.

## 3. Backup strategy

| Component | Frequency | Method | Location |
|---|---|---|---|
| PostgreSQL database | Daily | pg_dump | Off-site storage |
| Application code | Per commit | Git repository | GitHub |
| Configuration | Per change | Git repository | GitHub |
| Uploaded files | Not applicable | N/A | No file upload feature |

## 4. Recovery procedures

### Scenario 1: Database corruption or data loss

1. Stop application
2. Restore database from latest backup
3. Verify data integrity
4. Restart application
5. Monitor for errors

### Scenario 2: Infrastructure failure (cloud provider outage)

1. Assess scope of outage
2. If provider cannot restore within RTO, consider migration to alternative provider
3. Restore database from backup to new infrastructure
4. Deploy application code
5. Update DNS if domain changes
6. Notify customers

### Scenario 3: Security incident (data breach)

1. Isolate affected systems
2. Preserve forensic evidence
3. Assess scope of data exposure
4. Notify affected customers within 24 hours
5. Restore from clean backup if data is corrupted
6. Rotate all credentials
7. Conduct post-incident review

## 5. Backup verification

Backups shall be tested monthly:
1. Restore backup to test environment
2. Verify data integrity
3. Verify application can connect
4. Document results

## 6. Recovery contact information

| Role | Contact | Availability |
|---|---|---|
| CTO | cto@tekora.io | 24/7 |
| Engineering Manager | eng-manager@tekora.io | Business hours + on-call |
| Database Admin | — | Business hours |

## 7. Documentation locations

| Document | Location |
|---|---|
| Incident response | docs/incident-response-runbook.md |
| Deployment/rollback | docs/deployment-rollback-runbook.md |
| Monitoring | docs/monitoring-configuration.md |
| Legal/provider approvals | docs/legal-provider-approvals.md |
| Support readiness | docs/support-readiness.md |
