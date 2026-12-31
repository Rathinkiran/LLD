package StrategyPattern;


class PaymentService {
    public void processPayment(String paymentMethod)
    {
        if(paymentMethod.equals("CreditCard"))
        {
            System.out.println("Making payment via Credit Card");
        }
        else if(paymentMethod.equals("DebitCard"))
        {
            System.out.println("Making payment via Debit Card");
        }
        else if(paymentMethod.equals("UPI"))
        {
            System.out.println("Making payment via UPI");
        }
        else {
            System.out.println("Unsupported payment type");
        }
    }
}
public class WithoutStrategyPattern
{
    public static void main(String[] args) {
        PaymentService paymentservice = new PaymentService();

        paymentservice.processPayment("CreditCard");
    }



}
