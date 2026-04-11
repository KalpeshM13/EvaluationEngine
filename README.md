# Evaluation Engine

A Java-based Evaluation Engine that allows administrators to create and manage timed tests, and students to take these exams with a built-in timer and automatic submission.

## Features

* **Role-Based Access Control:** Separate dashboards and functionalities for `ADMIN` and `STUDENT` users.
* **Authentication:** Secure login interface with a useful password visibility ("Show/Hide") toggle.
* **Admin Capabilities:**
  * Create, edit, and orchestrate "Tests" with configurable time durations.
  * Manage multiple-choice questions linked specifically to individual tests.
* **Student Capabilities:**
  * Browse available tests and view personal performance.
* **Timed Exams (`TakeExamFrame`):**
  * Interactive exam interface for students.
  * Real-time countdown timer that triggers an automatic submission immediately upon expiration.
* **Exam Analysis:**
  * Post-exam breakdowns showing final scores and test metrics to the student.
* **Theming (`ThemeManager`):** Consistent UI styling and configurations across all application components.

## Technical Stack

* **Language:** Java
* **UI Framework:** Java Swing
* **Architecture Pattern:** MVC (Model-View-Controller) / DAO (Data Access Object)
* **Database:** Relational SQL Database (MySQL/MariaDB supported via `setup_database.sql`)

## Project Structure

The codebase is strictly organized to separate database interaction, domain logic, and user interface.

* `src/model/` - Domain structures (`User`, `Test`, `Question`, `ExamResult`).
* `src/dao/` - Data Access Objects designed for database manipulation (`UserDAO`, `TestDAO`, `QuestionDAO`, `ResultDAO`).
* `src/view/` - Java Swing UI windows and dialogs (`LoginFrame`, `AdminDashboard`, `StudentDashboard`, `TakeExamFrame`, `ExamAnalysisFrame`, etc.).
* `src/controller/` - Application flow controllers (`AuthController`).
* `setup_database.sql` - SQL script providing the foundation of the database schema.

## Database Schema Highlights

To set up your environment, simply run the `setup_database.sql` script which initializes the `evaluation_engine` schema including these foundational tables:
1. `Users`: Manages credentials, storing password hashes and roles.
2. `Tests`: Determines test parameters like title and duration in minutes.
3. `Questions`: Houses the questions, options (A, B, C, D), and correct logic tied to a specific test.
4. `Exam_Results`: Archives historical student outcomes mapped to tests.

## Getting Started

1. **Database Initialization:** Run the `setup_database.sql` file in your preferred SQL client to ensure the database is set up correctly.
2. **Configure Database Credentials:** Enter your MySQL database credentials (username and password) in the `src/util/DBConnection.java` file.
3. **Build the Project:** Ensure that all dependencies (like MySQL Connector/J) in the `lib` directory are included in your `.classpath`.
4. **Run the App:** Execute the main entry point to start the Java Swing application.
