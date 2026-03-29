package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Question;
import util.DBConnection;

public class QuestionDAO {

    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM Questions";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                questions.add(new Question(
                    rs.getInt("q_id"),
                    rs.getString("question_text"),
                    rs.getString("opt_a"),
                    rs.getString("opt_b"),
                    rs.getString("opt_c"),
                    rs.getString("opt_d"),
                    rs.getString("correct_option")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    public void addQuestion(Question q) {
        String sql = "INSERT INTO Questions (question_text, opt_a, opt_b, opt_c, opt_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, q.getQuestionText());
            stmt.setString(2, q.getOptA());
            stmt.setString(3, q.getOptB());
            stmt.setString(4, q.getOptC());
            stmt.setString(5, q.getOptD());
            stmt.setString(6, q.getCorrectOption());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateQuestion(Question q) {
        String sql = "UPDATE Questions SET question_text=?, opt_a=?, opt_b=?, opt_c=?, opt_d=?, correct_option=? WHERE q_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, q.getQuestionText());
            stmt.setString(2, q.getOptA());
            stmt.setString(3, q.getOptB());
            stmt.setString(4, q.getOptC());
            stmt.setString(5, q.getOptD());
            stmt.setString(6, q.getCorrectOption());
            stmt.setInt(7, q.getqId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteQuestion(int qId) {
        String sql = "DELETE FROM Questions WHERE q_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, qId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
