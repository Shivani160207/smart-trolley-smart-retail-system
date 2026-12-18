import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Week10Demo {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   SMART RETAIL SYSTEM");
        System.out.println("   WEEK 10 - MODULE IV");
        System.out.println("   COLLECTIONS, FILE HANDLING");
        System.out.println("   RECOMMENDATION HISTORY & CSV");
        System.out.println("=================================");

        // -----------------------------------------
        // CREATE PRODUCTS
        // -----------------------------------------

        Product milk = new Product(
                "P001",
                "Milk",
                50.0,
                500.0,
                20,
                "8880003770108"
        );

        Product bread = new Product(
                "P002",
                "Bread",
                40.0,
                400.0,
                15,
                "923123424327"
        );

        Product soap = new Product(
                "P003",
                "Soap",
                35.0,
                100.0,
                30,
                "123456789012345"
        );

        // -----------------------------------------
        // COLLECTION DEMONSTRATION
        // -----------------------------------------

        RetailCollectionManager manager =
                new RetailCollectionManager();

        // ArrayList
        manager.addProduct(milk);
        manager.addProduct(bread);
        manager.addProduct(soap);

        // HashMap
        manager.mapProduct(milk);
        manager.mapProduct(bread);
        manager.mapProduct(soap);

        // Stack
        manager.addAction("Customer scanned Milk");
        manager.addAction("Customer added Bread");
        manager.addAction("Customer viewed cart");

        // Vector
        manager.addCategory("Dairy");
        manager.addCategory("Bakery");
        manager.addCategory("Personal Care");

        // Display collections
        manager.displayCollections();

        // -----------------------------------------
        // HASHMAP SEARCH
        // -----------------------------------------

        System.out.println("\nHASHMAP SEARCH");

        Product searchedProduct =
                manager.findProduct("P001");

        if (searchedProduct != null) {
            System.out.println(
                    "Product found: " +
                            searchedProduct.getName()
            );
        } else {
            System.out.println("Product not found.");
        }

        // -----------------------------------------
        // STACK DEMONSTRATION
        // -----------------------------------------

        manager.showRecentActions();

        // -----------------------------------------
        // RECOMMENDATION HISTORY
        // -----------------------------------------

        RecommendationHistory history =
                new RecommendationHistory();

        history.addRecommendation(
                "Recommended Milk based on grocery purchase"
        );

        history.addRecommendation(
                "Recommended Bread based on previous purchase"
        );

        history.addRecommendation(
                "Recommended Soap based on personal care category"
        );

        history.displayHistory();

        // -----------------------------------------
        // CSV EXPORT
        // -----------------------------------------

        String csvFile = "RecommendationHistory.csv";

        history.exportToCSV(csvFile);

        // -----------------------------------------
        // FILE HANDLING
        // WRITE TO FILE
        // -----------------------------------------

        String textFile = "Week10File.txt";

        try (FileWriter writer =
                     new FileWriter(textFile)) {

            writer.write(
                    "Smart Retail System - Week 10\n"
            );

            writer.write(
                    "File handling demonstration completed.\n"
            );

            writer.write(
                    "Recommendation history exported successfully.\n"
            );

            System.out.println(
                    "\nFile written successfully."
            );

        } catch (IOException e) {

            System.out.println(
                    "File writing error: " +
                            e.getMessage()
            );
        }

        // -----------------------------------------
        // FILE HANDLING
        // READ FROM FILE
        // -----------------------------------------

        System.out.println("\nFILE CONTENT");

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(textFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                    "File reading error: " +
                            e.getMessage()
            );
        }

        // -----------------------------------------
        // READ CSV FILE
        // -----------------------------------------

        System.out.println("\nCSV FILE CONTENT");

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(csvFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                    "CSV reading error: " +
                            e.getMessage()
            );
        }

        // -----------------------------------------
        // COMPLETION
        // -----------------------------------------

        System.out.println("\n=================================");
        System.out.println("   WEEK 10 DEMO COMPLETED");
        System.out.println("=================================");
    }
}