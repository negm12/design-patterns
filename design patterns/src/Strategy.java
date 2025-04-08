interface PaymentStrategy{
    void pay(int amount);
}

class CardPayment implements PaymentStrategy{

    @Override
    public void pay(int amount) {
        System.out.println(amount + " total amount paid by credit card");
    }
}

class Instapayment implements PaymentStrategy{

    @Override
    public void pay(int amount) {
        System.out.println(amount + " total amount paid by insta pay");
    }
}






public class Strategy {

    PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public  void checkOut(int amount){
        paymentStrategy.pay(amount);
    }
}
