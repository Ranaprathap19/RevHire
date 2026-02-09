package service;

import java.util.Collections;
import java.util.List;
import dao.NotificationDAO;
import Model.Notification;

public class NotificationService {

    private final NotificationDAO dao = new NotificationDAO();

    // STEP 1 — GET NOTIFICATIONS
    public List<Notification> getNotifications(int userId) {
        if (userId <= 0) {
            System.out.println("❌ Invalid user ID");
            return Collections.emptyList();
        }
        return dao.getNotifications(userId);
    }

    // STEP 2 — ALIAS METHOD
    public List<Notification> getUserNotifications(int userId) {
        return getNotifications(userId);
    }

    // STEP 3 — MARK AS READ
    public void markNotificationsRead(int userId) {
        if (userId <= 0) {
            System.out.println("❌ Invalid user ID");
            return;
        }
        dao.markAsRead(userId);
    }

    // STEP 4 — ADD NOTIFICATION
    public void addNotification(int userId, String message) {
        if (userId <= 0 || message == null || message.trim().isEmpty()) {
            System.out.println("❌ Notification not added (invalid data)");
            return;
        }
        dao.addNotification(userId, message.trim());
    }
}
