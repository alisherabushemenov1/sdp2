public class ArtDecoChairFactory extends ChairFactory {

    @Override
    public Chair createChair() {
        System.out.println("Creating an Art Deco chair with geometric styling...");
        return new ArtDecoChair();
    }
}