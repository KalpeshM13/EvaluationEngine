package model;

import java.sql.Timestamp;

public class ExamResult {
    private int resultId;
    private int userId;
    private String studentName; // Joined from Users table
    private int score;
    private int totalQuestions;
    private Timestamp examDate;

    public ExamResult(int resultId, int userId, String studentName, int score, int totalQuestions, Timestamp examDate) {
        this.resultId = resultId;
        this.userId = userId;
        this.studentName = studentName;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.examDate = examDate;
    }

    public int getResultId() { return resultId; }
    public int getUserId() { return userId; }
    public String getStudentName() { return studentName; }
    public int getScore() { return score; }
    public int getTotalQuestions() { return totalQuestions; }
    public Timestamp getExamDate() { return examDate; }
}
