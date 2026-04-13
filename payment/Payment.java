package payment;

import model.PaymentRequest;

public interface Payment {
    void pay(PaymentRequest request);
}
