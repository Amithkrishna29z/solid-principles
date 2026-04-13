package service;

import model.PaymentRequest;
import payment.Payment;
import repository.PaymentRepository;

public class PaymentService {

    private PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public void processPayment(Payment payment, PaymentRequest request) {
        payment.pay(request);
        repository.save(request.getAmount());
    }

    
    
}
