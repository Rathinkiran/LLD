package Basics;

public class UPI implements PaymentMethod{

    String upiId;

    public UPI(String id)
    {
        this.upiId = id;
    }

    public void pay()
    {
        System.out.println("making payment via UPI "+upiId);
    }
}
