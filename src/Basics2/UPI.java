package Basics2;

abstract class UPI implements PaymentMethod{
    String upiId;

    public UPI(String upiId)
    {
        this.upiId = upiId;
    }

    public void pay(int amount)
    {
        System.out.println("Making payment via UPI" +upiId);
    }
}
