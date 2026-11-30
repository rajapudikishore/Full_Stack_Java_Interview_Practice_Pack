-- Portable window and aggregate exercises; tested with SQLite.
-- Types, execution plans and concurrent transaction behavior must also be
-- verified on the deployment database. Dates use sortable ISO text here.
CREATE TABLE employees (
  id INTEGER PRIMARY KEY, name TEXT NOT NULL, dept TEXT NOT NULL,
  salary DECIMAL(12,2)
);
INSERT INTO employees VALUES
 (1,'Asha','IT',6000),(2,'Ben','IT',5000),(3,'Chen','Ops',5000),
 (4,'Deepa','Ops',4000),(5,'Evan','Ops',4000),(6,'Farah','IT',NULL);

-- K16_BEGIN
-- Third distinct non-null salary, not the third employee.
WITH ranked AS (
  SELECT salary, DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
  FROM employees WHERE salary IS NOT NULL
)
SELECT DISTINCT salary FROM ranked WHERE rnk = 3;

-- Top two distinct salary levels per department, including ties.
WITH ranked AS (
  SELECT id, name, dept, salary,
    DENSE_RANK() OVER (PARTITION BY dept ORDER BY salary DESC) AS rnk
  FROM employees WHERE salary IS NOT NULL
)
SELECT id, name, dept, salary FROM ranked
WHERE rnk <= 2 ORDER BY dept, salary DESC, id;
-- K16_END

CREATE TABLE order_events (
  event_id INTEGER PRIMARY KEY, order_id INTEGER NOT NULL,
  status TEXT NOT NULL, occurred_at TEXT NOT NULL
);
INSERT INTO order_events VALUES
 (1,101,'CREATED','2026-12-01T10:00:00Z'),
 (2,101,'PAID','2026-12-01T11:00:00Z'),
 (3,102,'CREATED','2026-12-01T10:00:00Z'),
 (4,102,'FAILED','2026-12-01T10:00:00Z');

-- K17_BEGIN
WITH ranked AS (
  SELECT event_id, order_id, status, occurred_at,
    ROW_NUMBER() OVER (
      PARTITION BY order_id ORDER BY occurred_at DESC, event_id DESC
    ) AS rn
  FROM order_events
)
SELECT order_id, status, event_id FROM ranked
WHERE rn = 1 ORDER BY order_id;
-- K17_END

CREATE TABLE customers (id INTEGER PRIMARY KEY, name TEXT NOT NULL);
CREATE TABLE sales (
  id INTEGER PRIMARY KEY, customer_id INTEGER NOT NULL,
  status TEXT NOT NULL, amount DECIMAL(12,2) NOT NULL,
  created_at TEXT NOT NULL
);
INSERT INTO customers VALUES (1,'Asha'),(2,'Ben'),(3,'Chen');
INSERT INTO sales VALUES
 (10,1,'PAID',100,'2026-12-01'),(11,1,'CANCELLED',50,'2026-12-01'),
 (12,2,'PAID',200,'2026-12-01'),(13,2,'PAID',25,'2026-12-02'),
 (14,1,'PAID',90,'2026-10-01');

-- K18_BEGIN
SELECT c.id, c.name, COUNT(s.id) AS paid_orders,
       COALESCE(SUM(s.amount), 0) AS paid_total
FROM customers c
LEFT JOIN sales s ON s.customer_id = c.id
  AND s.status = 'PAID' AND s.created_at >= '2026-12-01'
GROUP BY c.id, c.name
ORDER BY c.id;
-- K18_END
