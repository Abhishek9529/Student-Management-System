-- Student Management System Database Script
-- Run this script in MySQL to create the database and table

CREATE DATABASE IF NOT EXISTS student_management;

USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    age INT NOT NULL
);

-- Sample data (optional - you can remove this)
INSERT INTO students (name, email, course, age) VALUES
('Rahul Sharma', 'rahul@gmail.com', 'MCA', 23),
('Priya Singh', 'priya@gmail.com', 'BCA', 21),
('Amit Kumar', 'amit@gmail.com', 'B.Tech', 22);
