INSERT INTO CUSTOMERS (ID, NAME)
VALUES
    (1, 'John'),
    (2, 'Alice'),
    (3, 'Robert');

INSERT INTO PURCHASE_TRANSACTIONS
    (CUSTOMER_ID, AMOUNT, TRANSACTION_DATE)
VALUES

    -- John - January
    (1, 120.00, '2026-01-10'),
    (1, 75.00, '2026-01-15'),
    (1, 40.00, '2026-01-20'),

    -- John - February
    (1, 150.00, '2026-02-05'),
    (1, 60.00, '2026-02-12'),

    -- John - March
    (1, 200.00, '2026-03-08'),

    -- Alice - January
    (2, 100.00, '2026-01-05'),
    (2, 125.00, '2026-01-18'),

    -- Alice - February
    (2, 55.00, '2026-02-10'),
    (2, 80.00, '2026-02-20'),

    -- Alice - March
    (2, 300.00, '2026-03-12'),

    -- Robert - January
    (3, 50.00, '2026-01-07'),
    (3, 49.00, '2026-01-14'),

    -- Robert - February
    (3, 110.00, '2026-02-11'),

    -- Robert - March
    (3, 70.00, '2026-03-15');