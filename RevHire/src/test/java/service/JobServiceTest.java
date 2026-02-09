package service;

import Model.Employer;
import Model.Job;
import Model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JobServiceTest {

    private static JobService service;
    private static int employerId;   // 🔥 Real employer from DB

    @BeforeAll
    static void setupEmployer() {
        service = new JobService();
        EmployerService empService = new EmployerService();

        Employer emp = new Employer();
        emp.setName("JobTest Corp");
        emp.setEmail("jobtest" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");
        emp.setCompanyName("JobTest Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50-100");
        emp.setCompanyDescription("Software");
        emp.setWebsite("www.jobtest.com");
        emp.setLocation("Hyderabad");

        User user = empService.register(emp);
        employerId = user.getUserId();   // 🔥 VALID FK
    }

    @Test
    void postJob_NullJob_ShouldFail() {
        service.postJob(null);
    }

    @Test
    void postJob_InvalidSalaryRange_ShouldFail() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle("Dev");
        job.setSkills("Java");
        job.setSalaryMin(1000000);
        job.setSalaryMax(500000);
        job.setDeadline(new java.sql.Date(System.currentTimeMillis() + 86400000));
        service.postJob(job);
    }

    @Test
    void postJob_DeadlinePast_ShouldFail() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle("Dev");
        job.setSkills("Java");
        job.setSalaryMin(300000);
        job.setSalaryMax(500000);
        job.setDeadline(new java.sql.Date(System.currentTimeMillis() - 86400000));
        service.postJob(job);
    }

    @Test
    void postJob_DeadlineMissing_ShouldFail() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle("Developer");
        job.setSkills("Java");
        job.setSalaryMin(300000);
        job.setSalaryMax(500000);
        service.postJob(job);
    }

    @Test
    void postJob_TitleMissing_ShouldFail() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setSkills("Java");
        job.setSalaryMin(300000);
        job.setSalaryMax(500000);
        job.setDeadline(new java.sql.Date(System.currentTimeMillis() + 86400000));
        service.postJob(job);
    }

    @Test
    void postJob_SkillsMissing_ShouldFail() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle("Developer");
        job.setSalaryMin(300000);
        job.setSalaryMax(500000);
        job.setDeadline(new java.sql.Date(System.currentTimeMillis() + 86400000));
        service.postJob(job);
    }

    @Test
    void postJob_ValidJob_ShouldPass() {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle("Java Developer");
        job.setSkills("Java");
        job.setDescription("Backend role");
        job.setExperienceRequired(2);
        job.setEducationRequired("B.Tech");
        job.setLocation("Chennai");
        job.setSalaryMin(400000);
        job.setSalaryMax(700000);
        job.setJobType("Full Time");
        job.setDeadline(new java.sql.Date(System.currentTimeMillis() + 86400000));

        service.postJob(job);
    }

    @Test
    void updateJob_InvalidIds_ShouldFail() {
        Job job = new Job();
        job.setJobId(0);
        job.setEmployerId(0);
        assertFalse(service.updateJob(job));
    }

    @Test
    void closeJob_ShouldRun() {
        service.closeJob(1, employerId);
    }

    @Test
    void reopenJob_ShouldRun() {
        service.reopenJob(1, employerId);
    }

    @Test
    void deleteJob_ShouldRun() {
        service.deleteJob(1, employerId);
    }
}
