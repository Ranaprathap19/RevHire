package Model;

public class Employer {

    private int employerId;

    private String name;
    private String email;
    private String password;
    private String phone;

    private String securityQuestion;
    private String securityAnswer;

    private String companyName;
    private String industry;
    private String companySize;
    private String companyDescription;
    private String website;
    private String location;

    // 🔹 EMPTY CONSTRUCTOR
    public Employer() {}

    // 🔹 FULL CONSTRUCTOR (Registration)
    public Employer(String name, String email, String password, String phone,
                    String companyName, String industry, String companySize,
                    String companyDescription, String website, String location,
                    String securityQuestion, String securityAnswer) {

        this.name = safe(name);
        this.email = safe(email);
        this.password = safe(password);
        this.phone = safe(phone);
        this.companyName = safe(companyName);
        this.industry = safe(industry);
        this.companySize = safe(companySize);
        this.companyDescription = safe(companyDescription);
        this.website = safe(website);
        this.location = safe(location);
        this.securityQuestion = safe(securityQuestion);
        this.securityAnswer = safe(securityAnswer);
    }

    // 🔹 CONSTRUCTOR WITH ID (Used after DB login)
    public Employer(int employerId, String name, String email, String phone) {
        this.employerId = employerId;
        this.name = safe(name);
        this.email = safe(email);
        this.phone = safe(phone);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    // ================= GETTERS =================
    public int getEmployerId() { return employerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public String getCompanyName() { return companyName; }
    public String getIndustry() { return industry; }
    public String getCompanySize() { return companySize; }
    public String getCompanyDescription() { return companyDescription; }
    public String getWebsite() { return website; }
    public String getLocation() { return location; }
    public String getSecurityQuestion() { return securityQuestion; }
    public String getSecurityAnswer() { return securityAnswer; }

    // ================= SETTERS =================
    public void setEmployerId(int employerId) { this.employerId = employerId; }
    public void setName(String name) { this.name = safe(name); }
    public void setEmail(String email) { this.email = safe(email); }
    public void setPassword(String password) { this.password = safe(password); }
    public void setPhone(String phone) { this.phone = safe(phone); }
    public void setCompanyName(String companyName) { this.companyName = safe(companyName); }
    public void setIndustry(String industry) { this.industry = safe(industry); }
    public void setCompanySize(String companySize) { this.companySize = safe(companySize); }
    public void setCompanyDescription(String companyDescription) { this.companyDescription = safe(companyDescription); }
    public void setWebsite(String website) { this.website = safe(website); }
    public void setLocation(String location) { this.location = safe(location); }
    public void setSecurityQuestion(String securityQuestion) { this.securityQuestion = safe(securityQuestion); }
    public void setSecurityAnswer(String securityAnswer) { this.securityAnswer = safe(securityAnswer); }
}
