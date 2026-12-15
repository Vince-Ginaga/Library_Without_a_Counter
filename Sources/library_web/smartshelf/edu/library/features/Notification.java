package edu.library.features;

import java.time.LocalDateTime;

/** A notification delivered to one library user. */
public class Notification {
    private final int notificationId;
    private final int userId;
    private final String message;
    private final LocalDateTime dateSent;
    private boolean read;

    public Notification(int notificationId, int userId, String message) {
        if (notificationId < 1 || userId < 1) throw new IllegalArgumentException("Invalid notification or user ID.");
        if (message == null || message.isBlank()) throw new IllegalArgumentException("Message is required.");
        this.notificationId = notificationId;
        this.userId = userId;
        this.message = message.trim();
        this.dateSent = LocalDateTime.now();
        this.read = false;
    }

    public int getNotificationId() { return notificationId; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public LocalDateTime getDateSent() { return dateSent; }
    public String getStatus() { return read ? "Read" : "Unread"; }
    public boolean isRead() { return read; }

    public void markAsRead() { read = true; }
    public void markAsUnread() { read = false; }
    public boolean belongsTo(int requestedUserId) { return userId == requestedUserId; }
    public String displayMessage() {
        return dateSent.toLocalDate() + " - " + message + " (" + getStatus() + ")";
    }
}
