public class VictorianChair implements Chair {
    private static final String STYLE = "Victorian";
    private static final String MATERIAL = "Mahogany wood with velvet upholstery";
    private static final int PRICE = 350;

    @Override
    public void sitOn() {
        System.out.println("Sitting elegantly on a luxurious Victorian chair with ornate carvings");
    }

    @Override
    public String getStyle() {
        return STYLE;
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public String getMaterial() {
        return MATERIAL;
    }

    @Override
    public String toString() {
        return String.format("%s Chair - %s ($%d)", STYLE, MATERIAL, PRICE);
    }
}