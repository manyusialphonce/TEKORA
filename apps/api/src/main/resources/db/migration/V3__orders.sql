-- Phase 06: Orders & Quote Snapshots (WP-06-02)
-- Customer intent, immutable quote snapshot, order lifecycle states.
-- No payment initiation or provisioning commands in this migration.

CREATE TABLE quote (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    price_version_ref VARCHAR(80) NOT NULL,
    total_amount    VARCHAR(32) NOT NULL, -- decimal string, ISO 4217 currency below
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'pending', -- pending/accepted/rejected/expired/cancelled
    expires_at      TIMESTAMPTZ NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE quote_line (
    id             UUID PRIMARY KEY,
    quote_id       UUID NOT NULL REFERENCES quote (id) ON DELETE CASCADE,
    sku_version_id UUID NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL, -- decimal string
    line_total     VARCHAR(32) NOT NULL, -- decimal string
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE order_entity (
    id              UUID PRIMARY KEY,
    quote_id        UUID NOT NULL REFERENCES quote (id) ON DELETE RESTRICT,
    organization_id UUID NOT NULL,
    status          VARCHAR(20) NOT NULL DEFAULT 'pending', -- pending/accepted/rejected/cancelled/fulfilled
    total_amount    VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE order_line (
    id             UUID PRIMARY KEY,
    order_id       UUID NOT NULL REFERENCES order_entity (id) ON DELETE CASCADE,
    sku_version_id UUID NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL,
    line_total     VARCHAR(32) NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX quote_organization_idx ON quote (organization_id);
CREATE INDEX quote_status_idx ON quote (status);
CREATE INDEX order_organization_idx ON order_entity (organization_id);
CREATE INDEX order_status_idx ON order_entity (status);
CREATE INDEX order_quote_idx ON order_entity (quote_id);
