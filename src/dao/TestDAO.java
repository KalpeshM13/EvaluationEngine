package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Test;
import util.DBConnection;

public class TestDAO {

    public List<Test> getAllTests() {
        List<Test> packages = new ArrayList<>();
        String sql = "SELECT * FROM Tests";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                packages.add(new Test(
                    rs.getInt("test_id"),
                    rs.getString("title"),
                    rs.getInt("duration_minutes")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return packages;
    }
    
    public Test getPackageById(int testId) {
        String sql = "SELECT * FROM Tests WHERE test_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, testId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Test(
                    rs.getInt("test_id"),
                    rs.getString("title"),
                    rs.getInt("duration_minutes")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void addTest(Test pkg) {
        String sql = "INSERT INTO Tests (title, duration_minutes) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pkg.getTitle());
            stmt.setInt(2, pkg.getDurationMinutes());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTest(Test pkg) {
        String sql = "UPDATE Tests SET title=?, duration_minutes=? WHERE test_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pkg.getTitle());
            stmt.setInt(2, pkg.getDurationMinutes());
            stmt.setInt(3, pkg.getPackageId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteTest(int testId) {
        String sql = "DELETE FROM Tests WHERE test_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, testId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
