package DI;

public class Item {
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Item(String name) {
        this.name = name;
    }

    public Item(Integer price, String name) {
        this.price = price;
        this.name = name;
    }

    Integer price;
}
