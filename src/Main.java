import DI.Item;
import DI.OrderProcessor;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Item> items = new ArrayList<>();
        items.add(new Item(5, "Parle G"));
        items.add(new Item(10, "Kurkure"));
        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.processOrder(items);
    }
}