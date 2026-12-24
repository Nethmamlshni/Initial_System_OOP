import java.time.LocalDateTime;
// Simple notification class to simulate sending messages to users.
public class Notification {
    private final String message;
    private final String recipient;
    private final LocalDateTime sentAt = LocalDateTime.now();

    public Notification(String recipient, String message) {
        this.recipient = recipient; this.message = message;
    }
    public void send() {
        System.out.println("  [NOTIFICATION] To: " + recipient + " | " + message + " | " + sentAt);
    }
}
