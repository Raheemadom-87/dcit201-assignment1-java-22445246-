// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 4
public class PushNotification extends Notification {
    // We initialize all the inherited properties
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    // We now override getChannel() to return the name of the notification type
    @Override
    public String getChannel() {
        return "Push";
    }

    // We then override isValidRecipient() to return a valid device token that starts with tok_
    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null && recipient.startsWith("tok_") && recipient.length() >= 12;
    }

    // We finally override getCost() to return 0.0 since push notifications are free
    @Override
    public double getCost() {
        return 0.0;
    }
}
