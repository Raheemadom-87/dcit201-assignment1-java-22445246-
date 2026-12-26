// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 4
public class EmailNotification extends Notification implements Schedulable {
    // We initialize the inherited properties
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    // We then override getChannel() to return the name of the notification type
    @Override
    public String getChannel() {
        return "Email";
    }

    // We then override isValidRecipient()
    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }
        int atIndex = recipient.indexOf('@');
        int dotIndex = recipient.lastIndexOf('.');
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < recipient.length() - 1;
    }

    // We now override the getCost to return 0.0 since Email is free
    @Override
    public double getCost() {
        return 0.0;
    }

    // We finally override schedule(String dateTime) to return Email schedules
    @Override
    public String schedule(String dateTime) {
        return String.format("[Email] Scheduled to %s at %s", getRecipient(), dateTime);
    }
}
