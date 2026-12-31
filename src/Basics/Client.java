package Basics;

public class Client {
    public static void main(String[] args) {
        PaymentService pm = new PaymentService();

        pm.addPaymentMethod("RathinCredit" , new CreditCard("1234" , "Rathin Kiran"));
        pm.addPaymentMethod("RathinDebit" , new DebitCard("5678" , "Rathin Kiran"));
        pm.addPaymentMethod("RathinUPI" , new UPI("rathin1234"));
        pm.addPaymentMethod("RathinWallet" , new Wallet("Rathinwallet5678"));

        pm.makePayment("RathinCredit");
        pm.makePayment("RathinDebit");
//        pm.makePayment("RathinWallet");

    }
}
