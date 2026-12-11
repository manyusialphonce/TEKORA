-- Phase 06: Catalog & Offers (WP-06-01)
-- Read-only catalog entities for service discovery. No pricing or checkout.

CREATE TABLE category (
    id         UUID PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    slug       VARCHAR(80)  NOT NULL,
    description TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT category_slug_unique UNIQUE (slug)
);

CREATE TABLE product (
    id             UUID PRIMARY KEY,
    category_id    UUID NOT NULL REFERENCES category (id) ON DELETE RESTRICT,
    name           VARCHAR(200) NOT NULL,
    slug           VARCHAR(80)  NOT NULL,
    description    TEXT,
    delivery_model VARCHAR(40) NOT NULL, -- owned, managed, integrated, resold, partner-delivered
    is_published   BOOLEAN NOT NULL DEFAULT false,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT product_slug_unique UNIQUE (slug)
);

CREATE TABLE product_version (
    id             UUID PRIMARY KEY,
    product_id     UUID NOT NULL REFERENCES product (id) ON DELETE RESTRICT,
    version        VARCHAR(20) NOT NULL,
    description    TEXT,
    effective_from TIMESTAMPTZ NOT NULL DEFAULT now(),
    effective_to   TIMESTAMPTZ,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT product_version_product_version_unique UNIQUE (product_id, version)
);

CREATE TABLE offer (
    id               UUID PRIMARY KEY,
    product_version_id UUID NOT NULL REFERENCES product_version (id) ON DELETE RESTRICT,
    name             VARCHAR(200) NOT NULL,
    slug             VARCHAR(80)  NOT NULL,
    description      TEXT,
    pricing_unit     VARCHAR(40) NOT NULL, -- e.g. seat/month, GB-month, request/1k
    is_published     BOOLEAN NOT NULL DEFAULT false,
    created_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT offer_slug_unique UNIQUE (slug)
);

CREATE TABLE sku_version (
    id             UUID PRIMARY KEY,
    offer_id       UUID NOT NULL REFERENCES offer (id) ON DELETE RESTRICT,
    sku_id         VARCHAR(40) NOT NULL,
    version        VARCHAR(20) NOT NULL,
    chargeable_unit VARCHAR(40) NOT NULL,
    free_entry     BOOLEAN NOT NULL DEFAULT false,
    hard_quota     VARCHAR(80),
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT sku_version_offer_sku_unique UNIQUE (offer_id, sku_id, version)
);

CREATE INDEX product_category_idx ON product (category_id);
CREATE INDEX product_version_product_idx ON product_version (product_id);
CREATE INDEX offer_product_version_idx ON offer (product_version_id);
CREATE INDEX sku_version_offer_idx ON sku_version (offer_id);
