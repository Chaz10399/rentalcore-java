package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/test_db";
    private static final String USER = "root"; // Default in XAMPP
    private static final String PASSWORD = ""; // XAMPP default has no password

    // Method to establish a database connection
    public static Connection getConnection() {
        try {
            // Connect to MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Database connected successfully!");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed!");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found!", e);
        }
    }
}
