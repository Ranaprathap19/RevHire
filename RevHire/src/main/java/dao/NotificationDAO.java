package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Model.Notification;
import util.DBConnection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NotificationDAO {

    private static final Logger logger = LogManager.getLogger(NotificationDAO.class);

    // =====================================================
    // 🔔 ADD NOTIFICATION
    // =====================================================
    public void addNotification(int userId, String message) {

        String sql = "INSERT INTO NOTIFICATIONS (USER_ID, MESSAGE) VALUES (?, ?)";

        logger.info("Creating notification for userId={} | message={}", userId, message);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, message);
            ps.executeUpdate();

            logger.info("Notification stored successfully for userId={}", userId);

        } catch (Exception e) {
            logger.error("Error adding notification for userId={}", userId, e);
        }
    }

    // =====================================================
    // 🔔 GET USER NOTIFICATIONS
    // =====================================================
    public List<Notification> getNotifications(int userId) {

        logger.info("Fetching notifications for userId={}", userId);

        List<Notification> list = new ArrayList<>();

        String sql = "SELECT NOTIFICATION_ID, USER_ID, MESSAGE, IS_READ, CREATED_AT " +
                "FROM NOTIFICATIONS WHERE USER_ID=? ORDER BY CREATED_AT DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Notification(
                            rs.getInt("NOTIFICATION_ID"),
                            rs.getInt("USER_ID"),
                            rs.getString("MESSAGE"),
                            rs.getString("IS_READ"),
                            rs.getTimestamp("CREATED_AT")
                    ));
                }
            }

            logger.info("Total notifications fetched for userId={} : {}", userId, list.size());

        } catch (Exception e) {
            logger.error("Error fetching notifications for userId={}", userId, e);
        }

        return list;
    }

    // =====================================================
    // 🔔 MARK NOTIFICATIONS AS READ
    // =====================================================
    public void markAsRead(int userId) {

        String sql = "UPDATE NOTIFICATIONS SET IS_READ='YES' WHERE USER_ID=?";

        logger.info("Marking notifications as read for userId={}", userId);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            int updated = ps.executeUpdate();

            logger.info("Notifications marked as read for userId={} | updatedRows={}", userId, updated);

        } catch (Exception e) {
            logger.error("Error marking notifications as read for userId={}", userId, e);
        }
    }
}
