package service;

import dao.UserDAO;
import Model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserService {

    private static final Logger logger = LogManager.getLogger(UserService.class);
    private final UserDAO dao = new UserDAO();

    // ================= EMAIL VALIDATION =================
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    }

    // ================= LOGIN =================
    public User loginUser(String email, String password) {

        logger.info("Login request received");

        if (email == null || email.trim().isEmpty()) {
            logger.warn("Login validation failed: Email is empty");
            return null;
        }

        if (!isValidEmail(email.trim())) {
            logger.warn("Login validation failed: Invalid email format");
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            logger.warn("Login validation failed: Password is empty for email={}", email);
            return null;
        }

        try {
            User user = dao.login(email.trim(), password);

            if (user == null) {
                logger.warn("Authentication failed for email={}", email);
            } else {
                logger.info("Authentication successful | userId={} | role={}",
                        user.getUserId(), user.getRole());
            }

            return user;

        } catch (Exception e) {
            logger.error("Unexpected error during login process for email={}", email, e);
            return null;
        }
    }

    // ================= CHANGE PASSWORD =================
    public void changePassword(int userId, String currentPass, String newPass) {

        logger.info("Password change request received for userId={}", userId);

        try {

            if (currentPass == null || currentPass.isEmpty()) {
                logger.warn("Password change rejected: Current password missing | userId={}", userId);
                return;
            }

            if (!dao.verifyCurrentPassword(userId, currentPass)) {
                logger.warn("Password change rejected: Incorrect current password | userId={}", userId);
                return;
            }

            if (newPass == null || newPass.length() < 6 || !newPass.matches(".*\\d.*")) {
                logger.warn("Password change rejected: Weak new password | userId={}", userId);
                return;
            }

            if (dao.changePassword(userId, newPass)) {
                logger.info("Password changed successfully | userId={}", userId);
            } else {
                logger.error("Password update failed at DAO layer | userId={}", userId);
            }

        } catch (Exception e) {
            logger.error("Unexpected error while changing password | userId={}", userId, e);
        }
    }
}
