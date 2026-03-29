CREATE DATABASE IF NOT EXISTS evaluation_engine;
USE evaluation_engine;

-- 1. Users Table
CREATE TABLE IF NOT EXISTS Users (
    user_id        INT PRIMARY KEY AUTO_INCREMENT,
    username       VARCHAR(50)  UNIQUE NOT NULL,
    password_hash  VARCHAR(255) NOT NULL,
    role           ENUM('ADMIN', 'STUDENT') NOT NULL
);

-- 2. Questions Table
CREATE TABLE IF NOT EXISTS Questions (
    q_id           INT PRIMARY KEY AUTO_INCREMENT,
    question_text  TEXT         NOT NULL,
    opt_a          VARCHAR(255) NOT NULL,
    opt_b          VARCHAR(255) NOT NULL,
    opt_c          VARCHAR(255) NOT NULL,
    opt_d          VARCHAR(255) NOT NULL,
    correct_option CHAR(1)      NOT NULL
);

-- 3. Exam Results Table
CREATE TABLE IF NOT EXISTS Exam_Results (
    result_id       INT PRIMARY KEY AUTO_INCREMENT,
    user_id         INT  NOT NULL,
    score           INT  NOT NULL,
    total_questions INT  NOT NULL,
    exam_date       DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- Insert Default Admin User
-- Password is 'admin123', hashed with SHA-256: 
-- SHA-256('admin123') = 240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
INSERT IGNORE INTO Users (username, password_hash, role) 
VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN');

-- Insert Default Student User
-- Password is 'student123', hashed with SHA-256: 
-- SHA-256('student123') = 7d60da99bd00ef72dc350f968bd0dcba8d7c1775f0a0e5b7c7b89ee0f01de534
INSERT IGNORE INTO Users (username, password_hash, role) 
VALUES ('student', '7d60da99bd00ef72dc350f968bd0dcba8d7c1775f0a0e5b7c7b89ee0f01de534', 'STUDENT');
