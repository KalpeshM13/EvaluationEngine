package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Modify these basic attributes to match your local MySQL configuration
    private static final String URL = "jdbc:mysql://localhost:3306/evaluation_engine";
    private static final String USER = "[ROOT]";
    private static final String PASSWORD = "[PASSWORD]";

    private static Connection connection = null;

    // Private constructor to enforce Singleton pattern
    private DBConnection() {
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Ensure the driver is loaded properly (especially important in pure Eclipse
                // setup)
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection established successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found. Ensure mysql-connector-j is in the lib folder and Build Path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database. Check credentials and ensure MySQL is running.");
            e.printStackTrace();
        }
        return connection;
    }
}
