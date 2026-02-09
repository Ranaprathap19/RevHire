package Model;

public class Resume {

    private int resumeId;
    private int seekerId;
    private String objective;
    private String education;
    private String experience;
    private String skills;
    private String projects;

    // 🔥 CONSTRUCTOR USED WHEN CREATING RESUME (THIS WAS MISSING)
    public Resume(int seekerId, String objective, String education,
                  String experience, String skills, String projects) {

        this.seekerId = seekerId;
        this.objective = safe(objective);
        this.education = safe(education);
        this.experience = safe(experience);
        this.skills = safe(skills);
        this.projects = safe(projects);
    }

    // 🔹 Constructor used when fetching from DB
    public Resume(int resumeId, int seekerId, String objective, String education,
                  String experience, String skills, String projects) {

        this.resumeId = resumeId;
        this.seekerId = seekerId;
        this.objective = safe(objective);
        this.education = safe(education);
        this.experience = safe(experience);
        this.skills = safe(skills);
        this.projects = safe(projects);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    // Getters
    public int getResumeId() { return resumeId; }
    public int getSeekerId() { return seekerId; }
    public String getObjective() { return objective; }
    public String getEducation() { return education; }
    public String getExperience() { return experience; }
    public String getSkills() { return skills; }
    public String getProjects() { return projects; }

    // Setter
    public void setResumeId(int resumeId) { this.resumeId = resumeId; }
}
