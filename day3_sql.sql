
-- DAY 3: SQL JOINS, INDEXES AND EXPLAIN
-- Database: jdbc_practice

USE jdbc_practice;


-- 1. CREATE TABLES

CREATE TABLE IF NOT EXISTS courses (
                                       course_id INT PRIMARY KEY,
                                       course_name VARCHAR(100)
    );

CREATE TABLE IF NOT EXISTS day3_students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    course_id INT,
    manager_id INT NULL,

    FOREIGN KEY (course_id)
    REFERENCES courses(course_id)
    );


-- 2. INSERT SAMPLE DATA

INSERT IGNORE INTO courses
VALUES
(101, 'Java'),
(102, 'Python'),
(103, 'SQL'),
(104, 'C++');

INSERT IGNORE INTO day3_students
(id, name, age, course_id, manager_id)
VALUES
(1, 'Rahul', 21, 101, NULL),
(2, 'Priya', 20, 102, 1),
(3, 'Aman', 22, 103, 1),
(4, 'Neha', 21, NULL, 2);


-- 3. DISPLAY TABLES

SELECT * FROM courses;

SELECT * FROM day3_students;

-- 4. INNER JOIN


SELECT
    s.name,
    c.course_name
FROM day3_students s
    INNER JOIN courses c
    ON s.course_id = c.course_id;



-- 5. LEFT JOIN



SELECT
    s.name,
    c.course_name
FROM day3_students s
         LEFT JOIN courses c
        ON s.course_id = c.course_id;



-- 6. RIGHT JOIN


SELECT
    s.name,
    c.course_name
FROM day3_students s
         RIGHT JOIN courses c
                    ON s.course_id = c.course_id;



-- 7. FULL OUTER JOIN


SELECT
    s.name,
    c.course_name
FROM day3_students s
         LEFT JOIN courses c
                   ON s.course_id = c.course_id

UNION

SELECT
    s.name,
    c.course_name
FROM day3_students s
         RIGHT JOIN courses c
                    ON s.course_id = c.course_id;



-- 8. CROSS JOIN


SELECT
    s.name,
    c.course_name
FROM day3_students s
         CROSS JOIN courses c;



-- 9. SELF JOIN


SELECT
    s1.name AS student,
    s2.name AS manager
FROM day3_students s1
         LEFT JOIN day3_students s2
                   ON s1.manager_id = s2.id;


-- 10. CREATE INDEX

CREATE INDEX idx_day3_student_name
    ON day3_students(name);


-- Display indexes

SHOW INDEX FROM day3_students;


-- 11. EXPLAIN

EXPLAIN
SELECT *
FROM day3_students
WHERE name = 'Rahul';



-- 12. EXPLAIN ANALYZE

EXPLAIN ANALYZE
SELECT *
FROM day3_students
WHERE name = 'Rahul';



