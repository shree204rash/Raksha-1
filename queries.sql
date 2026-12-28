CREATE TABLE users (
    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
    full_name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    monthly_budget REAL DEFAULT 5000.00
);

CREATE TABLE transactions (
    transaction_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER,
    type TEXT CHECK(type IN ('INCOME', 'EXPENSE')),
    category TEXT NOT NULL,
    amount REAL NOT NULL,
    transaction_date TEXT NOT NULL,
    description TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

INSERT INTO users (full_name, email, monthly_budget) 
VALUES ('Rahul', 'rahul@example.com', 5000.00);

INSERT INTO transactions (user_id, type, category, amount, transaction_date, description) VALUES
(1, 'INCOME', 'Pocket Money', 5000.00, '2026-12-01', 'Monthly allowance'),
(1, 'EXPENSE', 'Food', 120.00, '2026-12-02', 'Lunch at canteen'),
(1, 'EXPENSE', 'Travel', 60.00, '2026-12-03', 'BMTC bus pass/ticket'),
(1, 'EXPENSE', 'College', 250.00, '2026-12-05', 'Record book and printouts'),
(1, 'EXPENSE', 'Food', 180.00, '2026-12-06', 'Evening snacks');

-- Output 1: Total Income, Expense & Remaining Balance
SELECT 
    SUM(CASE WHEN type = 'INCOME' THEN amount ELSE 0 END) AS total_income,
    SUM(CASE WHEN type = 'EXPENSE' THEN amount ELSE 0 END) AS total_expense,
    SUM(CASE WHEN type = 'INCOME' THEN amount ELSE -amount END) AS remaining_balance
FROM transactions
WHERE user_id = 1;

-- Output 2: Category-Wise Spending Breakdown
SELECT category, SUM(amount) AS total_spent
FROM transactions
WHERE user_id = 1 AND type = 'EXPENSE'
GROUP BY category
ORDER BY total_spent DESC;
