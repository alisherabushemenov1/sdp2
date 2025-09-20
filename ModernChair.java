public class ModernChair implements Chair {
    private static final String STYLE = "Modern";
    private static final String MATERIAL = "Steel frame with leather cushioning";
    private static final int PRICE = 200;

    @Override
    public void sitOn() {
        System.out.println("Sitting comfortably on a sleek modern chair with minimalist design");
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