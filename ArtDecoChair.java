public class ArtDecoChair implements Chair {
    private static final String STYLE = "Art Deco";
    private static final String MATERIAL = "Chrome and black leather";
    private static final int PRICE = 275;

    @Override
    public void sitOn() {
        System.out.println("Sitting stylishly on an Art Deco chair with geometric patterns");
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