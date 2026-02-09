package Model;

public class JobSeeker {

    private String name;
    private String email;
    private String password;
    private String phone;

    private String securityQuestion;
    private String securityAnswer;

    // 🔹 Constructor used during registration
    public JobSeeker(String name, String email, String password, String phone,
                     String securityQuestion, String securityAnswer) {

        this.name = safe(name);
        this.email = safe(email);
        this.password = safe(password);
        this.phone = safe(phone);
        this.securityQuestion = safe(securityQuestion);
        this.securityAnswer = safe(securityAnswer);
    }

    public JobSeeker() {}

    private String safe(String value) {
        return value == null ? "" : value;
    }

    // GETTERS
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public String getSecurityQuestion() { return securityQuestion; }
    public String getSecurityAnswer() { return securityAnswer; }

    // SETTERS
    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = safe(securityQuestion);
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = safe(securityAnswer);
    }
}
