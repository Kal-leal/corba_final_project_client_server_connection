package server;

import WhatsTheWord.PlayerEntry;
import WhatsTheWord.UserActive;
import WhatsTheWord.UserInformation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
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

    protected PlayerEntry[] getTopPlayers() {
        List<PlayerEntry> players = new ArrayList<>();

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(
                        "SELECT u.username, l.games_played, l.wins, l.losses, l.last_played " +
                                "FROM leaderboard l JOIN users u ON l.user_id = u.user_id " +
                                "ORDER BY l.wins DESC, l.last_played DESC LIMIT 5"
                );
                ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) { // get all rows + join the user_id to the username from users table
                PlayerEntry p = new PlayerEntry();
                p.username = rs.getString("username");
                p.games_played = rs.getInt("games_played");
                p.wins = rs.getInt("wins");
                p.losses = rs.getInt("losses");
                p.last_played = rs.getString("last_played");
                players.add(p);
            }
        } catch (SQLException e) {
            System.err.println("SERVER ERROR: Failed to fetch leaderboard.");
            e.printStackTrace();
        }

        return players.toArray(new PlayerEntry[0]);
    }

    protected String registerNewUser(String username, String password) {
        String sqlCheck = "SELECT COUNT(*) FROM users WHERE username = ?";
        String sqlInsert = "INSERT INTO users (username, password, role, status) VALUES (?, ?, 'user', 'offline')";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement checkStmt = conn.prepareStatement(sqlCheck);
                PreparedStatement insertStmt = conn.prepareStatement(sqlInsert)
        ) {
            // Check for duplicates
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return "Username already exists";
            }

            // Proceed with insert
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            int rows = insertStmt.executeUpdate();

            if (rows > 0) {
                logger.info("User registered successfully: " + username);
                return "OK";
            } else {
                return "Failed to register user";
            }

        } catch (SQLException e) {
            logger.severe("Database error during registration for " + username + ": " + e.getMessage());
            return "Database error: " + e.getMessage();
        }
    }

    protected void updatePlayerStats(List<String> players, String winner) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            for (String username : players) {
                boolean isWinner = username.equals(winner);

                // Step 1: Get user_id from username
                int userId = -1;
                try (PreparedStatement getUserIdStmt = conn.prepareStatement(
                        "SELECT user_id FROM users WHERE username = ?")) {
                    getUserIdStmt.setString(1, username);
                    ResultSet rs = getUserIdStmt.executeQuery();
                    if (rs.next()) {
                        userId = rs.getInt("user_id");
                    } else {
                        System.out.println("Username not found: " + username);
                        continue; // skip if no such user
                    }
                    rs.close();
                }

                // Step 2: Insert or update leaderboard row using user_id
                try (PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO leaderboard (user_id, games_played, wins, losses, last_played) " +
                                "VALUES (?, 1, ?, ?, NOW()) " +
                                "ON DUPLICATE KEY UPDATE " +
                                "games_played = games_played + 1, " +
                                "wins = wins + ?, " +
                                "losses = losses + ?, " +
                                "last_played = NOW()")) {

                    stmt.setInt(1, userId);
                    stmt.setInt(2, isWinner ? 1 : 0);  // initial wins
                    stmt.setInt(3, isWinner ? 0 : 1);  // initial losses
                    stmt.setInt(4, isWinner ? 1 : 0);  // update wins
                    stmt.setInt(5, isWinner ? 0 : 1);  // update losses

                    stmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // or proper logging
        }
    }

    public String getUserRole(String username) {
        try (
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            PreparedStatement getUserRole = conn.prepareStatement(
                    "SELECT role FROM users WHERE username = ?")
        ) {
            getUserRole.setString(1, username);
            ResultSet rs = getUserRole.executeQuery();
            if (rs.next()) {
                String userId = rs.getString("role");
                rs.close();
                return userId;
            } else {
                System.out.println("Username not found: " + username);
                return null;
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    public UserInformation[] fetchAllUsers() {
        List<UserInformation> users = new ArrayList<>();

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(
                        "SELECT username, password, role, status FROM users"
                );
                ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) { // get all rows + join the user_id to the username from users table
                UserInformation u = new UserInformation();
                u.username = rs.getString("username");
                u.password = rs.getString("password");
                u.role = rs.getString("role");
                u.status = rs.getString("status");
                users.add(u);
            }
        } catch (SQLException e) {
            System.err.println("SERVER ERROR: Failed to fetch leaderboard.");
            e.printStackTrace();
        }
        return users.toArray(new UserInformation[0]);
    }

    public boolean createUser(String username, String password, String role) {
        String sql = "INSERT INTO users (username, password, role, status) VALUES (?, ?, ?, 'offline')";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean updateUser(String oldUsername, String newUsername, String newPassword, String newRole) {
        String sql = "UPDATE users SET username = ?, password = ?, role = ? WHERE username = ?";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, newUsername);
            stmt.setString(2, newPassword);
            stmt.setString(3, newRole);
            stmt.setString(4, oldUsername);
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }



    public boolean deleteUser(String username) {
        String sql = "DELETE FROM users WHERE username = ?";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, username);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

}
