package service;

import Model.Employer;
import Model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private final UserService service = new UserService();
    private final EmployerService employerService = new EmployerService();

    // ================= LOGIN FAILURES =================

    @Test
    void loginFailsWhenEmailEmpty() {
        User user = service.loginUser("", "1234");
        assertNull(user);
    }

    @Test
    void loginFailsWhenPasswordEmpty() {
        User user = service.loginUser("abc@gmail.com", "");
        assertNull(user);
    }

    @Test
    void loginFailsInvalidEmailFormat() {
        User user = service.loginUser("wrongmail", "1234");
        assertNull(user);
    }

    @Test
    void loginFailsWrongCredentials() {
        User user = service.loginUser("notexist@gmail.com", "1234");
        assertNull(user);
    }

    // ================= LOGIN SUCCESS =================

    @Test
    void loginSuccess_WithValidCredentials() {

        // 🔹 Create fresh employer user for test
        Employer emp = new Employer();
        emp.setName("Login User");
        emp.setEmail("login" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");
        emp.setCompanyName("Login Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50");
        emp.setCompanyDescription("Software");
        emp.setWebsite("www.login.com");
        emp.setLocation("Hyd");

        User created = employerService.register(emp);

        User loggedIn = service.loginUser(emp.getEmail(), emp.getPassword());

        assertNotNull(loggedIn);
        assertEquals("Login User", loggedIn.getName());
    }

    // ================= PASSWORD CHANGE FAILURES =================

    @Test
    void changePasswordFailsWrongCurrentPassword() {

        Employer emp = new Employer();
        emp.setName("Pass User");
        emp.setEmail("pass" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");
        emp.setCompanyName("Pass Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50");
        emp.setCompanyDescription("Software");
        emp.setWebsite("www.pass.com");
        emp.setLocation("Hyd");

        User user = employerService.register(emp);

        service.changePassword(user.getUserId(), "wrong", "Newpass123");
    }

    @Test
    void changePasswordFailsWeakNewPassword() {

        Employer emp = new Employer();
        emp.setName("WeakPass User");
        emp.setEmail("weak" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");
        emp.setCompanyName("Weak Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50");
        emp.setCompanyDescription("Software");
        emp.setWebsite("www.weak.com");
        emp.setLocation("Hyd");

        User user = employerService.register(emp);

        service.changePassword(user.getUserId(), "Test123", "abc");
    }

    // ================= PASSWORD CHANGE SUCCESS =================

    @Test
    void changePasswordSuccess() {

        Employer emp = new Employer();
        emp.setName("SuccessPass User");
        emp.setEmail("success" + System.currentTimeMillis() + "@test.com");
        emp.setPassword("Test123");
        emp.setPhone("9876543210");
        emp.setCompanyName("Success Pvt Ltd");
        emp.setIndustry("IT");
        emp.setCompanySize("50");
        emp.setCompanyDescription("Software");
        emp.setWebsite("www.success.com");
        emp.setLocation("Hyd");

        User user = employerService.register(emp);

        service.changePassword(user.getUserId(), "Test123", "Newpass123");

        // revert back
        service.changePassword(user.getUserId(), "Newpass123", "Test123");
    }
}
