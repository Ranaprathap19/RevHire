package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Model.Job;
import util.DBConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class JobDAO {

    private static final Logger logger = LogManager.getLogger(JobDAO.class);

    // ================= INSERT JOB =================
    public void insertJob(Job job) {

        String sql = "INSERT INTO JOBS (EMPLOYER_ID, TITLE, JOB_DESCRIPTION, SKILLS, " +
                "EXPERIENCE_REQUIRED, EDUCATION_REQUIRED, LOCATION, SALARY_MIN, SALARY_MAX, JOB_TYPE, DEADLINE, STATUS) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'OPEN')";

        logger.info("Creating job | employerId={} title={}", job.getEmployerId(), job.getTitle());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getEmployerId());
            ps.setString(2, job.getTitle());
            ps.setString(3, job.getDescription());
            ps.setString(4, job.getSkills());
            ps.setInt(5, job.getExperienceRequired());
            ps.setString(6, job.getEducationRequired());
            ps.setString(7, job.getLocation());
            ps.setInt(8, job.getSalaryMin());
            ps.setInt(9, job.getSalaryMax());
            ps.setString(10, job.getJobType());
            ps.setDate(11, new java.sql.Date(job.getDeadline().getTime()));

            ps.executeUpdate();

            logger.info("Job created successfully | title={}", job.getTitle());

        } catch (Exception e) {
            logger.error("DB error while creating job | title={}", job.getTitle(), e);
        }
    }

    // ================= GET JOBS BY EMPLOYER =================
    public List<Job> getJobsByEmployer(int employerId) {

        logger.debug("Fetching jobs for employerId={}", employerId);

        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT JOB_ID, TITLE, STATUS FROM JOBS WHERE EMPLOYER_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job(
                        rs.getInt("JOB_ID"),
                        rs.getString("TITLE"),
                        null, null, 0, null, 0, 0
                );
                job.setStatus(rs.getString("STATUS"));
                jobs.add(job);
            }

        } catch (Exception e) {
            logger.error("Error fetching jobs for employerId={}", employerId, e);
        }
        return jobs;
    }

    // ================= SEARCH JOBS =================
    public List<Job> searchJobs(String role, String location, int exp,
                                int minSalary, int maxSalary,
                                String company, String jobType) {

        logger.debug("Job search | role={} location={} exp={}", role, location, exp);

        List<Job> jobs = new ArrayList<>();

        String sql =
                "SELECT J.JOB_ID, J.TITLE, J.JOB_DESCRIPTION, J.SKILLS, J.EXPERIENCE_REQUIRED, " +
                        "J.LOCATION, J.SALARY_MIN, J.SALARY_MAX " +
                        "FROM JOBS J JOIN EMPLOYER_PROFILE E ON J.EMPLOYER_ID = E.EMPLOYER_ID " +
                        "WHERE J.STATUS='OPEN' " +
                        "AND LOWER(J.TITLE) LIKE LOWER(?) " +
                        "AND LOWER(J.LOCATION) LIKE LOWER(?) " +
                        "AND J.EXPERIENCE_REQUIRED <= ? " +
                        "AND J.SALARY_MAX >= ? " +
                        "AND J.SALARY_MIN <= ? " +
                        "AND LOWER(E.COMPANY_NAME) LIKE LOWER(?) " +
                        "AND LOWER(J.JOB_TYPE) LIKE LOWER(?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + role + "%");
            ps.setString(2, "%" + location + "%");
            ps.setInt(3, exp);
            ps.setInt(4, minSalary);
            ps.setInt(5, maxSalary);
            ps.setString(6, "%" + company + "%");
            ps.setString(7, "%" + jobType + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                jobs.add(new Job(
                        rs.getInt("JOB_ID"),
                        rs.getString("TITLE"),
                        rs.getString("JOB_DESCRIPTION"),
                        rs.getString("SKILLS"),
                        rs.getInt("EXPERIENCE_REQUIRED"),
                        rs.getString("LOCATION"),
                        rs.getInt("SALARY_MIN"),
                        rs.getInt("SALARY_MAX")
                ));
            }

        } catch (Exception e) {
            logger.error("Error during job search", e);
        }
        return jobs;
    }

    // ================= UPDATE JOB =================
    public boolean updateJob(Job job) {

        logger.info("Updating job | jobId={} employerId={}", job.getJobId(), job.getEmployerId());

        String sql = "UPDATE JOBS SET TITLE=?, JOB_DESCRIPTION=?, SKILLS=?, " +
                "EXPERIENCE_REQUIRED=?, EDUCATION_REQUIRED=?, LOCATION=?, " +
                "SALARY_MIN=?, SALARY_MAX=?, JOB_TYPE=?, DEADLINE=? " +
                "WHERE JOB_ID=? AND EMPLOYER_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getDescription());
            ps.setString(3, job.getSkills());
            ps.setInt(4, job.getExperienceRequired());
            ps.setString(5, job.getEducationRequired());
            ps.setString(6, job.getLocation());
            ps.setInt(7, job.getSalaryMin());
            ps.setInt(8, job.getSalaryMax());
            ps.setString(9, job.getJobType());
            ps.setDate(10, new java.sql.Date(job.getDeadline().getTime()));
            ps.setInt(11, job.getJobId());
            ps.setInt(12, job.getEmployerId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.error("Error updating jobId={}", job.getJobId(), e);
        }
        return false;
    }

    // ================= CLOSE JOB =================
    public boolean closeJob(int jobId, int employerId) {
        logger.info("Closing job | jobId={} employerId={}", jobId, employerId);
        return updateStatus(jobId, employerId, "CLOSED");
    }

    // ================= REOPEN JOB =================
    public boolean reopenJob(int jobId, int employerId) {
        logger.info("Reopening job | jobId={} employerId={}", jobId, employerId);
        return updateStatus(jobId, employerId, "OPEN");
    }

    private boolean updateStatus(int jobId, int employerId, String status) {
        String sql = "UPDATE JOBS SET STATUS=? WHERE JOB_ID=? AND EMPLOYER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, jobId);
            ps.setInt(3, employerId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.error("Error updating job status jobId={}", jobId, e);
        }
        return false;
    }

    // ================= DELETE JOB =================
    public boolean deleteJob(int jobId, int employerId) {
        logger.warn("Deleting job | jobId={} employerId={}", jobId, employerId);

        String sql = "DELETE FROM JOBS WHERE JOB_ID=? AND EMPLOYER_ID=? " +
                "AND JOB_ID NOT IN (SELECT JOB_ID FROM APPLICATIONS)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, employerId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.error("Error deleting jobId={}", jobId, e);
        }
        return false;
    }

    // ================= APPLICATION COUNT =================
    public int getApplicationCount(int jobId) {
        String sql = "SELECT COUNT(*) FROM APPLICATIONS WHERE JOB_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            logger.error("Error fetching application count jobId={}", jobId, e);
        }
        return 0;
    }
    // ================= ⭐ FIND MATCHING SEEKERS =================
    public List<Integer> findMatchingSeekers(String jobSkills) {

        List<Integer> seekers = new ArrayList<>();

        if (jobSkills == null || jobSkills.trim().isEmpty()) return seekers;

        String sql = "SELECT SEEKER_ID FROM JOB_SEEKER_PROFILE WHERE LOWER(SKILLS) LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + jobSkills.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                seekers.add(rs.getInt("SEEKER_ID"));
            }

        } catch (Exception e) {
            logger.error("Error finding matching seekers", e);
        }

        return seekers;
    }

    // ================= ⭐ FIND JOBS BY SKILLS =================
    public List<Job> findJobsBySkills(String skills) {

        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT JOB_ID, TITLE, JOB_DESCRIPTION, SKILLS, EXPERIENCE_REQUIRED, LOCATION, SALARY_MIN, SALARY_MAX " +
                "FROM JOBS WHERE STATUS='OPEN' AND LOWER(SKILLS) LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + skills.toLowerCase() + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                jobs.add(new Job(
                        rs.getInt("JOB_ID"),
                        rs.getString("TITLE"),
                        rs.getString("JOB_DESCRIPTION"),
                        rs.getString("SKILLS"),
                        rs.getInt("EXPERIENCE_REQUIRED"),
                        rs.getString("LOCATION"),
                        rs.getInt("SALARY_MIN"),
                        rs.getInt("SALARY_MAX")
                ));
            }

        } catch (Exception e) {
            logger.error("Error finding jobs by skills", e);
        }

        return jobs;
    }

}
