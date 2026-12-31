package StructuralPatterns.AdapterPattern;

public class SendGridThirdPartyService {
    public void sendEmail(String recipient , String title , String body)
    {
        System.out.println("Sending email via SendGrid to" + recipient);
        System.out.println("Title : " + title);
        System.out.println("Body: " +body);
    }
}
