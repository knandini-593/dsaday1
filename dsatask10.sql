USE student_db;

-- 1. Total number of students
SELECT COUNT(*) AS total_students
FROM students;

-- 2. Average marks
SELECT AVG(marks) AS average_marks
FROM students;

-- 3. Highest marks
SELECT MAX(marks) AS highest_marks
FROM students;

-- 4. Lowest marks
SELECT MIN(marks) AS lowest_marks
FROM students;

-- 5. Total marks
SELECT SUM(marks) AS total_marks
FROM students;

-- 6. Count students department-wise
SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department;

-- 7. Average marks department-wise
SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department;