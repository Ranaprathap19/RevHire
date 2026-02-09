package dao;

import Model.User;
import util.DBConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    private static final Logger logger = LogManager.getLogger(UserDAO.class);

    // =====================================
    // 🔹 REGISTER USER
    // =====================================
    public boolean register(User user) {

        String sql = "INSERT INTO USERS (NAME, EMAIL, PASSWORD, ROLE, PHONE, SECURITY_QUESTION, SECURITY_ANSWER) VALUES (?, ?, ?, ?, ?, ?, ?)";

        logger.info("User registration attempt for email={}", user.getEmail());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setString(5, user.getPhone());
            ps.setString(6, user.getSecurityQuestion());
            ps.setString(7, user.getSecurityAnswer());

            boolean success = ps.executeUpdate() > 0;

            if (success)
                logger.info("User registered successfully email={}", user.getEmail());
            else
                logger.warn("User registration failed email={}", user.getEmail());

            return success;

        } catch (Exception e) {
            logger.error("Database error during user registration email={}", user.getEmail(), e);
        }
        return false;
    }

    // =====================================
    // 🔹 CHECK EMAIL EXISTS
    // =====================================
    public boolean emailExists(String email) {

        String sql = "SELECT 1 FROM USERS WHERE EMAIL=?";
        logger.debug("Checking email existence email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            logger.error("Error checking email existence email={}", email, e);
        }
        return false;
    }

    // =====================================
    // 🔹 LOGIN
    // =====================================
    public User login(String email, String password) {

        String sql = "SELECT USER_ID, NAME, EMAIL, ROLE FROM USERS WHERE EMAIL=? AND PASSWORD=?";

        logger.info("Login attempt email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    logger.info("Login successful email={}", email);

                    User user = new User();
                    user.setUserId(rs.getInt("USER_ID"));
                    user.setName(rs.getString("NAME"));
                    user.setEmail(rs.getString("EMAIL"));
                    user.setRole(rs.getString("ROLE"));
                    return user;
                }
            }

            logger.warn("Login failed email={}", email);

        } catch (Exception e) {
            logger.error("Database error during login email={}", email, e);
        }
        return null;
    }

    // =====================================
    // 🔹 VERIFY CURRENT PASSWORD
    // =====================================
    public boolean verifyCurrentPassword(int userId, String currentPass) {

        String sql = "SELECT 1 FROM USERS WHERE USER_ID=? AND PASSWORD=?";
        logger.debug("Verifying current password userId={}", userId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, currentPass);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            logger.error("Error verifying password userId={}", userId, e);
        }
        return false;
    }

    // =====================================
    // 🔹 CHANGE PASSWORD
    // =====================================
    public boolean changePassword(int userId, String newPass) {

        String sql = "UPDATE USERS SET PASSWORD=? WHERE USER_ID=?";
        logger.info("Password change requested userId={}", userId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPass);
            ps.setInt(2, userId);

            boolean updated = ps.executeUpdate() > 0;

            if (updated)
                logger.info("Password updated successfully userId={}", userId);
            else
                logger.warn("Password update failed userId={}", userId);

            return updated;

        } catch (Exception e) {
            logger.error("Error changing password userId={}", userId, e);
        }
        return false;
    }

    // =====================================
    // 🔹 GET SECURITY QUESTION
    // =====================================
    public String getSecurityQuestion(String email) {

        String sql = "SELECT SECURITY_QUESTION FROM USERS WHERE EMAIL=?";
        logger.debug("Fetching security question email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString(1);
            }

        } catch (Exception e) {
            logger.error("Error fetching security question email={}", email, e);
        }
        return null;
    }

    // =====================================
    // 🔹 VALIDATE SECURITY ANSWER
    // =====================================
    public boolean validateSecurityAnswer(String email, String answer) {

        String sql = "SELECT 1 FROM USERS WHERE EMAIL=? AND LOWER(SECURITY_ANSWER)=LOWER(?)";
        logger.debug("Validating security answer email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, answer);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            logger.error("Error validating security answer email={}", email, e);
        }
        return false;
    }

    // =====================================
    // 🔹 UPDATE PASSWORD USING EMAIL
    // =====================================
    public boolean updatePassword(String email, String newPass) {

        String sql = "UPDATE USERS SET PASSWORD=? WHERE EMAIL=?";
        logger.info("Password reset via forgot-password email={}", email);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPass);
            ps.setString(2, email);

            boolean updated = ps.executeUpdate() > 0;

            if (updated)
                logger.info("Password reset successful email={}", email);
            else
                logger.warn("Password reset failed email={}", email);

            return updated;

        } catch (Exception e) {
            logger.error("Error resetting password email={}", email, e);
        }
        return false;
    }
}
