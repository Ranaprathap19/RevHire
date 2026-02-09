package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.Resume;
import util.DBConnection;

public class ResumeDAO {

    // ================= CHECK RESUME EXISTS =================
    public boolean resumeExists(int seekerId) {
        String sql = "SELECT 1 FROM RESUME WHERE SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seekerId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= INSERT RESUME =================
    public int insertResume(Resume resume) {
        String sql = "INSERT INTO RESUME (SEEKER_ID, OBJECTIVE, EDUCATION, EXPERIENCE, SKILLS, PROJECTS) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, new String[]{"RESUME_ID"})) {

            ps.setInt(1, resume.getSeekerId());
            ps.setString(2, resume.getObjective());
            ps.setString(3, resume.getEducation());
            ps.setString(4, resume.getExperience());
            ps.setString(5, resume.getSkills());
            ps.setString(6, resume.getProjects());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    System.out.println("Resume created successfully!");
                    return rs.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    // ================= UPDATE RESUME =================
    public boolean updateResume(Resume resume) {
        String sql = "UPDATE RESUME SET OBJECTIVE=?, EDUCATION=?, EXPERIENCE=?, SKILLS=?, PROJECTS=? WHERE SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, resume.getObjective());
            ps.setString(2, resume.getEducation());
            ps.setString(3, resume.getExperience());
            ps.setString(4, resume.getSkills());
            ps.setString(5, resume.getProjects());
            ps.setInt(6, resume.getSeekerId());

            System.out.println("Resume updated successfully!");
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET RESUME BY SEEKER =================
    public Resume getResume(int seekerId) {
        String sql = "SELECT * FROM RESUME WHERE SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seekerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Resume(
                            rs.getInt("RESUME_ID"),
                            rs.getInt("SEEKER_ID"),
                            rs.getString("OBJECTIVE"),
                            rs.getString("EDUCATION"),
                            rs.getString("EXPERIENCE"),
                            rs.getString("SKILLS"),
                            rs.getString("PROJECTS")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET RESUME ID =================
    public int getResumeId(int seekerId) {
        String sql = "SELECT RESUME_ID FROM RESUME WHERE SEEKER_ID=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, seekerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("RESUME_ID");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
