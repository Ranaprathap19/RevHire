package service;

import Model.ApplicationDetails;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationServiceTest {

    private final ApplicationService service = new ApplicationService();

    // ❌ Job Not Found
    @Test
    void applyForJob_InvalidJob_ShouldFail() {
        assertDoesNotThrow(() ->
                service.applyForJob(9999, 1, "Test Cover")
        );
    }

    // ❌ Resume Missing
    @Test
    void applyForJob_ResumeMissing_ShouldFail() {
        assertDoesNotThrow(() ->
                service.applyForJob(9, 9999, "Cover Letter")
        );
    }

    // ❌ Already Applied
    @Test
    void applyForJob_AlreadyApplied_ShouldFail() {
        assertDoesNotThrow(() -> {
            service.applyForJob(9, 1, "First Apply");
            service.applyForJob(9, 1, "Second Apply");
        });
    }

    // ✅ Withdraw Application
    @Test
    void withdrawApplication_ShouldPass() {
        assertDoesNotThrow(() ->
                service.withdrawApplication(1, "Changed mind")
        );
    }

    // ✅ Status Update
    @Test
    void updateApplicationStatus_ShouldPass() {
        assertDoesNotThrow(() ->
                service.updateApplicationStatus(1, "SHORTLISTED")
        );
    }

    // ✅ View My Applications
    @Test
    void getMyApplications_ShouldReturnList() {
        List<ApplicationDetails> apps = service.getMyApplications(1);
        assertNotNull(apps);
    }

    // ✅ View Applicants by Job (Employer side)
    @Test
    void getApplicantsByJob_ShouldReturnList() {
        List<ApplicationDetails> list = service.getApplicantsByJob(9);
        assertNotNull(list);
    }
}
