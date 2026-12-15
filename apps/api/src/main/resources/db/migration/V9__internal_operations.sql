-- Phase 08: Internal Operations Platform (V9)
-- Internal operations foundation: work queues, approvals, support, provider registry, audit, reconciliation.
-- All tables are tenant-scoped via organization_id. No live provider credentials or payment data stored.
-- Forward-only migration. V1–V8 migrations are NOT modified.

-- ============================================================================
-- Operation Queue — work items for internal operations team
-- ============================================================================
CREATE TABLE operation_queue (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    queue_type      VARCHAR(40) NOT NULL DEFAULT 'provisioning', -- provisioning/billing/support/general
    priority        VARCHAR(20) NOT NULL DEFAULT 'medium',       -- low/medium/high/critical
    status          VARCHAR(20) NOT NULL DEFAULT 'pending',      -- pending/in_progress/completed/failed/cancelled
    title           VARCHAR(200) NOT NULL,
    description     TEXT,
    resource_id     UUID,
    correlation_id  VARCHAR(200),
    assigned_to     VARCHAR(255),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    completed_at    TIMESTAMPTZ,
    CONSTRAINT fk_queue_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT,
    CONSTRAINT fk_queue_resource FOREIGN KEY (resource_id) REFERENCES resource (id) ON DELETE SET NULL
);

CREATE INDEX operation_queue_organization_idx ON operation_queue (organization_id);
CREATE INDEX operation_queue_status_idx ON operation_queue (status);
CREATE INDEX operation_queue_queue_type_idx ON operation_queue (queue_type);

-- ============================================================================
-- Approval Request — approval workflow for consequential operations
-- ============================================================================
CREATE TABLE approval_request (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    requester_id    VARCHAR(255) NOT NULL,
    approver_id     VARCHAR(255),
    request_type    VARCHAR(40) NOT NULL, -- provisioning/billing/support/provider/other
    title           VARCHAR(200) NOT NULL,
    description     TEXT,
    status          VARCHAR(20) NOT NULL DEFAULT 'pending', -- pending/approved/rejected/expired
    decision_reason TEXT,
    decided_at      TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_approval_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE INDEX approval_request_organization_idx ON approval_request (organization_id);
CREATE INDEX approval_request_status_idx ON approval_request (status);
CREATE INDEX approval_request_request_type_idx ON approval_request (request_type);

-- ============================================================================
-- Support Case — customer support tickets and cases
-- ============================================================================
CREATE TABLE support_case (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    case_number     VARCHAR(64) NOT NULL,
    subject         VARCHAR(200) NOT NULL,
    description     TEXT,
    priority        VARCHAR(20) NOT NULL DEFAULT 'medium', -- low/medium/high/critical
    status          VARCHAR(20) NOT NULL DEFAULT 'open',   -- open/in_progress/resolved/closed/escalated
    category        VARCHAR(40),                           -- billing/technical/account/provider/other
    assigned_to     VARCHAR(255),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    resolved_at     TIMESTAMPTZ,
    CONSTRAINT fk_support_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT,
    CONSTRAINT support_case_number_unique UNIQUE (case_number)
);

CREATE INDEX support_case_organization_idx ON support_case (organization_id);
CREATE INDEX support_case_status_idx ON support_case (status);
CREATE INDEX support_case_number_idx ON support_case (case_number);

-- ============================================================================
-- Provider Registry — provider metadata (no credentials, no live integrations)
-- ============================================================================
CREATE TABLE provider_registry (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    provider_name   VARCHAR(200) NOT NULL,
    provider_type   VARCHAR(40) NOT NULL, -- domain/hosting/payment/email/sms/cloud/other
    status          VARCHAR(20) NOT NULL DEFAULT 'prospect', -- prospect/active/inactive/suspended
    region          VARCHAR(40),
    contact_email   VARCHAR(255),
    notes           TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_provider_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE INDEX provider_registry_organization_idx ON provider_registry (organization_id);
CREATE INDEX provider_registry_status_idx ON provider_registry (status);
CREATE INDEX provider_registry_type_idx ON provider_registry (provider_type);

-- ============================================================================
-- Provider Capability — capabilities offered by registered providers
-- ============================================================================
CREATE TABLE provider_capability (
    id              UUID PRIMARY KEY,
    provider_id     UUID NOT NULL,
    capability_name VARCHAR(100) NOT NULL,
    capability_type VARCHAR(40) NOT NULL, -- compute/storage/network/payment/identity/other
    supported       BOOLEAN NOT NULL DEFAULT false,
    region          VARCHAR(40),
    notes           TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_capability_provider FOREIGN KEY (provider_id) REFERENCES provider_registry (id) ON DELETE CASCADE,
    CONSTRAINT capability_provider_name_unique UNIQUE (provider_id, capability_name)
);

CREATE INDEX provider_capability_provider_idx ON provider_capability (provider_id);
CREATE INDEX provider_capability_type_idx ON provider_capability (capability_type);

-- ============================================================================
-- Operational Audit Log — append-only audit records for internal operations
-- ============================================================================
CREATE TABLE operational_audit_log (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    actor_id        VARCHAR(255) NOT NULL,
    actor_role      VARCHAR(40),
    action          VARCHAR(100) NOT NULL,
    target_type     VARCHAR(40) NOT NULL, -- queue/approval/support/provider/reconciliation/other
    target_id       VARCHAR(200),
    details         TEXT,
    ip_address      VARCHAR(45),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_audit_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE INDEX operational_audit_log_organization_idx ON operational_audit_log (organization_id);
CREATE INDEX operational_audit_log_action_idx ON operational_audit_log (action);
CREATE INDEX operational_audit_log_created_idx ON operational_audit_log (created_at);

-- ============================================================================
-- Finance Reconciliation — reconciliation between billing and expected amounts
-- ============================================================================
CREATE TABLE finance_reconciliation (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    invoice_id      UUID,
    period_start    TIMESTAMPTZ NOT NULL,
    period_end      TIMESTAMPTZ NOT NULL,
    expected_amount VARCHAR(32) NOT NULL,
    actual_amount   VARCHAR(32) NOT NULL,
    difference      VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'open', -- open/resolved/under_review
    notes           TEXT,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_reconciliation_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT,
    CONSTRAINT fk_reconciliation_invoice FOREIGN KEY (invoice_id) REFERENCES invoice (id) ON DELETE SET NULL
);

CREATE INDEX finance_reconciliation_organization_idx ON finance_reconciliation (organization_id);
CREATE INDEX finance_reconciliation_status_idx ON finance_reconciliation (status);
CREATE INDEX finance_reconciliation_period_idx ON finance_reconciliation (period_start, period_end);
