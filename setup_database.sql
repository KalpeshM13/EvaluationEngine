CREATE DATABASE IF NOT EXISTS evaluation_engine;
USE evaluation_engine;

-- 1. Users Table
CREATE TABLE IF NOT EXISTS Users (
    user_id        INT PRIMARY KEY AUTO_INCREMENT,
    username       VARCHAR(50)  UNIQUE NOT NULL,
    password_hash  VARCHAR(255) NOT NULL,
    role           ENUM('ADMIN', 'STUDENT') NOT NULL
);

-- Insert a default Admin user (Credentials: admin / admin123)
INSERT IGNORE INTO Users (username, password_hash, role) 
VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN');

-- 2. Tests Table
CREATE TABLE IF NOT EXISTS Tests (
    test_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    duration_minutes INT NOT NULL
);

-- Insert a default test so existing code doesn't fail constraint 
INSERT IGNORE INTO Tests (test_id, title, duration_minutes) VALUES (1, 'Default Exam Test', 30);

-- 3. Questions Table
CREATE TABLE IF NOT EXISTS Questions (
    q_id           INT PRIMARY KEY AUTO_INCREMENT,
    test_id        INT NOT NULL DEFAULT 1,
    question_text  TEXT         NOT NULL,
    opt_a          VARCHAR(255) NOT NULL,
    opt_b          VARCHAR(255) NOT NULL,
    opt_c          VARCHAR(255) NOT NULL,
    opt_d          VARCHAR(255) NOT NULL,
    correct_option CHAR(1)      NOT NULL,
    FOREIGN KEY (test_id) REFERENCES Tests(test_id) ON DELETE CASCADE
);

-- 4. Exam Results Table
CREATE TABLE IF NOT EXISTS Exam_Results (
    result_id       INT PRIMARY KEY AUTO_INCREMENT,
    user_id         INT  NOT NULL,
    test_id         INT  NOT NULL DEFAULT 1,
    score           INT  NOT NULL,
    total_questions INT  NOT NULL,
    exam_date       DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (test_id) REFERENCES Tests(test_id) ON DELETE CASCADE
);