interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}


class NotificationService {

    public void notifyUser(Notification notification) {  // here Notification accepts both email and sms notification
        // here java does not know but while runtime it finds which send use , this is called runtime polymorphism
        notification.send("Order Placed Successfully");
    }
}

public class Main {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.notifyUser(new EmailNotification());  // EmailNotification object created and passed to notifyUser
        service.notifyUser(new SMSNotification());
    }
}