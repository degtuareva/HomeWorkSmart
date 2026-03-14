package coffeeshop;

public abstract class MenuItem {
    protected String name;
    protected double price;

    public MenuItem(String name, double basePrice) {
        this.name = name;
        this.price = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
