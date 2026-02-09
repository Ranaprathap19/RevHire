package ui;

import java.util.Scanner;
import java.util.List;

import Model.User;
import Model.JobSeekerProfile;
import Model.Resume;
import Model.Job;
import Model.ApplicationDetails;
import Model.Notification;

import service.JobSeekerProfileService;
import service.ResumeService;
import service.JobService;
import service.ApplicationService;
import service.NotificationService;
import service.UserService;

public class JobSeekerDashboardUI {

    private final Scanner sc = new Scanner(System.in);

    public void showDashboard(User user) {

        if (user == null) {
            System.out.println("❌ Session expired. Please login again.");
            return;
        }

        JobSeekerProfileService profileService = new JobSeekerProfileService();
        ResumeService resumeService = new ResumeService();
        JobService jobService = new JobService();
        ApplicationService applicationService = new ApplicationService();
        NotificationService notificationService = new NotificationService();
        UserService userService = new UserService();

        int choice = -1;

        do {
            System.out.println("\n=== Job Seeker Dashboard ===");
            System.out.println("1. Create/Update Profile");
            System.out.println("2. Build Resume");
            System.out.println("3. Search Jobs");
            System.out.println("4. Apply for Job");
            System.out.println("5. View My Applications");
            System.out.println("6. Withdraw Application");
            System.out.println("7. View Notifications");
            System.out.println("8. Change Password");
            System.out.println("9. Logout");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                System.out.println("❌ Invalid input!");
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Education: ");
                    String edu = sc.nextLine();

                    System.out.print("Experience Years: ");
                    if (!sc.hasNextInt()) { sc.nextLine(); break; }
                    int exp = sc.nextInt(); sc.nextLine();

                    System.out.print("Skills: ");
                    String skills = sc.nextLine();

                    System.out.print("Certifications: ");
                    String cert = sc.nextLine();

                    System.out.print("Work Experience Details: ");
                    String workExp = sc.nextLine();

                    profileService.saveOrUpdateProfile(
                            new JobSeekerProfile(user.getUserId(), edu, exp, skills, cert, workExp));
                    break;

                case 2:
                    System.out.print("Objective: ");
                    String obj = sc.nextLine();

                    System.out.print("Education Details: ");
                    String eduRes = sc.nextLine();

                    System.out.print("Experience Summary: ");
                    String expRes = sc.nextLine();

                    System.out.print("Skills: ");
                    String skillsRes = sc.nextLine();

                    System.out.print("Projects: ");
                    String proj = sc.nextLine();

                    resumeService.saveOrUpdateResume(
                            new Resume(user.getUserId(), obj, eduRes, expRes, skillsRes, proj));
                    break;

                case 3:
                    System.out.print("Role: ");
                    String role = sc.nextLine();

                    System.out.print("Location: ");
                    String location = sc.nextLine();

                    System.out.print("Max Experience: ");
                    if (!sc.hasNextInt()) { sc.nextLine(); break; }
                    int searchExp = sc.nextInt();

                    System.out.print("Min Salary: ");
                    int minSalary = sc.nextInt();

                    System.out.print("Max Salary: ");
                    int maxSalary = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Company Name: ");
                    String company = sc.nextLine();

                    System.out.print("Job Type: ");
                    String jobType = sc.nextLine();

                    List<Job> jobs = jobService.searchJobs(role, location, searchExp, minSalary, maxSalary, company, jobType);

                    if (jobs.isEmpty()) System.out.println("No jobs found.");
                    else for (Job job : jobs) {
                        System.out.println("-------------------------------");
                        System.out.println("Job ID: " + job.getJobId());
                        System.out.println("Title: " + job.getTitle());
                        System.out.println("Skills: " + job.getSkills());
                        System.out.println("Location: " + job.getLocation());
                        System.out.println("Salary: " + job.getSalaryMin() + " - " + job.getSalaryMax());
                    }
                    break;

                case 4:
                    System.out.print("Enter Job ID: ");
                    if (!sc.hasNextInt()) { sc.nextLine(); break; }
                    int jobId = sc.nextInt(); sc.nextLine();

                    System.out.print("Cover Letter: ");
                    String cover = sc.nextLine();

                    applicationService.applyForJob(jobId, user.getUserId(), cover);
                    break;

                case 5:
                    List<ApplicationDetails> apps = applicationService.getMyApplications(user.getUserId());
                    if (apps.isEmpty()) System.out.println("No applications found.");
                    else for (ApplicationDetails app : apps) {
                        System.out.println("-----------------------");
                        System.out.println("Application ID: " + app.getApplicationId());
                        System.out.println("Job Title: " + app.getJobTitle());
                        System.out.println("Status: " + app.getStatus());
                        System.out.println("Applied Date: " + app.getAppliedDate());
                    }
                    break;

                case 6:
                    System.out.print("Application ID: ");
                    if (!sc.hasNextInt()) { sc.nextLine(); break; }
                    int appId = sc.nextInt(); sc.nextLine();

                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    applicationService.withdrawApplication(appId, reason);
                    break;

                case 7:
                    List<Notification> notes = notificationService.getUserNotifications(user.getUserId());
                    if (notes.isEmpty()) System.out.println("No notifications.");
                    else {
                        for (Notification n : notes) {
                            System.out.println("----------------------------");
                            System.out.println(n.getMessage());
                            System.out.println("Date: " + n.getCreatedAt());
                        }
                        notificationService.markNotificationsRead(user.getUserId());
                    }
                    break;

                case 8:
                    System.out.print("Current Password: ");
                    String current = sc.nextLine();

                    System.out.print("New Password: ");
                    String newPass = sc.nextLine();

                    userService.changePassword(user.getUserId(), current, newPass);
                    break;

                case 9:
                    System.out.println("Logged out successfully!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);
    }
}
