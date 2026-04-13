package repository;

public class InMemoryPaymentRepository implements PaymentRepository {

    @Override
    public void save(double amount) {
        System.out.println("Saved payment: "+amount);
    }
    
}
