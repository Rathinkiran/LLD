package Basics2;

public class Client {
    public static void main(String[] args) {
        PaymentService ps = new PaymentService();
        ps.addPaymentMethod("RathinCreditCard" , new CreditCard("123" , "Rathin"));
        ps.makePayment("RathinCreditCard" , 8500);
    }
}
