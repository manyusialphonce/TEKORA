# TEKORA — Deployment & Rollback Runbook

**Date:** 23 December 2026  
**Status:** DRAFT — Pending production launch

## 1. Purpose

This runbook defines the procedure for deploying changes to production and rolling back if issues are detected.

## 2. Deployment strategy

TEKORA uses a controlled deployment process:

1. Code is developed and tested locally
2. Code is pushed to the `codex/phase-05-platform-foundation` branch
3. GitHub Actions CI runs web and API tests
4. If CI passes, code is deployed to staging
5. Staging is verified manually
6. Code is deployed to production
7. Production is monitored for issues

## 3. Pre-deployment checklist

- [ ] All CI tests pass (web and API)
- [ ] Code review completed
- [ ] Migration scripts reviewed (no destructive changes)
- [ ] Rollback plan documented
- [ ] Monitoring alerts configured
- [ ] On-call engineer available

## 4. Deployment procedure

### Step 1: Create release branch

```bash
git checkout codex/phase-05-platform-foundation
git pull origin codex/phase-05-platform-foundation
git checkout -b release/vX.Y.Z
```

### Step 2: Run full test suite

```bash
# Backend
cd apps/api
JAVA_HOME=/opt/pycharm-2026.3.0.2/jbr /tmp/opencode/tools/apache-maven-3.9.16/bin/mvn -B -ntp verify

# Frontend
cd apps/web
npm ci
npm run typecheck
npm run lint
npm run build
```

### Step 3: Deploy to staging

Deploy the release branch to the staging environment. Verify:
- Application starts without errors
- Database migrations apply cleanly
- Health endpoint returns 200
- Key API endpoints respond correctly

### Step 4: Deploy to production

After staging verification, deploy to production:
1. Enable maintenance mode (if required)
2. Deploy application code
3. Run database migrations
4. Disable maintenance mode
5. Verify health endpoint
6. Monitor for errors

## 5. Rollback procedure

### When to rollback

Rollback if any of the following occur:
- Application fails to start
- Database migration fails
- Health endpoint returns errors
- Critical API errors (>5% error rate)
- Data corruption detected

### Rollback steps

1. Identify the last known good deployment
2. Revert application code to previous version
3. Revert database if migration caused issues (use Flyway repair if needed)
4. Restart application
5. Verify health endpoint
6. Monitor for stability

### Rollback commands

```bash
# Revert application code
git checkout <previous-tag>
git push origin <previous-tag> --force

# Redeploy previous version
# (Deployment platform specific)
```

### Rollback decision matrix

| Issue | Rollback? | Notes |
|---|---|---|
| Application won't start | Yes | Immediate rollback |
| Database migration fails | Yes | Investigate before re-applying |
| Health endpoint errors | Yes | Immediate rollback |
| Critical API errors | Yes | If >5% error rate |
| Minor UI issues | No | Fix in next release |
| Performance degradation | Case-by-case | Monitor before deciding |

## 6. Database migration safety

### Before migration

- Backup production database
- Test migration on staging first
- Review migration SQL for destructive operations
- Ensure rollback plan exists

### During migration

- Monitor migration progress
- Watch for lock timeouts
- Verify row counts match expectations

### After migration

- Verify data integrity
- Check application functionality
- Monitor for errors

## 7. Monitoring during deployment

Monitor the following during and after deployment:
- Application health endpoint
- Error rates (should be <1%)
- Response times (should not increase >50%)
- Error logs (no new error types)
- Database connection pool usage

## 8. Communication

During deployment:
- Notify support team of deployment window
- Post status updates in team chat
- Notify customers if maintenance window is required

After deployment:
- Confirm successful deployment to stakeholders
- Document any issues encountered
- Update deployment documentation
