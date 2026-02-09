package service;

import dao.ApplicationDAO;
import dao.NotificationDAO;
import Model.ApplicationDetails;
import Model.Applications;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Scanner;

public class ApplicationService {

    private static final Logger logger = LogManager.getLogger(ApplicationService.class);

    private final ApplicationDAO dao = new ApplicationDAO();
    private final NotificationDAO notificationDAO = new NotificationDAO();
    private final Scanner sc = new Scanner(System.in);

    // ================= APPLY JOB =================
    public void applyForJob(int jobId, int seekerId, String coverLetter) {

        logger.info("Job apply request | seekerId={} | jobId={}", seekerId, jobId);

        try {
            if (!dao.jobExists(jobId)) {
                logger.warn("Apply rejected — job not found or closed | jobId={}", jobId);
                System.out.println("❌ Job not found or closed!");
                return;
            }

            int resumeId = dao.getResumeId(seekerId);
            if (resumeId == -1) {
                logger.warn("Apply rejected — resume missing | seekerId={}", seekerId);
                System.out.println("❌ Build resume first!");
                return;
            }

            if (dao.alreadyApplied(jobId, seekerId)) {
                logger.warn("Duplicate apply blocked | seekerId={} | jobId={}", seekerId, jobId);
                System.out.println("❌ Already applied!");
                return;
            }

            dao.applyJob(new Applications(jobId, seekerId, resumeId,
                    coverLetter == null ? "" : coverLetter));

            logger.info("Application saved | seekerId={} | jobId={}", seekerId, jobId);

            int employerId = dao.getEmployerIdByJob(jobId);
            if (employerId > 0) {
                notificationDAO.addNotification(employerId,
                        "New application received for Job ID " + jobId);
                logger.info("Employer notified | employerId={} | jobId={}", employerId, jobId);
            }

            System.out.println("✅ Applied successfully!");

        } catch (Exception e) {
            logger.error("Unexpected error during job application", e);
        }
    }

    // ================= UPDATE STATUS =================
    public void updateApplicationStatus(int applicationId, String status) {

        String newStatus = status.toUpperCase();

        if (!(newStatus.equals("SHORTLISTED") ||
                newStatus.equals("REJECTED") ||
                newStatus.equals("WITHDRAWN") ||
                newStatus.equals("APPLIED"))) {

            System.out.println("❌ Invalid status!");
            logger.warn("Invalid status update attempt | status={}", status);
            return;
        }

        logger.info("Application status update | applicationId={} | newStatus={}", applicationId, newStatus);

        try {
            dao.updateApplicationStatus(applicationId, newStatus);

            int jobId = dao.getJobIdByApplication(applicationId);
            int seekerId = dao.getSeekerIdByApplication(applicationId);

            if (seekerId > 0) {
                notificationDAO.addNotification(seekerId,
                        "Your application for Job ID " + jobId + " is " + newStatus);
            }

            System.out.println("✅ Status updated!");

        } catch (Exception e) {
            logger.error("Error updating application status", e);
        }
    }

    // ================= VIEW APPLICANTS =================
    public List<ApplicationDetails> getApplicantsByJob(int jobId) {
        logger.info("Fetching applicants | jobId={}", jobId);
        return dao.getApplicationsByJob(jobId);
    }

    // ================= FILTER APPLICANTS =================
    public void filterApplicantsUI(int employerId) {

        System.out.print("Skill: ");
        String skill = sc.nextLine();

        System.out.print("Education: ");
        String edu = sc.nextLine();

        System.out.print("Experience: ");
        int exp = sc.nextInt();
        sc.nextLine();

        List<ApplicationDetails> list = dao.filterApplicants(employerId, skill, edu, exp);

        if (list.isEmpty()) {
            System.out.println("No matching applicants found.");
            return;
        }

        for (ApplicationDetails a : list) {
            System.out.println(a.getCandidateName() + " | " + a.getSkills());
        }
    }

    // ================= GET MY APPLICATIONS =================
    public List<ApplicationDetails> getMyApplications(int seekerId) {
        return dao.getApplicationsBySeeker(seekerId);
    }

    // ================= WITHDRAW APPLICATION =================
    public void withdrawApplication(int appId, String reason) {

        try {
            if (dao.isAlreadyWithdrawn(appId)) {
                System.out.println("❌ Already withdrawn!");
                return;
            }

            int jobId = dao.getJobIdByApplication(appId);
            dao.withdrawApplication(appId, reason);

            int employerId = dao.getEmployerIdByJob(jobId);
            if (employerId > 0) {
                notificationDAO.addNotification(employerId,
                        "Candidate withdrew application for Job ID " + jobId);
            }

            System.out.println("✅ Application withdrawn successfully!");

        } catch (Exception e) {
            logger.error("Error withdrawing application", e);
        }
    }
}
