package Basics2;
import java.util.HashMap;

public class PaymentService {
    //add a payment and store a payment
    HashMap<String , PaymentMethod> paymentMethods;

    public PaymentService()
    {
        paymentMethods = new HashMap<>();
    }

    public void addPaymentMethod(String name , PaymentMethod pm)
    {
        paymentMethods.put(name , pm);
    }

    public void makePayment(String name , int amount)
    {
        PaymentMethod pm = paymentMethods.get(name);
        pm.pay(amount); // Run time polymorphism
    }
}
