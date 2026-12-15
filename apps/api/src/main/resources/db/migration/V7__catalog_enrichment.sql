-- Phase 07: Developer Hub — Catalog enrichment (V7)
-- Extend offer table with API/auth/sandbox metadata for developer hub discovery.
-- Forward-only migration. V1–V6 migrations are NOT modified.

CREATE EXTENSION IF NOT EXISTS pgcrypto;

ALTER TABLE offer
    ADD COLUMN auth_type VARCHAR(40),
    ADD COLUMN sandbox_support BOOLEAN NOT NULL DEFAULT false,
    ADD COLUMN api_version VARCHAR(20);

COMMENT ON COLUMN offer.auth_type IS 'Authentication type required (none, api_key, oauth2, bearer)';
COMMENT ON COLUMN offer.sandbox_support IS 'Whether a sandbox/test environment is available';
COMMENT ON COLUMN offer.api_version IS 'API version offered (e.g., v1, v2)';

-- Seed sample offers for developer hub discovery
INSERT INTO category (id, name, slug, description, created_at)
VALUES (gen_random_uuid(), 'Developer Tools & API Infrastructure', 'developer-tools', 'APIs, SDKs, developer tools and infrastructure', now());

INSERT INTO product (id, category_id, name, slug, description, delivery_model, is_published, created_at)
SELECT gen_random_uuid(), c.id, 'developer-tools-api', 'Developer Tools & API Infrastructure', 'integrated', true, now()
FROM category c WHERE slug = 'developer-tools';

INSERT INTO product_version (id, product_id, version, description, effective_from, created_at)
SELECT gen_random_uuid(), p.id, '1.0', 'First version', now(), now()
FROM product p WHERE slug = 'developer-tools-api';

INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at)
SELECT gen_random_uuid(), pv.id, 'TEKORA Catalog API', 'tekora-catalog-api', 'Read-only service catalog discovery with categories, products and offers', 'request/1k', true, 'none', true, 'v1', now()
FROM product_version pv JOIN product p ON pv.product_id = p.id WHERE p.slug = 'developer-tools-api';

INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at)
SELECT gen_random_uuid(), pv.id, 'TEKORA Orders API', 'tekora-orders-api', 'Order creation and quote snapshot management', 'request/1k', true, 'api_key', true, 'v1', now()
FROM product_version pv JOIN product p ON pv.product_id = p.id WHERE p.slug = 'developer-tools-api';

INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at)
SELECT gen_random_uuid(), pv.id, 'TEKORA Provisioning API', 'tekora-provisioning-api', 'Resource provisioning operation skeleton with UNKNOWN reconciliation', 'request/1k', true, 'api_key', true, 'v1', now()
FROM product_version pv JOIN product p ON pv.product_id = p.id WHERE p.slug = 'developer-tools-api';

INSERT INTO offer (id, product_version_id, name, slug, description, pricing_unit, is_published, auth_type, sandbox_support, api_version, created_at)
SELECT gen_random_uuid(), pv.id, 'TEKORA Billing API', 'tekora-billing-api', 'Invoice and credit note foundation with immutable line snapshots', 'request/1k', true, 'api_key', true, 'v1', now()
FROM product_version pv JOIN product p ON pv.product_id = p.id WHERE p.slug = 'developer-tools-api';
