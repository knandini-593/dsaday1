USE student_db;

-- 1. Update marks using student ID
UPDATE students
SET marks = 95
WHERE student_id = 1;

-- 2. Change student's department
UPDATE students
SET department = 'IT'
WHERE student_id = 2;

-- 3. Delete student using student ID
DELETE FROM students
WHERE student_id = 10;

-- 4. Add 5 bonus marks to all students
UPDATE students
SET marks = marks + 5;

-- 5. Display students in descending order of marks
SELECT * FROM students
ORDER BY marks DESC;