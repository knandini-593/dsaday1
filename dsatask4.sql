USE student_db;

-- 1. Students who scored more than 80
SELECT * FROM students
WHERE marks > 80;

-- 2. Students whose age is between 18 and 22
SELECT * FROM students
WHERE age BETWEEN 18 AND 22;

-- 3. Students belonging to CSE department
SELECT * FROM students
WHERE department = 'CSE';

-- 4. Students who scored between 60 and 90
SELECT * FROM students
WHERE marks BETWEEN 60 AND 90;

-- 5. Students whose names start with A
SELECT * FROM students
WHERE student_name LIKE 'A%';