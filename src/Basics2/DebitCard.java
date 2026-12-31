package Basics2;

public class DebitCard extends Card{
    public DebitCard(String cardNo , String name)
    {
        super(cardNo , name);
    }

    public void pay(int amount)
    {
        System.out.println("Making payment via DebitCard");
    }
}
