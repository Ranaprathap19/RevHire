package service;

import Model.Employer;
import Model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployerServiceTest {

    private final EmployerService service = new EmployerService();

    // ================= VALID REGISTRATION =================
    @Test
    void registerEmployer_ValidData_ShouldPass() {

        Employer emp = new Employer();
        emp.setName("Tech Corp");
        emp.setEmail("techcorp" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");

        emp.setCompanyName("Tech Corp Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50-100");
        emp.setCompanyDescription("Software company");
        emp.setWebsite("www.techcorp.com");
        emp.setLocation("Hyderabad");

        User result = service.register(emp);

        assertNotNull(result);
    }

    // ================= DUPLICATE EMAIL =================
    @Test
    void registerEmployer_DuplicateEmail_ShouldFail() {

        String email = "duplicate" + System.currentTimeMillis() + "@test.com";

        Employer emp1 = new Employer();
        emp1.setName("ABC Corp");
        emp1.setEmail(email);
        emp1.setPassword("Test123");
        emp1.setPhone("9999999999");
        emp1.setCompanyName("ABC Pvt Ltd");
        emp1.setIndustry("IT");
        emp1.setCompanySize("100");
        emp1.setCompanyDescription("Software");
        emp1.setWebsite("www.abc.com");
        emp1.setLocation("Hyd");

        service.register(emp1);

        Employer emp2 = new Employer();
        emp2.setName("XYZ Corp");
        emp2.setEmail(email);
        emp2.setPassword("Test123");
        emp2.setPhone("8888888888");
        emp2.setCompanyName("XYZ Pvt Ltd");
        emp2.setIndustry("IT");
        emp2.setCompanySize("50");
        emp2.setCompanyDescription("Tech");
        emp2.setWebsite("www.xyz.com");
        emp2.setLocation("Hyd");

        User result = service.register(emp2);

        assertNull(result);
    }

    // ================= WEAK PASSWORD =================
    @Test
    void registerEmployer_WeakPassword_ShouldFail() {

        Employer emp = new Employer();
        emp.setName("Weak Corp");
        emp.setEmail("weak" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("123");
        emp.setPhone("9876543210");

        User result = service.register(emp);

        assertNull(result);
    }

    // ================= EMPTY EMAIL =================
    @Test
    void registerEmployer_EmptyEmail_ShouldFail() {

        Employer emp = new Employer();
        emp.setName("No Email Corp");
        emp.setEmail("");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");

        User result = service.register(emp);

        assertNull(result);
    }

    // ================= INVALID EMAIL FORMAT =================
    @Test
    void registerEmployer_InvalidEmailFormat_ShouldFail() {

        Employer emp = new Employer();
        emp.setName("Bad Email Corp");
        emp.setEmail("invalidemail");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");

        User result = service.register(emp);

        assertNull(result);
    }

    // ================= MISSING COMPANY NAME =================
    @Test
    void registerEmployer_MissingCompanyName_ShouldFail() {

        Employer emp = new Employer();
        emp.setName("No Company Corp");
        emp.setEmail("nocomp" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");

        // 🔴 Company details NOT set (DB requires it)

        User result = service.register(emp);

        assertNull(result);
    }
}
