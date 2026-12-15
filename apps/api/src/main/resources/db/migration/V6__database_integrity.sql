-- Phase 06-R: Database Integrity Remediation (V6)
-- Resolves C-01: Missing organization foreign keys.
-- Resolves C-02: Missing SKU version foreign keys.
-- Resolves C-03: Dangling project_id reference.
--
-- Forward-only migration. V1–V5 migrations are NOT modified.
-- All constraints use ON DELETE RESTRICT to prevent orphaned records
-- unless otherwise noted.

-- ============================================================================
-- C-03: Create project table (architecturally justified per Phase 04 context map:
-- WORKSPACE ||--o{ PROJECT : contains)
-- ============================================================================

CREATE TABLE project (
    id             UUID PRIMARY KEY,
    organization_id UUID NOT NULL REFERENCES organization (id) ON DELETE CASCADE,
    name           VARCHAR(200) NOT NULL,
    slug           VARCHAR(80)  NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT project_slug_unique UNIQUE (slug)
);

CREATE INDEX project_organization_idx ON project (organization_id);

-- ============================================================================
-- C-01: Add organization foreign keys.
-- ============================================================================

ALTER TABLE quote
    ADD CONSTRAINT fk_quote_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE order_entity
    ADD CONSTRAINT fk_order_entity_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE resource
    ADD CONSTRAINT fk_resource_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

ALTER TABLE invoice
    ADD CONSTRAINT fk_invoice_organization
    FOREIGN KEY (organization_id) REFERENCES organization (id) ON DELETE RESTRICT;

-- ============================================================================
-- C-02: Add SKU version foreign keys.
-- ============================================================================

ALTER TABLE quote_line
    ADD CONSTRAINT fk_quote_line_sku_version
    FOREIGN KEY (sku_version_id) REFERENCES sku_version (id) ON DELETE RESTRICT;

ALTER TABLE order_line
    ADD CONSTRAINT fk_order_line_sku_version
    FOREIGN KEY (sku_version_id) REFERENCES sku_version (id) ON DELETE RESTRICT;

-- ============================================================================
-- C-03: Wire resource.project_id to the new project table.
-- ============================================================================

ALTER TABLE resource
    ADD CONSTRAINT fk_resource_project
    FOREIGN KEY (project_id) REFERENCES project (id) ON DELETE RESTRICT;

-- resource_project_idx was already created in V4__provisioning.sql. Reuse it;
-- creating the same index again causes PostgreSQL migration failure.

-- ============================================================================
-- Additional indexes for query performance on FK columns.
-- ============================================================================

CREATE INDEX IF NOT EXISTS quote_organization_id_idx ON quote (organization_id);
CREATE INDEX IF NOT EXISTS order_entity_organization_id_idx ON order_entity (organization_id);
CREATE INDEX IF NOT EXISTS resource_organization_id_idx ON resource (organization_id);
CREATE INDEX IF NOT EXISTS invoice_organization_id_idx ON invoice (organization_id);
