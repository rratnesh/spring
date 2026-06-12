package DI;

import java.util.List;

public class OrderProcessor {

    RazorPay razorPay = new RazorPay();
    StripePay stripePay = new StripePay();

    public void processOrder(List<Item> items) {
        Integer total = 0;
        for (Item item : items) {
            total += item.price;
        }
//        boolean result = razorPay.makePayment(total);
        boolean result = stripePay.doPayment(total);
        System.out.println("Total Payment" + total);
        if (result) {
            System.out.println("Order Processed");
        } else {
            System.out.println("Order failed");
        }
    }
}
