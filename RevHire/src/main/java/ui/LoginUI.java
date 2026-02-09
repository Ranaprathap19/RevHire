package ui;

import java.util.Scanner;
import Model.User;
import service.UserService;

public class LoginUI {

    private final Scanner sc = new Scanner(System.in);
    private final UserService userService = new UserService();

    // ✅ DIRECT LOGIN (NO MENU)
    public void login() {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = userService.loginUser(email, password);

        if (user == null) {
            System.out.println("❌ Invalid email or password!");
            return;
        }

        System.out.println("✅ Login Successful! Welcome " + user.getName());

        String role = user.getRole().trim();

        // 🔹 Route to correct dashboard
        if (role.equalsIgnoreCase("JOB_SEEKER")) {
            new JobSeekerDashboardUI().showDashboard(user);
        }
        else if (role.equalsIgnoreCase("EMPLOYER")) {
            new EmployerDashboardUI(user.getUserId()).showMenu();
        }
        else {
            System.out.println("❌ Unknown role. Contact admin.");
        }
    }
}
