package coffeeshop;

public enum Size {
    SMALL(200,2.0),
    MEDIUM(350,3.5),
    LARGE(500,4.5);

    private final int ml;
    private final double priceMultiplier;


    Size(int ml, double priceMultiplier) {
        this.ml = ml;
        this.priceMultiplier = priceMultiplier;
    }

    public int getMl() {
        return ml;
    }

    public double getPriceMultiplier() {
        return priceMultiplier;
    }
}
