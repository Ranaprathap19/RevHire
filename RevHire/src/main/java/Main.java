import java.util.Scanner;
import ui.JobSeekerUI;
import ui.EmployerUI;
import ui.LoginUI;
import service.ForgotPasswordService;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;
        ForgotPasswordService fpService = new ForgotPasswordService();

        do {
            System.out.println("\n=== RevHire Job Portal ===");
            System.out.println("1. Register Job Seeker");
            System.out.println("2. Register Employer");
            System.out.println("3. Login");
            System.out.println("4. Forgot Password");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                sc.nextLine();
                System.out.println("❌ Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    new JobSeekerUI().showMenu();
                    break;

                case 2:
                    new EmployerUI().showMenu();
                    break;

                // ✅ DIRECT LOGIN (NO LOGIN MENU AGAIN)
                case 3:
                    new LoginUI().login();
                    break;

                // ✅ FORGOT PASSWORD FLOW
                case 4:
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine().trim();

                    String question = fpService.getSecurityQuestion(email);

                    if (question == null) {
                        System.out.println("❌ Email not found!");
                        break;
                    }

                    System.out.println("Security Question: " + question);

                    System.out.print("Answer: ");
                    String answer = sc.nextLine();

                    System.out.print("New Password (min 6 chars, include number): ");
                    String newPassword = sc.nextLine();

                    fpService.resetPassword(email, answer, newPassword);
                    break;

                case 5:
                    System.out.println("Thank you for using RevHire!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 5);
    }
}
