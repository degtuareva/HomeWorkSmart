package coffeeshop;

public class Tea extends MenuItem implements Preparable{

    private String teaType;

    public Tea(String name, double basePrice, String teaType) {
        super(name, basePrice);
        this.teaType = teaType;
    }

    @Override
    public void prepare() {
        System.out.println("Preparing"+name+"("+teaType+"tea");
    }
    public String getTeaType() {
        return teaType;
    }
}
