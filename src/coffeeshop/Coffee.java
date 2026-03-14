package coffeeshop;

public class Coffee extends MenuItem implements Preparable{
    private  int strength;

    public Coffee(String name, double basePrice, int strength) {
        super(name, basePrice);
        this.strength = strength;
    }


    @Override
    public void prepare() {
        System.out.println("Preparing " + name + " (strength: " + strength + ")");
    }

    public int getStrength() {
        return strength;
    }
}
