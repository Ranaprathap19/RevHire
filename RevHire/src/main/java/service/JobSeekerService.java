package service;

import dao.JobSeekerDAO;
import dao.UserDAO;
import Model.JobSeeker;
import Model.User;

public class JobSeekerService {

    private final JobSeekerDAO dao = new JobSeekerDAO();
    private final UserDAO userDAO = new UserDAO();

    // 🔹 REGISTER + AUTO LOGIN
    public User register(JobSeeker js) {

        if (js == null) {
            System.out.println("❌ Registration data missing!");
            return null;
        }

        if (js.getEmail() == null || js.getEmail().trim().isEmpty()) {
            System.out.println("❌ Email required!");
            return null;
        }

        if (userDAO.emailExists(js.getEmail())) {
            System.out.println("❌ Email already registered! Please login.");
            return null;
        }

        if (js.getName() == null || js.getName().trim().isEmpty()) {
            System.out.println("❌ Name required!");
            return null;
        }

        if (js.getPassword() == null || js.getPassword().length() < 6 || !js.getPassword().matches(".*\\d.*")) {
            System.out.println("❌ Password must be at least 6 characters and contain a number!");
            return null;
        }

        if (js.getPhone() == null || !js.getPhone().matches("\\d{10}")) {
            System.out.println("❌ Phone must be 10 digits!");
            return null;
        }

        boolean success = dao.registerJobSeeker(js);

        if (!success) {
            System.out.println("❌ Registration failed. Try again.");
            return null;
        }

        System.out.println("✅ Job Seeker registered successfully!");

        // ⭐ AUTO LOGIN AFTER REGISTRATION
        return userDAO.login(js.getEmail(), js.getPassword());
    }
}
