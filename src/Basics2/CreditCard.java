package Basics2;

public class CreditCard extends Card{
    String cardNumber;
    public CreditCard(String cardNo, String name) {
        super(cardNo, name);
        this.cardNumber = getCardNo();
    }

    @Override
    public void pay(int amount)
    {
        System.out.println("making payment via a CreditCard " +cardNumber+ " and an amount of " +amount);
    }
}
