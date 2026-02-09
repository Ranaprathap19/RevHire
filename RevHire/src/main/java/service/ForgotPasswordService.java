package service;

import dao.UserDAO;

public class ForgotPasswordService {

    private final UserDAO dao = new UserDAO();

    // 🔹 GET SECURITY QUESTION
    public String getSecurityQuestion(String email) {

        if (email == null || email.trim().isEmpty()) {
            System.out.println("❌ Email required.");
            return null;
        }

        String question = dao.getSecurityQuestion(email);

        if (question == null) {
            System.out.println("❌ No account found with this email.");
            return null;
        }

        return question;
    }

    // 🔹 RESET PASSWORD FLOW
    public void resetPassword(String email, String answer, String newPassword) {

        if (email == null || email.trim().isEmpty()) {
            System.out.println("❌ Email required.");
            return;
        }

        if (answer == null || answer.trim().isEmpty()) {
            System.out.println("❌ Security answer required.");
            return;
        }

        if (!dao.validateSecurityAnswer(email, answer)) {
            System.out.println("❌ Incorrect security answer!");
            return;
        }

        if (newPassword == null || newPassword.length() < 6 || !newPassword.matches(".*\\d.*")) {
            System.out.println("❌ Password must be at least 6 characters and contain a number.");
            return;
        }

        if (dao.updatePassword(email, newPassword)) {
            System.out.println("✅ Password reset successfully!");
        } else {
            System.out.println("❌ Failed to update password.");
        }
    }
}
