-- Phase 06: Provisioning Operation Skeleton (WP-06-03)
-- Desired/observed resource state, operation workflow, UNKNOWN state handling.
-- No live external provider execution.

CREATE TABLE resource (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    project_id      UUID NOT NULL,
    resource_type   VARCHAR(80) NOT NULL,
    provider_ref    VARCHAR(200), -- opaque provider reference, not raw provider state
    desired_state   VARCHAR(40) NOT NULL DEFAULT 'pending', -- pending/provisioning/active/suspended/deleted
    observed_state  VARCHAR(40) NOT NULL DEFAULT 'pending',
    region          VARCHAR(40),
    config_json     TEXT, -- JSON configuration, opaque to provider internals
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE provisioning_operation (
    id               UUID PRIMARY KEY,
    resource_id      UUID NOT NULL REFERENCES resource (id) ON DELETE CASCADE,
    operation_type   VARCHAR(40) NOT NULL, -- create/update/delete/suspend/resume
    status           VARCHAR(40) NOT NULL DEFAULT 'pending', -- pending/in_progress/succeeded/failed/unknown
    correlation_id   VARCHAR(200) NOT NULL,
    idempotency_key  VARCHAR(200) NOT NULL,
    provider_request TEXT, -- sanitized request sent to provider
    provider_response TEXT, -- sanitized response from provider
    error_message    TEXT,
    created_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    completed_at     TIMESTAMPTZ,
    CONSTRAINT provisioning_operation_idempotency_unique UNIQUE (idempotency_key)
);

CREATE INDEX resource_organization_idx ON resource (organization_id);
CREATE INDEX resource_project_idx ON resource (project_id);
CREATE INDEX resource_desired_state_idx ON resource (desired_state);
CREATE INDEX resource_observed_state_idx ON resource (observed_state);
CREATE INDEX provisioning_operation_resource_idx ON provisioning_operation (resource_id);
CREATE INDEX provisioning_operation_status_idx ON provisioning_operation (status);
