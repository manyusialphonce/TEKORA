-- Test schema for Phase 06 repository tests
-- Creates all tables needed by catalog, order, provisioning, and billing tests

-- V1: Foundation tables
CREATE TABLE IF NOT EXISTS organization (
    id         UUID PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    slug       VARCHAR(80)  NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT organization_slug_unique UNIQUE (slug)
);

CREATE TABLE IF NOT EXISTS organization_membership (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL REFERENCES organization (id) ON DELETE CASCADE,
    subject         VARCHAR(255) NOT NULL,
    role_code       VARCHAR(64)  NOT NULL,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT organization_membership_subject_unique UNIQUE (organization_id, subject)
);

CREATE INDEX IF NOT EXISTS organization_membership_organization_idx
    ON organization_membership (organization_id);

-- V2: Catalog tables
CREATE TABLE IF NOT EXISTS category (
    id         UUID PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    slug       VARCHAR(80)  NOT NULL,
    description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT category_slug_unique UNIQUE (slug)
);

CREATE TABLE IF NOT EXISTS product (
    id             UUID PRIMARY KEY,
    category_id    UUID NOT NULL REFERENCES category (id) ON DELETE RESTRICT,
    name           VARCHAR(200) NOT NULL,
    slug           VARCHAR(80)  NOT NULL,
    description    TEXT,
    delivery_model VARCHAR(40) NOT NULL,
    is_published   BOOLEAN NOT NULL DEFAULT false,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT product_slug_unique UNIQUE (slug)
);

CREATE TABLE IF NOT EXISTS product_version (
    id             UUID PRIMARY KEY,
    product_id     UUID NOT NULL REFERENCES product (id) ON DELETE RESTRICT,
    version        VARCHAR(20) NOT NULL,
    description    TEXT,
    effective_from TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    effective_to   TIMESTAMP,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT product_version_product_version_unique UNIQUE (product_id, version)
);

CREATE TABLE IF NOT EXISTS offer (
    id               UUID PRIMARY KEY,
    product_version_id UUID NOT NULL REFERENCES product_version (id) ON DELETE RESTRICT,
    name             VARCHAR(200) NOT NULL,
    slug             VARCHAR(80)  NOT NULL,
    description      TEXT,
    pricing_unit     VARCHAR(40) NOT NULL,
    is_published     BOOLEAN NOT NULL DEFAULT false,
    auth_type        VARCHAR(40),
    sandbox_support  BOOLEAN NOT NULL DEFAULT false,
    api_version      VARCHAR(20),
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT offer_slug_unique UNIQUE (slug)
);

CREATE TABLE IF NOT EXISTS sku_version (
    id             UUID PRIMARY KEY,
    offer_id       UUID NOT NULL REFERENCES offer (id) ON DELETE RESTRICT,
    sku_id         VARCHAR(40) NOT NULL,
    version        VARCHAR(20) NOT NULL,
    chargeable_unit VARCHAR(40) NOT NULL,
    free_entry     BOOLEAN NOT NULL DEFAULT false,
    hard_quota     VARCHAR(80),
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT sku_version_offer_sku_unique UNIQUE (offer_id, sku_id, version)
);

CREATE INDEX IF NOT EXISTS product_category_idx ON product (category_id);
CREATE INDEX IF NOT EXISTS product_version_product_idx ON product_version (product_id);
CREATE INDEX IF NOT EXISTS offer_product_version_idx ON offer (product_version_id);
CREATE INDEX IF NOT EXISTS sku_version_offer_idx ON sku_version (offer_id);

