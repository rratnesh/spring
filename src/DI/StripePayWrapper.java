package DI;

public class StripePayWrapper implements PaymentGateway {
    StripePay stripePay = new StripePay();

    @Override
    public boolean processPayment(Integer amount) {
        return stripePay.doPayment(amount);
    }
}
