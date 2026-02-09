package service;

import dao.JobDAO;
import dao.NotificationDAO;
import Model.Job;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Date;
import java.util.List;

public class JobService {

    private static final Logger logger = LogManager.getLogger(JobService.class);

    private final JobDAO dao = new JobDAO();
    private final NotificationDAO notificationDAO = new NotificationDAO();

    // ================= POST JOB =================
    public void postJob(Job job) {

        if (job == null) {
            logger.error("Job posting failed — job object is null");
            return;
        }

        logger.info("Job post request | employerId={} | title={}", job.getEmployerId(), job.getTitle());

        if (isInvalid(job)) return;

        try {
            dao.insertJob(job);
            logger.info("Job posted successfully | employerId={} | title={}", job.getEmployerId(), job.getTitle());

            List<Integer> seekers = dao.findMatchingSeekers(job.getSkills());

            for (int seekerId : seekers) {
                notificationDAO.addNotification(
                        seekerId,
                        "New job posted matching your skills: " + job.getTitle()
                );
            }

            logger.info("Job match notifications sent | jobTitle={} | seekersNotified={}",
                    job.getTitle(), seekers.size());

        } catch (Exception e) {
            logger.error("Unexpected error while posting job | employerId={}", job.getEmployerId(), e);
        }
    }

    // ================= UPDATE JOB =================
    public boolean updateJob(Job job) {

        if (job == null) {
            logger.error("Job update failed — job object is null");
            return false;
        }

        logger.info("Job update request | employerId={} | jobId={}", job.getEmployerId(), job.getJobId());

        if (job.getJobId() <= 0 || job.getEmployerId() <= 0) {
            logger.warn("Job update rejected — invalid jobId or employerId");
            return false;
        }

        if (isInvalid(job)) return false;

        try {
            boolean updated = dao.updateJob(job);

            if (updated) {
                logger.info("Job updated successfully | jobId={}", job.getJobId());
            } else {
                logger.warn("Job update failed — not found or unauthorized | jobId={}", job.getJobId());
            }

            return updated;

        } catch (Exception e) {
            logger.error("Unexpected error during job update | jobId={}", job.getJobId(), e);
            return false;
        }
    }

    // ================= COMMON VALIDATION =================
    private boolean isInvalid(Job job) {

        if (isEmpty(job.getTitle())) {
            logger.warn("Validation failed — job title missing");
            return true;
        }

        if (isEmpty(job.getSkills())) {
            logger.warn("Validation failed — job skills missing");
            return true;
        }

        if (job.getSalaryMin() <= 0 || job.getSalaryMax() <= 0) {
            logger.warn("Validation failed — salary invalid");
            return true;
        }

        if (job.getSalaryMin() > job.getSalaryMax()) {
            logger.warn("Validation failed — salary range incorrect");
            return true;
        }

        if (job.getDeadline() == null) {
            logger.warn("Validation failed — deadline missing");
            return true;
        }

        if (job.getDeadline().before(new java.sql.Date(new Date().getTime()))) {
            logger.warn("Validation failed — deadline in past");
            return true;
        }

        return false;
    }

    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // ================= VIEW JOBS =================
    public List<Job> getJobsByEmployer(int employerId) {
        logger.info("Fetching jobs for employerId={}", employerId);
        return dao.getJobsByEmployer(employerId);
    }

    // ================= SEARCH JOBS =================
    public List<Job> searchJobs(String role, String location, int exp,
                                int minSalary, int maxSalary,
                                String company, String jobType) {

        logger.info("Job search request | role={} | location={} | exp={} | salaryRange={}–{} | company={} | type={}",
                role, location, exp, minSalary, maxSalary, company, jobType);

        return dao.searchJobs(role, location, exp, minSalary, maxSalary, company, jobType);
    }

    // ================= CLOSE JOB =================
    public boolean closeJob(int jobId, int employerId) {
        logger.info("Job close request | employerId={} | jobId={}", employerId, jobId);
        return dao.closeJob(jobId, employerId);
    }

    // ================= REOPEN JOB =================
    public boolean reopenJob(int jobId, int employerId) {
        logger.info("Job reopen request | employerId={} | jobId={}", employerId, jobId);
        return dao.reopenJob(jobId, employerId);
    }

    // ================= DELETE JOB =================
    public boolean deleteJob(int jobId, int employerId) {
        logger.info("Job delete request | employerId={} | jobId={}", employerId, jobId);
        return dao.deleteJob(jobId, employerId);
    }

    // ================= JOB STATS =================
    public int getJobApplicationsCount(int jobId) {
        logger.info("Fetching application count | jobId={}", jobId);
        return dao.getApplicationCount(jobId);
    }

    // ================= JOB MATCH NOTIFICATIONS =================
    public void sendJobMatchNotifications(int seekerId, String skills) {

        logger.info("Finding job matches | seekerId={} | skills={}", seekerId, skills);

        List<Job> jobs = dao.findJobsBySkills(skills);

        for (Job job : jobs) {
            notificationDAO.addNotification(
                    seekerId,
                    "New job available for your skills: " + job.getTitle()
            );
        }

        logger.info("Job match notifications sent | seekerId={} | jobsFound={}", seekerId, jobs.size());
    }
}
