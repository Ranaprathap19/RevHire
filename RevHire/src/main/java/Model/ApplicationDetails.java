package Model;

import java.sql.Timestamp;

public class ApplicationDetails {

    private int applicationId;
    private int seekerId;
    private String candidateName;
    private String jobTitle;
    private String skills;
    private String status;
    private Timestamp appliedDate;   // ✅ Use Timestamp

    // =====================================================
    // 🔹 FULL CONSTRUCTOR
    // =====================================================
    public ApplicationDetails(int applicationId,
                              int seekerId,
                              String candidateName,
                              String jobTitle,
                              String skills,
                              String status,
                              Timestamp appliedDate) {

        this.applicationId = applicationId;
        this.seekerId = seekerId;
        this.candidateName = safe(candidateName);
        this.jobTitle = safe(jobTitle);
        this.skills = safe(skills);
        this.status = safe(status);
        this.appliedDate = appliedDate;
    }

    // =====================================================
    // 🔹 SAFE METHOD (Prevents null issues)
    // =====================================================
    private String safe(String val) {
        return val == null ? "" : val;
    }

    // =====================================================
    // 🔹 GETTERS
    // =====================================================
    public int getApplicationId() { return applicationId; }
    public int getSeekerId() { return seekerId; }
    public String getCandidateName() { return candidateName; }
    public String getJobTitle() { return jobTitle; }
    public String getSkills() { return skills; }
    public String getStatus() { return status; }
    public Timestamp getAppliedDate() { return appliedDate; }

    // =====================================================
    // 🔹 SETTERS
    // =====================================================
    public void setStatus(String status) {
        this.status = safe(status);
    }
}
