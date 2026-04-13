import model.PaymentRequest;
import payment.Payment;
import payment.UpiPayment;
import repository.InMemoryPaymentRepository;
import repository.PaymentRepository;
import service.PaymentService;

public class Main {
    public static void main(String[] args) {

        PaymentRepository repository = new InMemoryPaymentRepository();
        PaymentService service = new PaymentService(repository);

        PaymentRequest request = new PaymentRequest(500);

        Payment payment = new UpiPayment();

        service.processPayment(payment, request);
    }

}
