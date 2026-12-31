package StructuralPatterns.AdapterPattern;

public class SendGridAdapter implements NotificationService{
    private SendGridThirdPartyService sendGridService;

    public SendGridAdapter(SendGridThirdPartyService sendGridService)
    {
        this.sendGridService = sendGridService;
    }
    public void send(String to , String subject , String body)
    {
        //Adapter Method -> conver parameters and calls to sendGrid Method
       sendGridService.sendEmail(to , subject , body);
       // Now our code is easily extensible
    }
}
