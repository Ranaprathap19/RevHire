package Model;

public class Applications {

    private int applicationId;   // 🔥 Needed for status update later
    private int jobId;
    private int seekerId;
    private int resumeId;
    private String coverLetter;

    // 🔹 Constructor for applying job
    public Applications(int jobId, int seekerId, int resumeId, String coverLetter) {
        this.jobId = jobId;
        this.seekerId = seekerId;
        this.resumeId = resumeId;
        this.coverLetter = coverLetter == null ? "" : coverLetter;
    }

    // 🔹 Constructor when fetching from DB
    public Applications(int applicationId, int jobId, int seekerId, int resumeId, String coverLetter) {
        this.applicationId = applicationId;
        this.jobId = jobId;
        this.seekerId = seekerId;
        this.resumeId = resumeId;
        this.coverLetter = coverLetter == null ? "" : coverLetter;
    }

    // 🔹 Getters
    public int getApplicationId() { return applicationId; }
    public int getJobId() { return jobId; }
    public int getSeekerId() { return seekerId; }
    public int getResumeId() { return resumeId; }
    public String getCoverLetter() { return coverLetter; }

    // 🔹 Setter (useful later)
    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }
}
