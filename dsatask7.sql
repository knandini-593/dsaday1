USE company_db;

-- 1. Ascending order of salary
SELECT * FROM employees
ORDER BY salary ASC;

-- 2. Descending order of salary
SELECT * FROM employees
ORDER BY salary DESC;

-- 3. Top 5 highest-paid employees
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

-- 4. Alphabetical order by employee name
SELECT * FROM employees
ORDER BY employee_name ASC;

-- 5. Newest joining date first
SELECT * FROM employees
ORDER BY joining_date DESC;