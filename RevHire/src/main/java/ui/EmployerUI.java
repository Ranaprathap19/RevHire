package ui;

import java.util.Scanner;
import Model.Employer;
import Model.User;
import service.EmployerService;

public class EmployerUI {

    private final Scanner sc = new Scanner(System.in);

    public void showMenu() {

        EmployerService service = new EmployerService();

        System.out.println("=== Employer Registration ===");

        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Password: ");
        String pass = sc.nextLine().trim();

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        System.out.print("Company Name: ");
        String companyName = sc.nextLine().trim();

        System.out.print("Industry: ");
        String industry = sc.nextLine().trim();

        System.out.print("Company Size: ");
        String companySize = sc.nextLine().trim();

        System.out.print("Company Description: ");
        String companyDesc = sc.nextLine().trim();

        System.out.print("Website: ");
        String website = sc.nextLine().trim();

        System.out.print("Location: ");
        String location = sc.nextLine().trim();

        System.out.print("Security Question: ");
        String secQ = sc.nextLine().trim();

        System.out.print("Security Answer: ");
        String secA = sc.nextLine().trim();

        // 🔹 UI Validation
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()
                || phone.isEmpty() || companyName.isEmpty() || location.isEmpty()) {
            System.out.println("❌ Required fields missing!");
            return;
        }

        Employer emp = new Employer(
                name, email, pass, phone,
                companyName, industry, companySize,
                companyDesc, website, location,
                secQ, secA
        );

        // ⭐ STEP-3 → Auto Login
        User user = service.register(emp);

        if (user != null) {
            System.out.println("🎉 Registration successful! Logging you in...");
            new EmployerDashboardUI(user.getUserId()).showMenu();
        }
    }
}
