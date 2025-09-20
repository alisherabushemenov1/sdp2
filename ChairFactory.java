public abstract class ChairFactory {

    /**
     * Factory method - subclasses decide which chair to create
     * This is the core of the Factory Method pattern
     */
    public abstract Chair createChair();

    /**
     * Business logic that uses the factory method
     * Demonstrates how client code works with the factory
     */
    public void processChairOrder() {
        Chair chair = createChair();
        System.out.println("Processing order for: " + chair);
        chair.sitOn();
        System.out.println("Order completed!\n");
    }

    /**
     * Additional business method showing factory usage
     */
    public void displayChairInfo() {
        Chair chair = createChair();
        System.out.println("=== Chair Information ===");
        System.out.println("Style: " + chair.getStyle());
        System.out.println("Material: " + chair.getMaterial());
        System.out.println("Price: $" + chair.getPrice());
        System.out.println("========================\n");
    }
}