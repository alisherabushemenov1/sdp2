public class VictorianChairFactory extends ChairFactory {

    @Override
    public Chair createChair() {
        System.out.println("Creating a Victorian chair with ornate details...");
        return new VictorianChair();
    }
}