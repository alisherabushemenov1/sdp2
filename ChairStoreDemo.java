public class ChairStoreDemo {

    public static void main(String[] args) {
        System.out.println("=== FACTORY METHOD PATTERN DEMONSTRATION ===\n");

        // Demonstrate basic factory method usage
        demonstrateBasicFactoryMethod();

        // Show easy extensibility
        demonstrateExtensibility();

        // Practical scenarios
        demonstratePracticalUsage();

        // Compare different chair types
        compareChairs();
    }

    /**
     * Basic demonstration of Factory Method pattern
     */
    private static void demonstrateBasicFactoryMethod() {
        System.out.println("1. BASIC FACTORY METHOD USAGE:");
        System.out.println("==============================");

        ChairFactory victorianFactory = new VictorianChairFactory();
        ChairFactory modernFactory = new ModernChairFactory();

        victorianFactory.processChairOrder();
        modernFactory.processChairOrder();
    }

    /**
     * Shows how easy it is to add new chair types
     */
    private static void demonstrateExtensibility() {
        System.out.println("2. EXTENSIBILITY DEMONSTRATION:");
        System.out.println("===============================");

        ChairFactory artDecoFactory = new ArtDecoChairFactory();
        artDecoFactory.processChairOrder();
    }

    /**
     * Practical usage scenarios
     */
    private static void demonstratePracticalUsage() {
        System.out.println("3. PRACTICAL USAGE SCENARIOS:");
        System.out.println("=============================");

        // Customer service scenario
        serveCustomer("Victorian");
        serveCustomer("Modern");
        serveCustomer("Art Deco");

        // Unknown style handling
        serveCustomer("Scandinavian");
    }

    /**
     * Serves a customer based on their style preference
     */
    private static void serveCustomer(String preferredStyle) {
        System.out.println("Customer wants a " + preferredStyle + " chair:");

        ChairFactory factory = getFactoryForStyle(preferredStyle);
        if (factory != null) {
            factory.displayChairInfo();
        } else {
            System.out.println("Sorry, " + preferredStyle + " style is not available.\n");
        }
    }

    /**
     * Factory selector - demonstrates Open/Closed principle
     */
    private static ChairFactory getFactoryForStyle(String style) {
        switch (style.toLowerCase()) {
            case "victorian":
                return new VictorianChairFactory();
            case "modern":
                return new ModernChairFactory();
            case "art deco":
                return new ArtDecoChairFactory();
            default:
                return null;
        }
    }

    /**
     * Compare different chair types
     */
    private static void compareChairs() {
        System.out.println("4. CHAIR COMPARISON:");
        System.out.println("===================");

        ChairFactory[] factories = {
                new VictorianChairFactory(),
                new ModernChairFactory(),
                new ArtDecoChairFactory()
        };

        for (ChairFactory factory : factories) {
            Chair chair = factory.createChair();
            System.out.printf("%-10s chair: $%d - %s%n",
                    chair.getStyle(), chair.getPrice(), chair.getMaterial());
        }
        System.out.println();
    }
}