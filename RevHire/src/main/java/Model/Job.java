package Model;

import java.sql.Date;

public class Job {

    private int jobId;
    private int employerId;
    private String title;
    private String description;
    private String skills;
    private int experienceRequired;
    private String educationRequired;
    private String location;
    private int salaryMin;
    private int salaryMax;
    private String jobType;
    private Date deadline;
    private String status;

    // 🔹 DEFAULT CONSTRUCTOR (Needed for DAO mapping)
    public Job() {}

    // 🔹 Constructor for Posting Job
    public Job(int employerId, String title, String description, String skills,
               int experienceRequired, String educationRequired,
               String location, int salaryMin, int salaryMax,
               String jobType, Date deadline) {

        this.employerId = employerId;
        this.title = safe(title);
        this.description = safe(description);
        this.skills = safe(skills);
        this.experienceRequired = experienceRequired;
        this.educationRequired = safe(educationRequired);
        this.location = safe(location);
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.jobType = safe(jobType);
        this.deadline = deadline;
    }

    // 🔹 Constructor for Displaying Jobs
    public Job(int jobId, String title, String description, String skills,
               int experienceRequired, String location,
               int salaryMin, int salaryMax) {

        this.jobId = jobId;
        this.title = safe(title);
        this.description = safe(description);
        this.skills = safe(skills);
        this.experienceRequired = experienceRequired;
        this.location = safe(location);
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
    }

    // 🔹 Constructor for EDIT JOB
    public Job(int jobId, int employerId, String title, String description, String skills,
               int experienceRequired, String educationRequired,
               String location, int salaryMin, int salaryMax,
               String jobType, Date deadline) {

        this.jobId = jobId;
        this.employerId = employerId;
        this.title = safe(title);
        this.description = safe(description);
        this.skills = safe(skills);
        this.experienceRequired = experienceRequired;
        this.educationRequired = safe(educationRequired);
        this.location = safe(location);
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.jobType = safe(jobType);
        this.deadline = deadline;
    }

    // 🔹 SAFE METHOD
    private String safe(String value) {
        return value == null ? "" : value;
    }

    // 🔹 GETTERS
    public int getJobId() { return jobId; }
    public int getEmployerId() { return employerId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSkills() { return skills; }
    public int getExperienceRequired() { return experienceRequired; }
    public String getEducationRequired() { return educationRequired; }
    public String getLocation() { return location; }
    public int getSalaryMin() { return salaryMin; }
    public int getSalaryMax() { return salaryMax; }
    public String getJobType() { return jobType; }
    public Date getDeadline() { return deadline; }
    public String getStatus() { return status; }

    // 🔹 SETTERS
    public void setJobId(int jobId) { this.jobId = jobId; }
    public void setEmployerId(int employerId) { this.employerId = employerId; }
    public void setTitle(String title) { this.title = safe(title); }
    public void setDescription(String description) { this.description = safe(description); }
    public void setSkills(String skills) { this.skills = safe(skills); }
    public void setExperienceRequired(int experienceRequired) { this.experienceRequired = experienceRequired; }
    public void setEducationRequired(String educationRequired) { this.educationRequired = safe(educationRequired); }
    public void setLocation(String location) { this.location = safe(location); }
    public void setSalaryMin(int salaryMin) { this.salaryMin = salaryMin; }
    public void setSalaryMax(int salaryMax) { this.salaryMax = salaryMax; }
    public void setJobType(String jobType) { this.jobType = safe(jobType); }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    public void setStatus(String status) { this.status = safe(status); }
}
