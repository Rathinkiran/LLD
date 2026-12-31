package Basics;

public class Card implements PaymentMethod{
    protected String cardNo;
    protected String userName;

    /*
    Types of access modifiers
    1.default one : package private - available within same package
    2.public  - available everywhere
    3.private - available within only the same class
    4.protected - available within same class and its child class
     */

    public Card(String cardNo , String name)
    {
        this.cardNo = cardNo;
        this.userName = name;
    }

    public String getCardNo()
    {
        return cardNo;
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public void pay() {

    }
}
