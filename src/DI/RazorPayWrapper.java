package DI;

public class RazorPayWrapper implements PaymentGateway {

    RazorPay razorPay = new RazorPay();

    @Override
    public boolean processPayment(Integer amount) {
        return razorPay.makePayment(amount);
    }
}
