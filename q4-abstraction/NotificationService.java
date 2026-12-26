// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    // Our list of notifications
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable) {
                Schedulable schedulable = (Schedulable) notification;
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
