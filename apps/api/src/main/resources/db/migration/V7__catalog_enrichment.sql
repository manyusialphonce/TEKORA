-- Phase 07: Developer Hub — Catalog enrichment (V7)
-- Extend offer table with API/auth/sandbox metadata for developer hub discovery.
-- Forward-only migration. V1–V6 migrations are NOT modified.

ALTER TABLE offer
    ADD COLUMN auth_type VARCHAR(40),
    ADD COLUMN sandbox_support BOOLEAN NOT NULL DEFAULT false,
    ADD COLUMN api_version VARCHAR(20);

COMMENT ON COLUMN offer.auth_type IS 'Authentication type required (none, api_key, oauth2, bearer)';
COMMENT ON COLUMN offer.sandbox_support IS 'Whether a sandbox/test environment is available';
COMMENT ON COLUMN offer.api_version IS 'API version offered (e.g., v1, v2)';

-- Seed data is intentionally omitted from Flyway migrations to avoid
-- UUID generation portability issues between H2 (random_uuid()) and
-- PostgreSQL (gen_random_uuid() via pgcrypto). Category/seed data is
-- managed separately outside migration files.
