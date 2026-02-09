package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Model.JobSeeker;
import util.DBConnection;

public class JobSeekerDAO {

	// 🔹 Job Seeker Registration
	public boolean registerJobSeeker(JobSeeker js) {

		String userSql = "INSERT INTO USERS (NAME, EMAIL, PASSWORD, ROLE, PHONE, SECURITY_QUESTION, SECURITY_ANSWER) " +
				"VALUES (?, ?, ?, 'JOB_SEEKER', ?, ?, ?)";

		String profileSql = "INSERT INTO JOB_SEEKER_PROFILE (SEEKER_ID) VALUES (?)";

		try (Connection con = DBConnection.getConnection()) {

			con.setAutoCommit(false);  // transaction start

			// 1️⃣ Insert into USERS
			try (PreparedStatement psUser = con.prepareStatement(userSql, new String[]{"USER_ID"})) {

				psUser.setString(1, js.getName());
				psUser.setString(2, js.getEmail());
				psUser.setString(3, js.getPassword());
				psUser.setString(4, js.getPhone());
				psUser.setString(5, js.getSecurityQuestion());
				psUser.setString(6, js.getSecurityAnswer());

				int rows = psUser.executeUpdate();

				if (rows == 0) {
					con.rollback();
					return false;
				}

				// 2️⃣ Get generated USER_ID
				try (ResultSet rs = psUser.getGeneratedKeys()) {
					if (rs.next()) {
						int userId = rs.getInt(1);

						// 3️⃣ Insert into JOB_SEEKER_PROFILE
						try (PreparedStatement psProfile = con.prepareStatement(profileSql)) {
							psProfile.setInt(1, userId);
							psProfile.executeUpdate();
						}
					}
				}
			}

			con.commit(); // transaction success
			System.out.println("✅ Job Seeker registered successfully!");
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("❌ Registration failed: " + e.getMessage());
		}

		return false;
	}
}
