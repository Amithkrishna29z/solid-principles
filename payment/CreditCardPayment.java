package payment;

import model.PaymentRequest;

public class CreditCardPayment implements Payment {

     @Override
    public void pay(PaymentRequest request) {
        System.out.println("Paid " + request.getAmount() + " using Credit Card");
    }
}
