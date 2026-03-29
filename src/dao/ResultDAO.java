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
        // Join with Users table to get the student username
        String sql = "SELECT r.*, u.username as student_name FROM Exam_Results r " +
                     "JOIN Users u ON r.user_id = u.user_id ORDER BY r.exam_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                results.add(new ExamResult(
                    rs.getInt("result_id"),
                    rs.getInt("user_id"),
                    rs.getString("student_name"),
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
}
