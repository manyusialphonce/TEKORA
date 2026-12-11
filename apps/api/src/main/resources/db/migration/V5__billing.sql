-- Phase 06: Billing & Finance Skeleton (WP-06-04)
-- Invoice, credit note, receivables ledger. Immutable line snapshots.
-- No payment attempts, control numbers, or settlement (separate contexts).

CREATE TABLE invoice (
    id              UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    invoice_number  VARCHAR(64) NOT NULL,
    total_amount    VARCHAR(32) NOT NULL,
    currency        CHAR(3) NOT NULL DEFAULT 'TZS',
    status          VARCHAR(20) NOT NULL DEFAULT 'issued', -- issued/paid/overdue/suspended/cancelled
    issued_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    due_date        TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT invoice_number_unique UNIQUE (invoice_number)
);

CREATE TABLE invoice_line (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE CASCADE,
    description    VARCHAR(200) NOT NULL,
    quantity       INTEGER NOT NULL DEFAULT 1,
    unit_price     VARCHAR(32) NOT NULL,
    line_total     VARCHAR(32) NOT NULL,
    price_version_ref VARCHAR(80),
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE credit_note (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE RESTRICT,
    amount         VARCHAR(32) NOT NULL,
    currency       CHAR(3) NOT NULL DEFAULT 'TZS',
    reason         VARCHAR(200) NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE receivable (
    id             UUID PRIMARY KEY,
    invoice_id     UUID NOT NULL REFERENCES invoice (id) ON DELETE RESTRICT,
    amount_due     VARCHAR(32) NOT NULL,
    amount_paid    VARCHAR(32) NOT NULL DEFAULT '0',
    status         VARCHAR(20) NOT NULL DEFAULT 'open', -- open/paid/partially_paid/overdue/cancelled
    updated_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT receivable_invoice_unique UNIQUE (invoice_id)
);

CREATE INDEX invoice_organization_idx ON invoice (organization_id);
CREATE INDEX invoice_status_idx ON invoice (status);
CREATE INDEX invoice_number_idx ON invoice (invoice_number);
CREATE INDEX invoice_line_invoice_idx ON invoice_line (invoice_id);
CREATE INDEX receivable_invoice_idx ON receivable (invoice_id);
CREATE INDEX receivable_status_idx ON receivable (status);
