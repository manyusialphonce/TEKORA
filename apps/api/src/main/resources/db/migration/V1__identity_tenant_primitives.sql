CREATE TABLE organization (
    id UUID PRIMARY KEY,
    display_name VARCHAR(160) NOT NULL,
    lifecycle_state VARCHAR(24) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_organization_state CHECK (lifecycle_state IN ('PENDING', 'ACTIVE', 'SUSPENDED', 'CLOSED'))
);

CREATE TABLE organization_membership (
    organization_id UUID NOT NULL REFERENCES organization(id),
    identity_issuer VARCHAR(512) NOT NULL,
    identity_subject VARCHAR(255) NOT NULL,
    role_code VARCHAR(64) NOT NULL,
    lifecycle_state VARCHAR(24) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (organization_id, identity_issuer, identity_subject),
    CONSTRAINT ck_membership_state CHECK (lifecycle_state IN ('INVITED', 'ACTIVE', 'SUSPENDED', 'REMOVED'))
);

CREATE INDEX ix_membership_identity ON organization_membership(identity_issuer, identity_subject);
