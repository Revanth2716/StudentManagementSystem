-- ============================================
-- Student Management System - SQL Schema
-- ============================================

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    name       TEXT    NOT NULL,
    email      TEXT    NOT NULL UNIQUE,
    phone      TEXT,
    department TEXT,
    cgpa       REAL    CHECK(cgpa >= 0.0 AND cgpa <= 10.0),
    year       INTEGER CHECK(year >= 1 AND year <= 4)
);

-- ============================================
-- Sample SQL Queries (for learning/reference)
-- ============================================

-- Insert a student
INSERT INTO students (name, email, phone, department, cgpa, year)
VALUES ('Ravi Kumar', 'ravi@example.com', '9876543210', 'CSE', 8.5, 2);

-- Select all students
SELECT * FROM students ORDER BY id;

-- Search by name
SELECT * FROM students WHERE name LIKE '%Ravi%';

-- Filter by department
SELECT * FROM students WHERE department = 'CSE';

-- Update student details
UPDATE students SET cgpa = 9.0, year = 3 WHERE id = 1;

-- Delete a student
DELETE FROM students WHERE id = 1;

-- Count students per department
SELECT department, COUNT(*) AS total
FROM students
GROUP BY department
ORDER BY total DESC;

-- Top students by CGPA
SELECT name, department, cgpa
FROM students
ORDER BY cgpa DESC
LIMIT 5;
