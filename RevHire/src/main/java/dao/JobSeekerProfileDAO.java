package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.JobSeekerProfile;
import util.DBConnection;

public class JobSeekerProfileDAO {

    // 🔹 CHECK PROFILE EXISTS
    public boolean profileExists(int seekerId) {
        String sql = "SELECT 1 FROM JOB_SEEKER_PROFILE WHERE SEEKER_ID = ?";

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

    // ➕ INSERT PROFILE (ONLY IF NOT EXISTS)
    public void insertProfile(JobSeekerProfile profile) {

        if (profileExists(profile.getSeekerId())) {
            updateProfile(profile);
            return;
        }

        String sql = "INSERT INTO JOB_SEEKER_PROFILE (SEEKER_ID, EDUCATION, EXPERIENCE_YEARS, SKILLS, CERTIFICATIONS, WORK_EXPERIENCE) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, profile.getSeekerId());
            ps.setString(2, profile.getEducation());
            ps.setInt(3, profile.getExperienceYears());
            ps.setString(4, profile.getSkills());
            ps.setString(5, profile.getCertifications());
            ps.setString(6, profile.getWorkExperience());

            ps.executeUpdate();
            System.out.println("Profile created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔄 UPDATE PROFILE
    public void updateProfile(JobSeekerProfile profile) {

        String sql = "UPDATE JOB_SEEKER_PROFILE SET EDUCATION=?, EXPERIENCE_YEARS=?, SKILLS=?, CERTIFICATIONS=?, WORK_EXPERIENCE=? WHERE SEEKER_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, profile.getEducation());
            ps.setInt(2, profile.getExperienceYears());
            ps.setString(3, profile.getSkills());
            ps.setString(4, profile.getCertifications());
            ps.setString(5, profile.getWorkExperience());
            ps.setInt(6, profile.getSeekerId());

            ps.executeUpdate();
            System.out.println("Profile updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
