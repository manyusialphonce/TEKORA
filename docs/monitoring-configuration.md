# TEKORA — Monitoring Configuration

**Date:** 23 December 2026  
**Status:** DRAFT — Pending production launch

## 1. Monitoring stack

| Component | Purpose | Status |
|---|---|---|
| Application metrics | Request counts, error rates, response times | Implemented (Phase 10) |
| Health checks | Application liveness/readiness | Implemented (Spring Boot actuator) |
| Error tracking | Application exceptions | Not implemented |
| Uptime monitoring | External service availability | Not implemented |
| Log aggregation | Centralized logging | Not implemented |

## 2. Health endpoints

| Endpoint | Purpose | Authentication |
|---|---|---|
| `/actuator/health` | Application liveness | Public |
| `/actuator/health/db` | Database connectivity | Public |
| `/api/v1/audit/logs` | Audit trail access | Public (DEC-TECH-014 pending) |

## 3. Metrics collected

| Metric | Type | Description |
|---|---|---|
| tekora.api.requests | Counter | API requests by endpoint and status |
| tekora.api.errors | Counter | API errors by endpoint |
| tekora.api.latency | Timer | API response times |

## 4. Alerting rules

| Alert | Condition | Severity | Notification |
|---|---|---|---|
| High error rate | >5% errors over 5 min | SEV-2 | Email to support |
| Application down | Health check fails for 2 min | SEV-1 | Email to CTO + eng manager |
| High response time | >2s average over 5 min | SEV-3 | Email to support |
| Database connection pool exhausted | >90% pool usage | SEV-2 | Email to eng manager |

## 5. Monitoring dashboard

| Panel | Metric | Frequency |
|---|---|---|
| Request rate | tekora.api.requests | 1 minute |
| Error rate | tekora.api.errors | 1 minute |
| Response time | tekora.api.latency | 1 minute |
| Active connections | DB pool usage | 1 minute |
| Error log count | Application logs | 5 minutes |

## 6. Log retention

| Log Type | Retention | Storage |
|---|---|---|
| Application logs | 30 days | Local file system |
| Audit logs | 1 year | Database (operational_audit_log) |
| Access logs | 7 days | Local file system |

## 7. Monitoring gaps

The following monitoring capabilities are NOT yet implemented:

- Distributed tracing
- Real user monitoring (RUM)
- Synthetic monitoring
- Log aggregation (ELK stack)
- Alert notification (PagerDuty, Slack, etc.)
- Custom dashboards (Grafana)

These will be implemented as part of production readiness before launch.
