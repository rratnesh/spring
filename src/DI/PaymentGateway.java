package DI;

public interface PaymentGateway {
    public boolean processPayment(Integer amount);
}
