public class ModernChairFactory extends ChairFactory {

    @Override
    public Chair createChair() {
        System.out.println("Creating a Modern chair with minimalist design...");
        return new ModernChair();
    }
}