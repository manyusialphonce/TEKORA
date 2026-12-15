-- Phase 06: Provisioning idempotency scoping (V8)
-- Part 1: Scope provisioning idempotency key to resource_id so the same key
-- can be reused across different resources and operation types.
-- The V6 constraint on idempotency_key alone is too broad; it prevents
-- legitimate reuse of the same idempotency key on a different resource.

ALTER TABLE provisioning_operation
    DROP CONSTRAINT IF EXISTS provisioning_operation_idempotency_unique;

ALTER TABLE provisioning_operation
    ADD CONSTRAINT provisioning_operation_idempotency_unique
    UNIQUE (resource_id, idempotency_key);

-- Category seed data is intentionally omitted from Flyway migrations to avoid
-- UUID generation portability issues between H2 (random_uuid()) and
-- PostgreSQL (gen_random_uuid() via pgcrypto). Category/seed data is
-- managed separately outside migration files.
