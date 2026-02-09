package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Model.Applications;
import Model.ApplicationDetails;
import util.DBConnection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ApplicationDAO {

    private static final Logger logger = LogManager.getLogger(ApplicationDAO.class);

    // ================= JOB CHECK =================
    public boolean jobExists(int jobId) {
        String sql = "SELECT 1 FROM JOBS WHERE JOB_ID=? AND STATUS='OPEN'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            logger.error("Error checking job existence", e);
        }
        return false;
    }

    // ================= GET RESUME ID =================
    public int getResumeId(int seekerId) {
        String sql = "SELECT RESUME_ID FROM RESUME WHERE SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, seekerId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("RESUME_ID");
        } catch (Exception e) {
            logger.error("Error fetching resumeId", e);
        }
        return -1;
    }

    // ================= CHECK ALREADY APPLIED =================
    public boolean alreadyApplied(int jobId, int seekerId) {
        String sql = "SELECT 1 FROM APPLICATIONS WHERE JOB_ID=? AND SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, seekerId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            logger.error("Error checking duplicate application", e);
        }
        return false;
    }

    // ================= APPLY JOB =================
    public void applyJob(Applications app) {
        String sql = "INSERT INTO APPLICATIONS (JOB_ID, SEEKER_ID, RESUME_ID, COVER_LETTER, STATUS) VALUES (?, ?, ?, ?, 'APPLIED')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, app.getJobId());
            ps.setInt(2, app.getSeekerId());
            ps.setInt(3, app.getResumeId());
            ps.setString(4, app.getCoverLetter());
            ps.executeUpdate();
        } catch (Exception e) {
            logger.error("Error applying job", e);
        }
    }

    // ================= UPDATE STATUS =================
    public void updateApplicationStatus(int applicationId, String status) {
        String sql = "UPDATE APPLICATIONS SET STATUS=? WHERE APPLICATION_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            ps.executeUpdate();
        } catch (Exception e) {
            logger.error("Error updating application status", e);
        }
    }

    // ================= GET JOB ID =================
    public int getJobIdByApplication(int appId) {
        String sql = "SELECT JOB_ID FROM APPLICATIONS WHERE APPLICATION_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, appId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            logger.error("Error getting jobId by application", e);
        }
        return -1;
    }

    // ================= GET SEEKER ID =================
    public int getSeekerIdByApplication(int appId) {
        String sql = "SELECT SEEKER_ID FROM APPLICATIONS WHERE APPLICATION_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, appId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            logger.error("Error getting seekerId", e);
        }
        return -1;
    }

    // ================= GET EMPLOYER ID =================
    public int getEmployerIdByJob(int jobId) {
        String sql = "SELECT EMPLOYER_ID FROM JOBS WHERE JOB_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            logger.error("Error getting employerId", e);
        }
        return -1;
    }

    // ================= GET APPLICATIONS BY SEEKER =================
    public List<ApplicationDetails> getApplicationsBySeeker(int seekerId) {
        List<ApplicationDetails> list = new ArrayList<>();
        String sql = "SELECT A.APPLICATION_ID, J.TITLE, A.STATUS, A.APPLIED_DATE " +
                "FROM APPLICATIONS A JOIN JOBS J ON A.JOB_ID = J.JOB_ID WHERE A.SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, seekerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ApplicationDetails(
                        rs.getInt("APPLICATION_ID"),
                        seekerId, "",
                        rs.getString("TITLE"), "",
                        rs.getString("STATUS"),
                        rs.getTimestamp("APPLIED_DATE")
                ));
            }
        } catch (Exception e) {
            logger.error("Error getting seeker applications", e);
        }
        return list;
    }

    // ================= GET APPLICATIONS BY JOB =================
    public List<ApplicationDetails> getApplicationsByJob(int jobId) {
        List<ApplicationDetails> list = new ArrayList<>();
        String sql = "SELECT A.APPLICATION_ID, U.USER_ID, U.NAME, J.TITLE, P.SKILLS, A.STATUS, A.APPLIED_DATE " +
                "FROM APPLICATIONS A JOIN USERS U ON A.SEEKER_ID=U.USER_ID " +
                "JOIN JOBS J ON A.JOB_ID=J.JOB_ID " +
                "JOIN JOB_SEEKER_PROFILE P ON P.SEEKER_ID=U.USER_ID WHERE A.JOB_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ApplicationDetails(
                        rs.getInt("APPLICATION_ID"),
                        rs.getInt("USER_ID"),
                        rs.getString("NAME"),
                        rs.getString("TITLE"),
                        rs.getString("SKILLS"),
                        rs.getString("STATUS"),
                        rs.getTimestamp("APPLIED_DATE")
                ));
            }
        } catch (Exception e) {
            logger.error("Error getting applications by job", e);
        }
        return list;
    }

    // ================= FILTER APPLICANTS =================
    public List<ApplicationDetails> filterApplicants(int employerId, String skill, String edu, int exp) {
        List<ApplicationDetails> list = new ArrayList<>();
        String sql = "SELECT A.APPLICATION_ID, U.USER_ID, U.NAME, J.TITLE, P.SKILLS, A.STATUS, A.APPLIED_DATE " +
                "FROM APPLICATIONS A JOIN USERS U ON A.SEEKER_ID=U.USER_ID " +
                "JOIN JOBS J ON A.JOB_ID=J.JOB_ID " +
                "JOIN JOB_SEEKER_PROFILE P ON P.SEEKER_ID=U.USER_ID " +
                "WHERE J.EMPLOYER_ID=? AND LOWER(P.SKILLS) LIKE LOWER(?) " +
                "AND LOWER(P.EDUCATION) LIKE LOWER(?) AND P.EXPERIENCE_YEARS>=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, employerId);
            ps.setString(2, "%" + skill + "%");
            ps.setString(3, "%" + edu + "%");
            ps.setInt(4, exp);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ApplicationDetails(
                        rs.getInt("APPLICATION_ID"),
                        rs.getInt("USER_ID"),
                        rs.getString("NAME"),
                        rs.getString("TITLE"),
                        rs.getString("SKILLS"),
                        rs.getString("STATUS"),
                        rs.getTimestamp("APPLIED_DATE")
                ));
            }
        } catch (Exception e) {
            logger.error("Error filtering applicants", e);
        }
        return list;
    }

    // ================= WITHDRAW =================
    public void withdrawApplication(int appId, String reason) {
        String sql = "UPDATE APPLICATIONS SET STATUS='WITHDRAWN', COVER_LETTER=? WHERE APPLICATION_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, reason);
            ps.setInt(2, appId);
            ps.executeUpdate();
        } catch (Exception e) {
            logger.error("Error withdrawing application", e);
        }
    }
    // ================= CHECK IF ALREADY WITHDRAWN =================
    public boolean isAlreadyWithdrawn(int applicationId) {

        String sql = "SELECT STATUS FROM APPLICATIONS WHERE APPLICATION_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("STATUS");
                    return status != null && status.equalsIgnoreCase("WITHDRAWN");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
