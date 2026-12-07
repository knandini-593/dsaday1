CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);

INSERT INTO students (student_name, email, department, age, marks) VALUES
('Anil', 'anil@gmail.com', 'CSE', 20, 85.50),
('Bhavya', 'bhavya@gmail.com', 'ECE', 21, 78.00),
('Arjun', 'arjun@gmail.com', 'CSE', 19, 92.00),
('Divya', 'divya@gmail.com', 'IT', 22, 88.50),
('Kiran', 'kiran@gmail.com', 'EEE', 20, 65.00),
('Anusha', 'anusha@gmail.com', 'CSE', 21, 95.00),
('Rahul', 'rahul@gmail.com', 'IT', 18, 72.50),
('Sneha', 'sneha@gmail.com', 'ECE', 20, 81.00),
('Ajay', 'ajay@gmail.com', 'CSE', 22, 55.00),
('Priya', 'priya@gmail.com', 'IT', 19, 89.00);

SELECT * FROM students;