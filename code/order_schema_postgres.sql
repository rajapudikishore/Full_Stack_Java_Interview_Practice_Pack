-- Integration template for PostgreSQL. Apply in an isolated practice database.
CREATE TABLE orders (
  id UUID PRIMARY KEY, tenant_id TEXT NOT NULL, product_id TEXT NOT NULL,
  quantity INTEGER NOT NULL CHECK (quantity > 0), status TEXT NOT NULL
);
CREATE TABLE order_idempotency (
  tenant_id TEXT NOT NULL, idem_key TEXT NOT NULL, request_hash TEXT NOT NULL,
  order_id UUID REFERENCES orders(id), response_status TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
  PRIMARY KEY (tenant_id, idem_key)
);
CREATE TABLE outbox (
  event_id UUID PRIMARY KEY, aggregate_id UUID NOT NULL,
  event_type TEXT NOT NULL, payload JSONB NOT NULL,
  created_at TIMESTAMPTZ NOT NULL DEFAULT now(), published_at TIMESTAMPTZ
);
-- Application transaction guarantees no committed incomplete idempotency row.
-- Add appropriate authorization, indexes, outbox relay and retention in a full app.
