// STUDENT NAME: RAHEEM NORTEI ADOM
// STUDENT ID: 22445246
// QUESTION NUMBER: 4
public class NotificationTest {
    // We first add one notification of each type
    SmsNotification sms = new SmsNotification("0244568979","See you on the other side");
    EmailNotification email = new EmailNotification("rnadom001@st.ug.edu.gh","What is your name?");
    PushNotification push = new PushNotification("tok_90208977408979","My name is Raheem.");
    //One with SMS longer than 160 characters
    SmsNotification smslg = new SmsNotification("0244592872","I am writing to you to ask for an opportunity to serve as an accountant in your reputable company.");
    // One with invalid recipient
    PushNotification pushIv = new PushNotification("Haruna","Hello world!");



    Notification[] notifications = {sms,email,push,smslg,pushIv};


    public void main(String[] args){
        NotificationService service = new NotificationService();
        // We are adding the notifications of each type
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(smslg);
        service.add(pushIv);

        System.out.println("sendAll() TEST");
        for(Notification notification : notifications){
            System.out.println(notification.send());
    }
        // To print the total cost, we first create an object from the NotificationService class


        System.out.println("\nscheduleAll() TEST");
        service.scheduleAll("2:30 PM");



    }


    }

