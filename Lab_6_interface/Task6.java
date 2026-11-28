package Lab_6_interface;


interface Notifier {
    void sendNotification(String message);
}

class EmailNotifier implements Notifier {
    public void sendNotification(String message) {
        System.out.println("Email Notification:");
        System.out.println(message);
    }
}

class SMSNotifier implements Notifier {
    public void sendNotification(String message) {
        System.out.println("SMS Notification:");
        System.out.println(message);
    }
}

public class Task6 {
    public static void main(String[] args) {
        EmailNotifier email = new EmailNotifier();
        SMSNotifier sms = new SMSNotifier();

        String msg = "Lab submission deadline is Friday.";

        email.sendNotification(msg);

        System.out.println();

        sms.sendNotification(msg);
    }
}