-- V3: Orders tables
CREATE TABLE IF NOT EXISTS quote (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    price_version_ref VARCHAR(80) NOT NULL,
    total_amount    VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'pending',
    expires_at      TIMESTAMP NOT NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS quote_line (
    id             UUID PRIMARY KEY,
    quote_id       UUID NOT NULL REFERENCES quote (id) ON DELETE CASCADE,
    sku_version_id UUID NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL,
    line_total     VARCHAR(32) NOT NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS order_entity (
    id              UUID PRIMARY KEY,
    quote_id        UUID NOT NULL REFERENCES quote (id) ON DELETE RESTRICT,
    organization_id UUID NOT NULL,
    status          VARCHAR(20) NOT NULL DEFAULT 'pending',
    total_amount    VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS order_line (
    id             UUID PRIMARY KEY,
    order_id       UUID NOT NULL REFERENCES order_entity (id) ON DELETE CASCADE,
    sku_version_id UUID NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL,
    line_total     VARCHAR(32) NOT NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS quote_organization_idx ON quote (organization_id);
CREATE INDEX IF NOT EXISTS quote_status_idx ON quote (status);
CREATE INDEX IF NOT EXISTS order_organization_idx ON order_entity (organization_id);
CREATE INDEX IF NOT EXISTS order_status_idx ON order_entity (status);
CREATE INDEX IF NOT EXISTS order_quote_idx ON order_entity (quote_id);

-- V4: Provisioning tables
CREATE TABLE IF NOT EXISTS resource (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    project_id      UUID NOT NULL,
    resource_type   VARCHAR(80) NOT NULL,
    provider_ref    VARCHAR(200),
    desired_state   VARCHAR(40) NOT NULL DEFAULT 'pending',
    observed_state  VARCHAR(40) NOT NULL DEFAULT 'pending',
    region          VARCHAR(40),
    config_json     TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS provisioning_operation (
    id               UUID PRIMARY KEY,
    resource_id      UUID NOT NULL REFERENCES resource (id) ON DELETE CASCADE,
    operation_type   VARCHAR(40) NOT NULL,
    status           VARCHAR(40) NOT NULL DEFAULT 'pending',
    correlation_id   VARCHAR(200) NOT NULL,
    idempotency_key  VARCHAR(200) NOT NULL,
    provider_request TEXT,
    provider_response TEXT,
    error_message    TEXT,
    created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at     TIMESTAMP,
    CONSTRAINT provisioning_operation_idempotency_unique UNIQUE (idempotency_key)
);

CREATE INDEX IF NOT EXISTS resource_organization_idx ON resource (organization_id);
CREATE INDEX IF NOT EXISTS resource_project_idx ON resource (project_id);
CREATE INDEX IF NOT EXISTS resource_desired_state_idx ON resource (desired_state);
CREATE INDEX IF NOT EXISTS resource_observed_state_idx ON resource (observed_state);
CREATE INDEX IF NOT EXISTS provisioning_operation_resource_idx ON provisioning_operation (resource_id);
CREATE INDEX IF NOT EXISTS provisioning_operation_status_idx ON provisioning_operation (status);

-- V5: Billing tables
CREATE TABLE IF NOT EXISTS invoice (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    invoice_number  VARCHAR(64) NOT NULL,
    total_amount    VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'issued',
    issued_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    due_date        TIMESTAMP,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT invoice_number_unique UNIQUE (invoice_number)
);

CREATE TABLE IF NOT EXISTS invoice_line (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE CASCADE,
    description    VARCHAR(200) NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL,
    line_total     VARCHAR(32) NOT NULL,
    price_version_ref VARCHAR(80),
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS credit_note (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE RESTRICT,
    amount         VARCHAR(32) NOT NULL,
    currency       CHAR(3) NOT NULL DEFAULT 'TZS',
    reason         VARCHAR(200) NOT NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS receivable (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE RESTRICT,
    amount_due     VARCHAR(32) NOT NULL,
    amount_paid    VARCHAR(32) NOT NULL DEFAULT '0',
    status         VARCHAR(20) NOT NULL DEFAULT 'open',
    updated_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT receivable_invoice_unique UNIQUE (invoice_id)
);

CREATE INDEX IF NOT EXISTS invoice_organization_idx ON invoice (organization_id);
CREATE INDEX IF NOT EXISTS invoice_status_idx ON invoice (status);
CREATE INDEX IF NOT EXISTS invoice_number_idx ON invoice (invoice_number);
CREATE INDEX IF NOT EXISTS invoice_line_invoice_idx ON invoice_line (invoice_id);
CREATE INDEX IF NOT EXISTS receivable_invoice_idx ON receivable (invoice_id);
CREATE INDEX IF NOT EXISTS receivable_status_idx ON receivable (status);

-- V6: Database Integrity Remediation
-- Project table (architecturally justified per Phase 04 context map:
-- WORKSPACE ||--o{ PROJECT : contains)
CREATE TABLE IF NOT EXISTS project (
    id             UUID PRIMARY KEY,
    organization_id UUID NOT NULL REFERENCES organization (id) ON DELETE CASCADE,
    name           VARCHAR(200) NOT NULL,
    slug           VARCHAR(80)  NOT NULL,
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT project_slug_unique UNIQUE (slug)
);

CREATE INDEX IF NOT EXISTS project_organization_idx ON project (organization_id);

-- C-01: Organization foreign keys
ALTER TABLE quote
    ADD CONSTRAINT IF NOT EXISTS fk_quote_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE order_entity
    ADD CONSTRAINT IF NOT EXISTS fk_order_entity_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE resource
    ADD CONSTRAINT IF NOT EXISTS fk_resource_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE invoice
    ADD CONSTRAINT IF NOT EXISTS fk_invoice_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

-- C-02: SKU version foreign keys
ALTER TABLE quote_line
    ADD CONSTRAINT IF NOT EXISTS fk_quote_line_sku_version
    FOREIGN KEY (sku_version_id) REFERENCES sku_version (id) ON DELETE RESTRICT;

ALTER TABLE order_line
    ADD CONSTRAINT IF NOT EXISTS fk_order_line_sku_version
    FOREIGN KEY (sku_version_id) REFERENCES sku_version (id) ON DELETE RESTRICT;

-- C-03: Resource project foreign key
ALTER TABLE resource
    ADD CONSTRAINT IF NOT EXISTS fk_resource_project
    FOREIGN KEY (project_id) REFERENCES project (id) ON DELETE RESTRICT;

-- Note: resource_project_idx already created at line 169 (V4 equivalent).
-- Note: quote_organization_idx already created at line 132 (V3 equivalent).
-- Note: order_organization_idx already created at line 134 (V3 equivalent).
-- Note: resource_organization_idx already created at line 168 (V4 equivalent).
-- Note: invoice_organization_idx already created at line 220 (V5 equivalent).
-- Duplicate index creation removed to match V6 and avoid redundancy.

-- V9: Internal Operations Platform tables
CREATE TABLE IF NOT EXISTS operation_queue (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    queue_type      VARCHAR(40) NOT NULL DEFAULT 'provisioning',
    priority        VARCHAR(20) NOT NULL DEFAULT 'medium',
    status          VARCHAR(20) NOT NULL DEFAULT 'pending',
    title           VARCHAR(200) NOT NULL,
    description     TEXT,
    resource_id     UUID,
    correlation_id  VARCHAR(200),
    assigned_to     VARCHAR(255),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at    TIMESTAMP,
    CONSTRAINT fk_queue_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS approval_request (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    requester_id    VARCHAR(255) NOT NULL,
    approver_id     VARCHAR(255),
    request_type    VARCHAR(40) NOT NULL,
    title           VARCHAR(200) NOT NULL,
    description     TEXT,
    status          VARCHAR(20) NOT NULL DEFAULT 'pending',
    decision_reason TEXT,
    decided_at      TIMESTAMP,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_approval_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS support_case (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    case_number     VARCHAR(64) NOT NULL,
    subject         VARCHAR(200) NOT NULL,
    description     TEXT,
    priority        VARCHAR(20) NOT NULL DEFAULT 'medium',
    status          VARCHAR(20) NOT NULL DEFAULT 'open',
    category        VARCHAR(40),
    assigned_to     VARCHAR(255),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    resolved_at     TIMESTAMP,
    CONSTRAINT fk_support_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT,
    CONSTRAINT support_case_number_unique UNIQUE (case_number)
);

CREATE TABLE IF NOT EXISTS provider_registry (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    provider_name   VARCHAR(200) NOT NULL,
    provider_type   VARCHAR(40) NOT NULL,
    status          VARCHAR(20) NOT NULL DEFAULT 'prospect',
    region          VARCHAR(40),
    contact_email   VARCHAR(255),
    notes           TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_provider_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS provider_capability (
    id              UUID PRIMARY KEY,
    provider_id     UUID NOT NULL,
    capability_name VARCHAR(100) NOT NULL,
    capability_type VARCHAR(40) NOT NULL,
    supported       BOOLEAN NOT NULL DEFAULT false,
    region          VARCHAR(40),
    notes           TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_capability_provider FOREIGN KEY (provider_id) REFERENCES provider_registry (id) ON DELETE CASCADE,
    CONSTRAINT capability_provider_name_unique UNIQUE (provider_id, capability_name)
);

CREATE TABLE IF NOT EXISTS operational_audit_log (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    actor_id        VARCHAR(255) NOT NULL,
    actor_role      VARCHAR(40),
    action          VARCHAR(100) NOT NULL,
    target_type     VARCHAR(40) NOT NULL,
    target_id       VARCHAR(200),
    details         TEXT,
    ip_address      VARCHAR(45),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_audit_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS finance_reconciliation (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    invoice_id      UUID,
    period_start    TIMESTAMP NOT NULL,
    period_end      TIMESTAMP NOT NULL,
    expected_amount VARCHAR(32) NOT NULL,
    actual_amount   VARCHAR(32) NOT NULL,
    difference      VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'open',
    notes           TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_reconciliation_organization FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT,
    CONSTRAINT fk_reconciliation_invoice FOREIGN KEY (invoice_id) REFERENCES invoice (id) ON DELETE SET NULL
);

CREATE INDEX IF NOT EXISTS operation_queue_organization_idx ON operation_queue (organization_id);
CREATE INDEX IF NOT EXISTS operation_queue_status_idx ON operation_queue (status);
CREATE INDEX IF NOT EXISTS approval_request_organization_idx ON approval_request (organization_id);
CREATE INDEX IF NOT EXISTS approval_request_status_idx ON approval_request (status);
CREATE INDEX IF NOT EXISTS support_case_organization_idx ON support_case (organization_id);
CREATE INDEX IF NOT EXISTS support_case_status_idx ON support_case (status);
CREATE INDEX IF NOT EXISTS provider_registry_organization_idx ON provider_registry (organization_id);
CREATE INDEX IF NOT EXISTS provider_capability_provider_idx ON provider_capability (provider_id);
CREATE INDEX IF NOT EXISTS operational_audit_log_organization_idx ON operational_audit_log (organization_id);
CREATE INDEX IF NOT EXISTS operational_audit_log_created_idx ON operational_audit_log (created_at);
CREATE INDEX IF NOT EXISTS finance_reconciliation_organization_idx ON finance_reconciliation (organization_id);
CREATE INDEX IF NOT EXISTS finance_reconciliation_status_idx ON finance_reconciliation (status);
