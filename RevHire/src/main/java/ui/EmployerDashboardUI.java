package ui;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import Model.Job;
import Model.ApplicationDetails;
import Model.Notification;
import Model.Employer;

import service.JobService;
import service.ApplicationService;
import service.EmployerService;
import service.NotificationService;
import service.UserService;

public class EmployerDashboardUI {

    private int employerId;
    private final Scanner sc = new Scanner(System.in);

    private final JobService jobService = new JobService();
    private final ApplicationService appService = new ApplicationService();
    private final EmployerService employerService = new EmployerService();
    private final NotificationService notificationService = new NotificationService();
    private final UserService userService = new UserService();

    public EmployerDashboardUI(int employerId) {
        this.employerId = employerId;
    }

    public void showMenu() {

        int choice = 0;

        do {
            System.out.println("\n=== Employer Dashboard ===");
            System.out.println("1. Post Job");
            System.out.println("2. View Applicants");
            System.out.println("3. Filter Applicants");
            System.out.println("4. Shortlist Candidate");
            System.out.println("5. Reject Candidate");
            System.out.println("6. View My Jobs");
            System.out.println("7. Edit Job");
            System.out.println("8. Close Job");
            System.out.println("9. Reopen Job");
            System.out.println("10. Delete Job");
            System.out.println("11. View Notifications");
            System.out.println("12. Update Company Profile");
            System.out.println("13. Change Password");
            System.out.println("14. Logout");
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
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Skills: ");
                    String skills = sc.nextLine();

                    System.out.print("Experience Required: ");
                    int exp = sc.nextInt(); sc.nextLine();

                    System.out.print("Education Required: ");
                    String edu = sc.nextLine();

                    System.out.print("Location: ");
                    String location = sc.nextLine();

                    System.out.print("Salary Min: ");
                    int min = sc.nextInt();

                    System.out.print("Salary Max: ");
                    int max = sc.nextInt(); sc.nextLine();

                    System.out.print("Job Type: ");
                    String type = sc.nextLine();

                    System.out.print("Deadline (days from today): ");
                    int days = sc.nextInt(); sc.nextLine();

                    Date deadline = new Date(System.currentTimeMillis() + (days * 86400000L));

                    jobService.postJob(new Job(employerId, title, desc, skills, exp, edu,
                            location, min, max, type, deadline));

                    System.out.println("Job Posted Successfully...");
                    break;

                case 2:
                    List<ApplicationDetails> applicants =
                            appService.getApplicantsByJob(employerId);

                    if (applicants.isEmpty()) {
                        System.out.println("No applicants found.");
                    } else {
                        for (ApplicationDetails a : applicants) {
                            System.out.println("---------------------------");
                            System.out.println("Application ID: " + a.getApplicationId());
                            System.out.println("Name: " + a.getCandidateName());
                            System.out.println("Skills: " + a.getSkills());
                            System.out.println("Status: " + a.getStatus());
                        }
                    }
                    break;

                case 3:
                    appService.filterApplicantsUI(employerId);
                    break;

                case 4:
                    System.out.print("Application ID to shortlist: ");
                    appService.updateApplicationStatus(sc.nextInt(), "SHORTLISTED");
                    sc.nextLine();
                    break;

                case 5:
                    System.out.print("Application ID to reject: ");
                    appService.updateApplicationStatus(sc.nextInt(), "REJECTED");
                    sc.nextLine();
                    break;

                case 6:
                    List<Job> jobs = jobService.getJobsByEmployer(employerId);
                    if (jobs.isEmpty()) System.out.println("No jobs posted.");
                    else for (Job j : jobs) {
                        System.out.println("---------------------------");
                        System.out.println("Job ID: " + j.getJobId());
                        System.out.println("Title: " + j.getTitle());
                        System.out.println("Status: " + j.getStatus());
                        System.out.println("Applications: " +
                                jobService.getJobApplicationsCount(j.getJobId()));
                    }
                    break;

                case 7:
                    System.out.print("Enter Job ID to edit: ");
                    int editId = sc.nextInt(); sc.nextLine();
                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("New Description: ");
                    String newDesc = sc.nextLine();
                    System.out.print("New Skills: ");
                    String newSkills = sc.nextLine();
                    System.out.print("New Experience Required: ");
                    int newExp = sc.nextInt(); sc.nextLine();
                    System.out.print("New Education Required: ");
                    String newEdu = sc.nextLine();
                    System.out.print("New Location: ");
                    String newLoc = sc.nextLine();
                    System.out.print("New Salary Min: ");
                    int newMin = sc.nextInt();
                    System.out.print("New Salary Max: ");
                    int newMax = sc.nextInt(); sc.nextLine();
                    System.out.print("New Job Type: ");
                    String newType = sc.nextLine();
                    System.out.print("New Deadline (days from today): ");
                    int newDays = sc.nextInt(); sc.nextLine();

                    Date newDeadline = new Date(System.currentTimeMillis() + (newDays * 86400000L));

                    Job updatedJob = new Job(editId, employerId, newTitle, newDesc, newSkills,
                            newExp, newEdu, newLoc, newMin, newMax, newType, newDeadline);

                    jobService.updateJob(updatedJob);
                    break;

                case 8:
                    System.out.print("Enter Job ID to CLOSE: ");
                    if (jobService.closeJob(sc.nextInt(), employerId))
                        System.out.println("🔴 Job closed successfully!");
                    else
                        System.out.println("❌ Close job failed!");
                    sc.nextLine();
                    break;

                case 9:
                    System.out.print("Enter Job ID to REOPEN: ");
                    if (jobService.reopenJob(sc.nextInt(), employerId))
                        System.out.println("🟢 Job reopened successfully!");
                    else
                        System.out.println("❌ Reopen job failed!");
                    sc.nextLine();
                    break;

                case 10:
                    System.out.print("Enter Job ID to DELETE: ");
                    if (jobService.deleteJob(sc.nextInt(), employerId))
                        System.out.println("🗑 Job deleted!");
                    else
                        System.out.println("❌ Delete failed!");
                    sc.nextLine();
                    break;

                case 11:
                    List<Notification> notes = notificationService.getNotifications(employerId);
                    if (notes.isEmpty()) System.out.println("🔔 No notifications.");
                    else for (Notification n : notes) {
                        System.out.println("----------------------");
                        System.out.println(n.getMessage());
                        System.out.println("Date: " + n.getCreatedAt());
                    }
                    break;

                // ⭐⭐⭐ FIXED PROFILE UPDATE ⭐⭐⭐
                case 12:
                    System.out.println("\n------ Update Company Profile ------");

                    Employer emp = new Employer();

                    System.out.print("Company Name: ");
                    emp.setCompanyName(sc.nextLine());

                    System.out.print("Industry: ");
                    emp.setIndustry(sc.nextLine());

                    System.out.print("Company Size: ");
                    emp.setCompanySize(sc.nextLine());

                    System.out.print("Description: ");
                    emp.setCompanyDescription(sc.nextLine());

                    System.out.print("Website: ");
                    emp.setWebsite(sc.nextLine());

                    System.out.print("Location: ");
                    emp.setLocation(sc.nextLine());

                    employerService.updateCompanyProfile(employerId, emp);
                    break;

                case 13:
                    System.out.print("Current Password: ");
                    String current = sc.nextLine();
                    System.out.print("New Password: ");
                    String newPass = sc.nextLine();
                    employerService.changePassword(employerId, current, newPass);
                    break;

                case 14:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 14);
    }
}
