package StructuralPatterns.AdapterPattern;

public class Client {
    public static void main(String[] args) {
        NotificationService emailService = new EmailNotificationService();
        emailService.send("customer@1.com" , "Order confirmation" , "your order has been recieved");

        //NotificationService gridService = new SendGridThirdPartyService();
        //will be getting a error , coz NotificationService doesnt get support emailService

        NotificationService emailServiceusingSendGrid = new SendGridAdapter(new SendGridThirdPartyService());
        emailServiceusingSendGrid.send("customer@1.com" , "Order confirmation" , "your order has been recieved");
    }
}
