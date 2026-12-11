-- Phase 05 platform foundation: tenant ownership primitives only.
-- No credentials, tokens, password hashes or personal profile data are stored here.
-- This is an initial schema, not an approved final tenant model.

CREATE TABLE organization (
    id         UUID PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    slug       VARCHAR(80)  NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT organization_slug_unique UNIQUE (slug)
);

-- Membership references an external identity subject (issuer + subject).
-- TEKORA does not store identity credentials in this table.
CREATE TABLE organization_membership (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL REFERENCES organization (id) ON DELETE CASCADE,
    subject         VARCHAR(255) NOT NULL,
    role_code       VARCHAR(64)  NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT organization_membership_subject_unique UNIQUE (organization_id, subject)
);

CREATE INDEX organization_membership_organization_idx
    ON organization_membership (organization_id);
