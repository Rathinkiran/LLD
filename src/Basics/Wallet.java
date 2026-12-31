package Basics;

public class Wallet implements PaymentMethod{
    String walletId;

    Wallet(String id)
    {
        this.walletId = id;
    }

    public void pay()
    {
        System.out.println("Making payment via Wallet "+walletId);
    }
}
