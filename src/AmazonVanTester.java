/**
 * Tests the AmazonVan and Cargo classes.
 */
public class AmazonVanTester {
    public static void main(String[] args) {
        // Create Cargo objects
        Cargo cargo1 = new Cargo("Electronics", 120.5);
        Cargo cargo2 = new Cargo("Books", 75.3);

        // Create AmazonVan objects using both constructors
        AmazonVan van1 = new AmazonVan(cargo1, 80, "White", 6.7, "Gianna", "Rock");
        AmazonVan van2 = new AmazonVan();

        // Print each object (the objects defined above)
        System.out.println(van1);
        System.out.println(van2);

        // Call a behavior method with parameters
        van1.accelerate(20);

        // Print updated speed
        System.out.println("After accelerating: " + van1.getSpeed() + " mph");
        
        // Call one behavior method without parameters
        van1.honk();

    
    }
}