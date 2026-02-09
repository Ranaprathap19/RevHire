package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    private static final String USERNAME = "revhire";
    private static final String PASSWORD = "revhire";

    static {
        try {
            // 🔹 Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("❌ Oracle JDBC Driver not found!", e);
        }
    }

    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException("❌ Database connection failed: " + e.getMessage(), e);
        }
    }
}
