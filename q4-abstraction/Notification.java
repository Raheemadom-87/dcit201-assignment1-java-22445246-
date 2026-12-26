public abstract class Notification {
    // We first declare its properties
    private final String recipient;
    private final String message;

    // We write a constructor
    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    // We now write getters for the properties
    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    // We now declare the given abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        if(!isValidRecipient()){
            return String.format("[%s] failed to send: Invalid recipient '%s'", getChannel(), recipient);
        }

        String preview = (message != null && message.length() > 30)
                ? message.substring(0, 30) + "..."
                : (message != null ? message : "");

        return String.format("[%s] Sent to %s: \"%s\" (Cost: GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }

}
