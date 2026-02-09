package Model;

import java.sql.Timestamp;

public class Notification {

    private int notificationId;
    private int userId;          // ⭐ STEP-5 ADD
    private String message;
    private String isRead;
    private Timestamp createdAt;

    // =====================================================
    // 🔹 STEP 5 — FULL CONSTRUCTOR
    // =====================================================
    public Notification(int notificationId, int userId, String message,
                        String isRead, Timestamp createdAt) {

        this.notificationId = notificationId;
        this.userId = userId;
        this.message = safe(message);
        this.isRead = safe(isRead);
        this.createdAt = createdAt;
    }

    // 🔹 DEFAULT CONSTRUCTOR (IMPORTANT for DAO)
    public Notification() {}

    private String safe(String value) {
        return value == null ? "" : value;
    }

    // =====================================================
    // 🔹 GETTERS
    // =====================================================
    public int getNotificationId() { return notificationId; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public String getIsRead() { return isRead; }
    public Timestamp getCreatedAt() { return createdAt; }

    // =====================================================
    // 🔹 SETTERS (STEP-5 BEHAVIOR)
    // =====================================================
    public void setNotificationId(int notificationId) { this.notificationId = notificationId; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setMessage(String message) { this.message = safe(message); }
    public void setIsRead(String isRead) { this.isRead = safe(isRead); }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
