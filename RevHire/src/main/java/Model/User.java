package Model;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String role;
    private String phone;
    private String securityQuestion;
    private String securityAnswer;

    // 🔹 DEFAULT CONSTRUCTOR
    public User() {}

    // 🔹 CONSTRUCTOR FOR REGISTRATION
    public User(String name, String email, String password, String role,
                String phone, String securityQuestion, String securityAnswer) {

        this.name = safe(name);
        this.email = safe(email);
        this.password = safe(password);
        this.role = safe(role);
        this.phone = safe(phone);
        this.securityQuestion = safe(securityQuestion);
        this.securityAnswer = safe(securityAnswer);
    }

    private String safe(String val) {
        return val == null ? "" : val;
    }

    // GETTERS
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getPhone() { return phone; }
    public String getSecurityQuestion() { return securityQuestion; }
    public String getSecurityAnswer() { return securityAnswer; }

    // SETTERS
    public void setUserId(int userId) { this.userId = userId; }
    public void setName(String name) { this.name = safe(name); }
    public void setEmail(String email) { this.email = safe(email); }
    public void setPassword(String password) { this.password = safe(password); }
    public void setRole(String role) { this.role = safe(role); }
    public void setPhone(String phone) { this.phone = safe(phone); }
    public void setSecurityQuestion(String securityQuestion) { this.securityQuestion = safe(securityQuestion); }
    public void setSecurityAnswer(String securityAnswer) { this.securityAnswer = safe(securityAnswer); }

    // 🔹 DEBUG HELP
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
