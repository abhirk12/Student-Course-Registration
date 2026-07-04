CREATE DATABASE IF NOT EXISTS StudentRegistrationDB;
USE StudentRegistrationDB;

-- Drop old tables if needed
DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS courses;

-- Students table with normalized schema
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL
);

-- Courses table
CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100) NOT NULL UNIQUE,
    duration INT CHECK (duration > 0)
);

-- Enrollments table (junction table for many-to-many relationship)
CREATE TABLE enrollments (
    enroll_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    enrollment_date DATE NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- ✅ Sample Data

-- Courses data
INSERT INTO courses (course_name, duration) VALUES
('Java Programming', 6),
('Database Management Systems', 4),
('Web Development', 5),
('Data Structures & Algorithms', 3),
('Operating Systems', 4);

-- Students data
INSERT INTO students (name, address) VALUES
('Rahul Sharma', 'Pune, Maharashtra'),
('Anita Patel', 'Mumbai, Maharashtra'),
('Vikas Kulkarni', 'Nagpur, Maharashtra'),
('Meena Joshi', 'Nashik, Maharashtra'),
('Arjun Deshmukh', 'Aurangabad, Maharashtra');

-- Enrollments data
INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES
(1, 1, '2026-07-01'),
(2, 2, '2026-07-02'),
(3, 3, '2026-07-03'),
(4, 4, '2026-07-04'),
(5, 5, '2026-07-05');
