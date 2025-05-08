package src.server;

import WhatsTheWord.UserActive;

import java.sql.*;
import java.util.logging.Logger;

public class WhatsTheWordDatabaseHelper {
    private final String DB_URL = "jdbc:mysql://localhost:3306/whatstheword";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "";

    private static final Logger logger = Logger.getLogger(WhatsTheWordDatabaseHelper.class.getName());

    public WhatsTheWordDatabaseHelper() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            logger.info("JDBC Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            logger.severe("JDBC Driver not found.");
            e.printStackTrace();
        }
    }

    protected void setAllUsersOffline() {
        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement("UPDATE users SET status = 'offline'")
        ) {
            int affectedRows = stmt.executeUpdate();
            logger.info("All users set to offline on server startup. Rows affected: " + affectedRows);
        } catch (SQLException e) {
            logger.severe("Failed to set users offline.");
            e.printStackTrace();
        }
    }

    protected boolean validateUserFromDB(String username, String password) throws UserActive {
        boolean isValid = false;

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(
                        "SELECT * FROM users WHERE username = ? AND password = ?"
                )
        ) {
            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("status");
                    if ("online".equalsIgnoreCase(status)) {
                        logger.warning("Validation failed: " + username + " is already marked online.");
                        throw new UserActive("User is already online.");
                    }
                    isValid = true;
                    logger.fine("Credentials valid for: " + username);
                } else {
                    logger.fine("No matching user found for credentials: " + username);
                }
            }
        } catch (SQLException e) {
            logger.severe("Failed to validate user credentials for " + username);
            e.printStackTrace();
        }

        return isValid;
    }

    protected void updateUserStatus(String username, String status) {
        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(
                        "UPDATE users SET status = ? WHERE username = ?"
                )
        ) {
            stmt.setString(1, status);
            stmt.setString(2, username);
            int rows = stmt.executeUpdate();
            logger.info("Updated status for " + username + " to " + status + ". Rows affected: " + rows);
        } catch (SQLException e) {
            logger.severe("Failed to update user status for " + username);
            e.printStackTrace();
        }
    }
}
