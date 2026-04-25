package homeservicessystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * NotificationManager — singleton that holds all in-app notifications.
 *
 * A Notification is created whenever:
 *   - A provider accepts or rejects a customer booking
 *   - A new booking arrives for a provider
 *   - A booking is cancelled by a customer
 *   - A service is marked completed
 *
 * Each notification belongs to one userId (the recipient).
 * Unread notifications drive the badge count on the sidebar.
 */
public class NotificationManager {

    // ── Singleton ────────────────────────────────────────────────────────────
    private static NotificationManager instance;
    public static NotificationManager getInstance() {
        if (instance == null) instance = new NotificationManager();
        return instance;
    }

    // ── Notification record ──────────────────────────────────────────────────
    public static class Notification {
        public enum Type { BOOKING_ACCEPTED, BOOKING_REJECTED, NEW_REQUEST,
            BOOKING_CANCELLED, BOOKING_COMPLETED }

        private static int counter = 1;

        public final int    id;
        public final String recipientId;
        public final Type   type;
        public final String title;
        public final String body;
        public final LocalDateTime createdAt;
        public boolean read;

        public Notification(String recipientId, Type type, String title, String body) {
            this.id          = counter++;
            this.recipientId = recipientId;
            this.type        = type;
            this.title       = title;
            this.body        = body;
            this.createdAt   = LocalDateTime.now();
            this.read        = false;
        }

        public String getFormattedTime() {
            LocalDateTime now = LocalDateTime.now();
            long minutes = java.time.Duration.between(createdAt, now).toMinutes();
            if (minutes < 1)  return "Just now";
            if (minutes < 60) return minutes + "m ago";
            long hours = minutes / 60;
            if (hours < 24)   return hours + "h ago";
            return createdAt.format(DateTimeFormatter.ofPattern("dd MMM"));
        }

        public String getIcon() {
            switch (type) {
                case BOOKING_ACCEPTED:   return "✅";
                case BOOKING_REJECTED:   return "❌";
                case NEW_REQUEST:        return "🔔";
                case BOOKING_CANCELLED:  return "⚠️";
                case BOOKING_COMPLETED:  return "🏆";
                default:                 return "📌";
            }
        }
    }

    // ── Storage ──────────────────────────────────────────────────────────────
    private final List<Notification> notifications = new ArrayList<>();

    // ── Listener interface ───────────────────────────────────────────────────
    public interface BadgeListener {
        void onBadgeChanged(String userId, int unreadCount);
    }
    private final List<BadgeListener> listeners = new ArrayList<>();

    public void addBadgeListener(BadgeListener l)    { listeners.add(l); }
    public void removeBadgeListener(BadgeListener l) { listeners.remove(l); }

    private void notifyListeners(String userId) {
        int count = getUnreadCount(userId);
        for (BadgeListener l : listeners) l.onBadgeChanged(userId, count);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  PUBLIC API — creating notifications
    // ═══════════════════════════════════════════════════════════════════════

    public void notifyBookingAccepted(Booking b) {
        push(new Notification(
                b.getCustomerId(),
                Notification.Type.BOOKING_ACCEPTED,
                "Booking Accepted!",
                b.getProviderName() + " accepted your booking for \"" + b.getServiceName() + "\"."
        ));
    }

    public void notifyBookingRejected(Booking b) {
        push(new Notification(
                b.getCustomerId(),
                Notification.Type.BOOKING_REJECTED,
                "Booking Rejected",
                b.getProviderName() + " could not accept your \"" + b.getServiceName() + "\" booking."
        ));
    }

    public void notifyNewRequest(Booking b) {
        push(new Notification(
                b.getProviderId(),
                Notification.Type.NEW_REQUEST,
                "New Booking Request",
                b.getCustomerName() + " booked \"" + b.getServiceName() + "\" for " + b.getFormattedDateTime() + "."
        ));
    }

    public void notifyBookingCancelled(Booking b) {
        push(new Notification(
                b.getProviderId(),
                Notification.Type.BOOKING_CANCELLED,
                "Booking Cancelled",
                b.getCustomerName() + " cancelled their \"" + b.getServiceName() + "\" booking."
        ));
    }

    public void notifyBookingCompleted(Booking b) {
        push(new Notification(
                b.getCustomerId(),
                Notification.Type.BOOKING_COMPLETED,
                "Service Completed",
                b.getServiceName() + " by " + b.getProviderName() + " is marked complete. Please leave a rating!"
        ));
    }

    // ── Internal push ────────────────────────────────────────────────────────
    private void push(Notification n) {
        notifications.add(0, n);
        notifyListeners(n.recipientId);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  PUBLIC API — reading notifications
    // ═══════════════════════════════════════════════════════════════════════

    public List<Notification> getFor(String userId) {
        List<Notification> result = new ArrayList<>();
        for (Notification n : notifications)
            if (n.recipientId.equals(userId)) result.add(n);
        return result;
    }

    public int getUnreadCount(String userId) {
        int count = 0;
        for (Notification n : notifications)
            if (n.recipientId.equals(userId) && !n.read) count++;
        return count;
    }

    public void markAllRead(String userId) {
        for (Notification n : notifications)
            if (n.recipientId.equals(userId)) n.read = true;
        notifyListeners(userId);
    }

    public void markRead(int notificationId, String userId) {
        for (Notification n : notifications)
            if (n.id == notificationId) { n.read = true; break; }
        notifyListeners(userId);
    }

    public void clearAll(String userId) {
        notifications.removeIf(n -> n.recipientId.equals(userId));
        notifyListeners(userId);
    }
}