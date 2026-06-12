package DI;

import java.util.List;

public class OrderProcessor {

    PaymentGateway paymentGateway;

    public OrderProcessor(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void processOrder(List<Item> items) {
        Integer total = 0;
        for (Item item : items) {
            total += item.price;
        }
        boolean result = paymentGateway.processPayment(total);
        System.out.println("Total Payment" + total);
        if (result) {
            System.out.println("Order Processed");
        } else {
            System.out.println("Order failed");
        }
    }
}
