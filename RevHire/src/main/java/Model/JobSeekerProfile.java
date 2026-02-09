package Model;

public class JobSeekerProfile {

    private int seekerId;
    private String education;
    private int experienceYears;
    private String workExperience;
    private String skills;
    private String certifications;

    // 🔹 Constructor
    public JobSeekerProfile(int seekerId, String education, int expYears,
                            String skills, String certifications, String workExperience) {

        this.seekerId = seekerId;
        this.education = safe(education);
        this.experienceYears = expYears;
        this.skills = safe(skills);
        this.certifications = safe(certifications);
        this.workExperience = safe(workExperience);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    public int getSeekerId() { return seekerId; }
    public String getEducation() { return education; }
    public int getExperienceYears() { return experienceYears; }
    public String getWorkExperience() { return workExperience; }
    public String getSkills() { return skills; }
    public String getCertifications() { return certifications; }
}
