USE evaluation_engine;

-- 1. Create Tests Table
CREATE TABLE IF NOT EXISTS Tests (
    test_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    duration_minutes INT NOT NULL
);

-- 2. Insert a default test so existing questions don't fail constraint 
INSERT IGNORE INTO Tests (test_id, title, duration_minutes) VALUES (1, 'Default Exam Test', 30);

-- 3. Modify Questions Table
ALTER TABLE Questions ADD COLUMN test_id INT NOT NULL DEFAULT 1;
ALTER TABLE Questions ADD FOREIGN KEY (test_id) REFERENCES Tests(test_id) ON DELETE CASCADE;

-- 4. Modify Exam_Results Table
ALTER TABLE Exam_Results ADD COLUMN test_id INT NOT NULL DEFAULT 1;
ALTER TABLE Exam_Results ADD FOREIGN KEY (test_id) REFERENCES Tests(test_id) ON DELETE CASCADE;
