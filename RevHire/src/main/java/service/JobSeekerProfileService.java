package service;

import dao.JobSeekerProfileDAO;
import Model.JobSeekerProfile;

public class JobSeekerProfileService {

    private final JobSeekerProfileDAO dao = new JobSeekerProfileDAO();
    private final JobService jobService = new JobService();

    // 🔹 SAVE OR UPDATE PROFILE
    public void saveOrUpdateProfile(JobSeekerProfile profile) {

        if (profile == null || profile.getSeekerId() <= 0) {
            System.out.println("❌ Invalid profile data!");
            return;
        }

        dao.insertProfile(profile);  // DAO auto handles insert/update

        int completion = calculateProfileCompletion(profile);
        System.out.println("Profile Completion: " + completion + "%");

        // Send job match notifications
        if (profile.getSkills() != null && !profile.getSkills().trim().isEmpty()) {
            jobService.sendJobMatchNotifications(profile.getSeekerId(), profile.getSkills());
        }
    }

    // ⭐ PROFILE COMPLETION CALCULATION
    public int calculateProfileCompletion(JobSeekerProfile profile) {

        if (profile == null) return 0;

        int totalFields = 5;
        int filled = 0;

        if (!isEmpty(profile.getEducation())) filled++;
        if (profile.getExperienceYears() > 0) filled++;
        if (!isEmpty(profile.getSkills())) filled++;
        if (!isEmpty(profile.getCertifications())) filled++;
        if (!isEmpty(profile.getWorkExperience())) filled++;

        return (filled * 100) / totalFields;
    }

    private boolean isEmpty(String val) {
        return val == null || val.trim().isEmpty();
    }
}
