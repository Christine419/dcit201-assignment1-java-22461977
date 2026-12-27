// Name: Christine Agyeiwaa Opare | Student ID: 22461977 | Question: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your registration has been confirmed. Please check your student portal."));
        service.add(new EmailNotification("student@example.com",
                "Your assignment feedback is now available."));
        service.add(new PushNotification("tok_1234567890",
                "You have a new notification."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));

        String longMessage = "This is a long SMS message. ".repeat(7);
        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("Sending notifications:");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\nScheduling valid schedulable notifications:");
        service.scheduleAll("2027-01-05 09:00");
    }
}
