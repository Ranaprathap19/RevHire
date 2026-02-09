package service;

import dao.EmployerDAO;
import dao.UserDAO;
import Model.Employer;
import Model.User;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EmployerService {

    private static final Logger logger = LogManager.getLogger(EmployerService.class);

    private final EmployerDAO dao = new EmployerDAO();
    private final UserDAO userDAO = new UserDAO();

    // ================= REGISTER + AUTO LOGIN =================
    public User register(Employer emp) {

        logger.info("Employer registration request received");

        if (emp == null) {
            logger.error("Registration failed — employer object null");
            System.out.println("❌ Employer data missing!");
            return null;
        }

        if (isEmpty(emp.getName())) {
            logger.warn("Registration failed — name missing");
            System.out.println("❌ Name required!");
            return null;
        }

        if (isEmpty(emp.getEmail())) {
            logger.warn("Registration failed — email missing");
            System.out.println("❌ Email required!");
            return null;
        }

        if (!emp.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            logger.warn("Registration failed — invalid email format: {}", emp.getEmail());
            System.out.println("❌ Invalid email format!");
            return null;
        }

        if (userDAO.emailExists(emp.getEmail().trim())) {
            logger.warn("Registration blocked — duplicate email: {}", emp.getEmail());
            System.out.println("❌ Email already registered!");
            return null;
        }

        if (emp.getPassword() == null || emp.getPassword().length() < 6 || !emp.getPassword().matches(".*\\d.*")) {
            logger.warn("Registration failed — weak password for {}", emp.getEmail());
            System.out.println("❌ Weak password! (Min 6 chars + 1 number)");
            return null;
        }

        if (emp.getPhone() == null || !emp.getPhone().matches("\\d{10}")) {
            logger.warn("Registration failed — invalid phone number");
            System.out.println("❌ Phone must be 10 digits!");
            return null;
        }

        // 🔥 COMPANY PROFILE VALIDATIONS (PREVENT ORA-01400)
        if (isEmpty(emp.getCompanyName())) {
            logger.warn("Registration failed — company name missing");
            System.out.println("❌ Company name required!");
            return null;
        }

        if (isEmpty(emp.getIndustry())) {
            logger.warn("Registration failed — industry missing");
            System.out.println("❌ Industry required!");
            return null;
        }

        if (isEmpty(emp.getCompanySize())) {
            logger.warn("Registration failed — company size missing");
            System.out.println("❌ Company size required!");
            return null;
        }

        if (isEmpty(emp.getLocation())) {
            logger.warn("Registration failed — location missing");
            System.out.println("❌ Location required!");
            return null;
        }

        // ⭐ Register in DB
        if (!dao.registerEmployer(emp)) {
            logger.error("Employer DB registration failed for {}", emp.getEmail());
            System.out.println("❌ Registration failed!");
            return null;
        }

        logger.info("Employer registered successfully: {}", emp.getEmail());
        System.out.println("🎉 Employer registered successfully!");

        // ⭐ Auto login
        return userDAO.login(emp.getEmail(), emp.getPassword());
    }

    // ================= UPDATE COMPANY PROFILE =================
    public void updateCompanyProfile(int employerId, Employer emp) {

        logger.info("Company profile update requested for employerId={}", employerId);

        if (emp == null) {
            logger.warn("Profile update failed — data missing");
            System.out.println("❌ Profile data missing!");
            return;
        }

        emp.setEmployerId(employerId);

        if (isEmpty(emp.getCompanyName())) {
            logger.warn("Profile update failed — company name missing");
            System.out.println("❌ Company name required!");
            return;
        }

        if (isEmpty(emp.getLocation())) {
            logger.warn("Profile update failed — location missing");
            System.out.println("❌ Location required!");
            return;
        }

        if (dao.updateCompanyProfile(emp)) {
            logger.info("Company profile updated for employerId={}", employerId);
            System.out.println("✅ Company profile updated!");
        } else {
            logger.error("Company profile update failed for employerId={}", employerId);
            System.out.println("❌ Update failed.");
        }
    }

    // ================= CHANGE PASSWORD =================
    public void changePassword(int employerId, String currentPass, String newPass) {

        logger.info("Password change request for employerId={}", employerId);

        if (!userDAO.verifyCurrentPassword(employerId, currentPass)) {
            logger.warn("Password change failed — wrong current password");
            System.out.println("❌ Current password incorrect!");
            return;
        }

        if (newPass == null || newPass.length() < 6 || !newPass.matches(".*\\d.*")) {
            logger.warn("Password change failed — weak password");
            System.out.println("❌ Weak password (min 6 chars + 1 number)");
            return;
        }

        if (userDAO.changePassword(employerId, newPass)) {
            logger.info("Password changed successfully for employerId={}", employerId);
            System.out.println("✅ Password changed successfully!");
        } else {
            logger.error("Password change DB update failed");
            System.out.println("❌ Password update failed.");
        }
    }

    // ================= HELPER =================
    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
