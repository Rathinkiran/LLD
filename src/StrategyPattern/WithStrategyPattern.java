package StrategyPattern;


interface Strategy {
    void processPayment();

}

class CreditCard implements Strategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via Credit Card");
    }
}

class DebitCard implements Strategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via Debit Card");
    }
}

class UPI implements Strategy{

    @Override
    public void processPayment() {
        System.out.println("Making payment via UPI");
    }
}

class PaymentServiceIn {
    private Strategy strategy;

    public void setPaymentStrategy(Strategy strategy)
    {
        this.strategy = strategy;
    }

    public void pay()
    {
        strategy.processPayment();
    }
}
public class WithStrategyPattern {
    public static void main(String[] args)
    {
        PaymentServiceIn paymentservice = new PaymentServiceIn();


        paymentservice.setPaymentStrategy(new UPI());
        paymentservice.pay();

        paymentservice.setPaymentStrategy(new CreditCard());
        paymentservice.pay();

        paymentservice.setPaymentStrategy(new DebitCard());
        paymentservice.pay();

    }
}
