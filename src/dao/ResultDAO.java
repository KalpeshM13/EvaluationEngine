package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.ExamResult;
import util.DBConnection;

public class ResultDAO {

    public List<ExamResult> getAllResults() {
        List<ExamResult> results = new ArrayList<>();
        String sql = "SELECT r.*, u.username as student_name, p.title as package_name FROM Exam_Results r " +
                     "JOIN Users u ON r.user_id = u.user_id " +
                     "JOIN Tests p ON r.test_id = p.test_id " +
                     "ORDER BY r.exam_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new ExamResult(
                    rs.getInt("result_id"),
                    rs.getInt("user_id"),
                    rs.getString("student_name"),
                    rs.getInt("test_id"),
                    rs.getString("package_name"),
                    rs.getInt("score"),
                    rs.getInt("total_questions"),
                    rs.getTimestamp("exam_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public void saveResult(int userId, int testId, int score, int totalQuestions) {
        String sql = "INSERT INTO Exam_Results (user_id, test_id, score, total_questions) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, userId);
            stmt.setInt(2, testId);
            stmt.setInt(3, score);
            stmt.setInt(4, totalQuestions);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
