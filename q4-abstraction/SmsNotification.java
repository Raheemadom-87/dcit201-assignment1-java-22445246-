// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 4
public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    // We now override the method getChannel()
    @Override
    public String getChannel(){
        return "SMS";
    }

    // We then override the method isValidRecipient()
    @Override
    public boolean isValidRecipient(){
        String recipient = getRecipient();
        return recipient != null && recipient.matches("^0\\d{9}$");
    }

    // We now override getCost() to return the cost of every 160 characters or part of 160
    @Override
    public double getCost(){
        String message = getMessage();
        if(message == null || message.isEmpty()){
            return 0.0;
        }
        int segments = (int) Math.ceil(message.length() / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime){
        return String.format("[SMS] Scheculed to %s at %s", getRecipient(), dateTime);
    }









}
