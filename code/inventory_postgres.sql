-- K26_BEGIN
-- Schema for an isolated exercise.
CREATE TABLE inventory (
  sku TEXT PRIMARY KEY,
  available INTEGER NOT NULL CHECK (available >= 0)
);
CREATE TABLE inventory_outbox (
  event_id UUID PRIMARY KEY, payload JSONB NOT NULL
);

-- Execute inside the application's transaction.
-- :quantity is validated positive, and parameters are bound, not interpolated.
WITH changed AS (
  UPDATE inventory
  SET available = available - :quantity
  WHERE sku = :sku AND available >= :quantity
  RETURNING sku, available
)
INSERT INTO inventory_outbox(event_id, payload)
SELECT :event_id,
       jsonb_build_object('sku', sku, 'remaining', available)
FROM changed;
-- Require affected-row count 1 for success; 0 means missing/insufficient stock.
-- K26_END
