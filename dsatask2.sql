CREATE DATABASE company_db;
USE company_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);

INSERT INTO employees
(employee_name, designation, department, salary, joining_date)
VALUES
('Ravi', 'Manager', 'HR', 55000, '2023-05-10'),
('Suresh', 'Developer', 'IT', 45000, '2024-02-15'),
('Priya', 'Accountant', 'Finance', 40000, '2023-08-20'),
('Anil', 'Developer', 'IT', 60000, '2024-05-12'),
('Divya', 'HR Executive', 'HR', 35000, '2022-11-10'),
('Kiran', 'Analyst', 'Finance', 50000, '2024-03-01'),
('Rahul', 'Tester', 'IT', 30000, '2023-07-18'),
('Sneha', 'Manager', 'Finance', 70000, '2022-04-25'),
('Ajay', 'Developer', 'IT', 48000, '2025-01-15'),
('Pooja', 'HR Executive', 'HR', 32000, '2024-06-20');

SELECT * FROM employees;