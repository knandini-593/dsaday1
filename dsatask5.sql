USE company_db;

-- 1. Employees earning more than 40000
SELECT * FROM employees
WHERE salary > 40000;

-- 2. Employees working in IT department
SELECT * FROM employees
WHERE department = 'IT';

-- 3. Salary between 30000 and 60000
SELECT * FROM employees
WHERE salary BETWEEN 30000 AND 60000;

-- 4. Employees belonging to HR or Finance
SELECT * FROM employees
WHERE department IN ('HR', 'Finance');

-- 5. Employees joined after 2024-01-01
SELECT * FROM employees
WHERE joining_date > '2024-01-01';