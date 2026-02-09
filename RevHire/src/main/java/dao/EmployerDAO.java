package dao;

import java.sql.*;
import Model.Employer;
import util.DBConnection;

public class EmployerDAO {

    // 🔹 EMPLOYER REGISTRATION (NOW RETURNS BOOLEAN)
    public boolean registerEmployer(Employer emp) {

        String userSql =
                "INSERT INTO USERS (NAME, EMAIL, PASSWORD, ROLE, PHONE, SECURITY_QUESTION, SECURITY_ANSWER) " +
                        "VALUES (?, ?, ?, 'EMPLOYER', ?, ?, ?)";

        String empSql =
                "INSERT INTO EMPLOYER_PROFILE (EMPLOYER_ID, COMPANY_NAME, INDUSTRY, COMPANY_SIZE, COMPANY_DESCRIPTION, WEBSITE, LOCATION) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int employerId;

            // 🔹 STEP 1 — Insert into USERS
            try (PreparedStatement psUser = con.prepareStatement(userSql, new String[]{"USER_ID"})) {

                psUser.setString(1, emp.getName());
                psUser.setString(2, emp.getEmail());
                psUser.setString(3, emp.getPassword());
                psUser.setString(4, emp.getPhone());
                psUser.setString(5, emp.getSecurityQuestion());
                psUser.setString(6, emp.getSecurityAnswer());

                if (psUser.executeUpdate() == 0) {
                    throw new SQLException("User insert failed");
                }

                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) {
                        employerId = rs.getInt(1);
                    } else {
                        throw new SQLException("Failed to retrieve USER_ID");
                    }
                }
            }

            // 🔹 STEP 2 — Insert into EMPLOYER_PROFILE
            try (PreparedStatement psEmp = con.prepareStatement(empSql)) {

                psEmp.setInt(1, employerId);
                psEmp.setString(2, emp.getCompanyName());
                psEmp.setString(3, emp.getIndustry());
                psEmp.setString(4, emp.getCompanySize());
                psEmp.setString(5, emp.getCompanyDescription());
                psEmp.setString(6, emp.getWebsite());
                psEmp.setString(7, emp.getLocation());

                if (psEmp.executeUpdate() == 0) {
                    throw new SQLException("Employer profile insert failed");
                }
            }

            con.commit();
            return true;  // ✅ SUCCESS

        } catch (Exception e) {

            try {
                if (con != null) con.rollback();
            } catch (SQLException ignored) {}

            e.printStackTrace();
            return false;  // ❌ FAILED

        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException ignored) {}
        }
    }


    // 🔹 UPDATE COMPANY PROFILE
    public boolean updateCompanyProfile(Employer emp) {

        String sql =
                "UPDATE EMPLOYER_PROFILE SET COMPANY_NAME=?, INDUSTRY=?, COMPANY_SIZE=?, " +
                        "COMPANY_DESCRIPTION=?, WEBSITE=?, LOCATION=? WHERE EMPLOYER_ID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getCompanyName());
            ps.setString(2, emp.getIndustry());
            ps.setString(3, emp.getCompanySize());
            ps.setString(4, emp.getCompanyDescription());
            ps.setString(5, emp.getWebsite());
            ps.setString(6, emp.getLocation());
            ps.setInt(7, emp.getEmployerId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
