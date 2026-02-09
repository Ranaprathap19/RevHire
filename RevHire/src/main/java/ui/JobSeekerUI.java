package ui;

import java.util.Scanner;
import Model.JobSeeker;
import Model.User;
import service.JobSeekerService;

public class JobSeekerUI {

	private final Scanner sc = new Scanner(System.in);

	public void showMenu() {

		JobSeekerService service = new JobSeekerService();

		System.out.println("=== Job Seeker Registration ===");

		String name;
		while (true) {
			System.out.print("Name: ");
			name = sc.nextLine().trim();
			if (name.matches("[A-Za-z ]+")) break;
			System.out.println("❌ Name must contain only letters!");
		}

		String email;
		while (true) {
			System.out.print("Email: ");
			email = sc.nextLine().trim();
			if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) break;
			System.out.println("❌ Invalid email format!");
		}

		String pass;
		while (true) {
			System.out.print("Password (min 6 chars, at least 1 number): ");
			pass = sc.nextLine().trim();
			if (pass.length() >= 6 && pass.matches(".*\\d.*")) break;
			System.out.println("❌ Weak password!");
		}

		String phone;
		while (true) {
			System.out.print("Phone (10 digits): ");
			phone = sc.nextLine().trim();
			if (phone.matches("\\d{10}")) break;
			System.out.println("❌ Invalid phone number!");
		}

		// 🔹 Security Question Selection
		String question = "";
		while (true) {
			System.out.println("\nChoose Security Question:");
			System.out.println("1. Your first school?");
			System.out.println("2. Your pet name?");
			System.out.println("3. Your favorite teacher?");
			System.out.print("Enter choice (1-3): ");

			if (sc.hasNextInt()) {
				int qChoice = sc.nextInt();
				sc.nextLine();

				if (qChoice == 1) { question = "Your first school?"; break; }
				if (qChoice == 2) { question = "Your pet name?"; break; }
				if (qChoice == 3) { question = "Your favorite teacher?"; break; }
			} else {
				sc.nextLine();
			}
			System.out.println("❌ Invalid choice!");
		}

		System.out.print("Answer: ");
		String answer = sc.nextLine().trim();

		// ⭐ REGISTER + GET USER BACK
		User user = service.register(new JobSeeker(name, email, pass, phone, question, answer));

		// ⭐ AUTO LOGIN → OPEN DASHBOARD
		if (user != null) {
			System.out.println("🎉 Registration successful! Logging you in...");
			new JobSeekerDashboardUI().showDashboard(user);
		}
	}
}
