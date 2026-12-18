public class PurchaseHistoryTest {

    public static void main(String[] args) {

        // Make sure database tables exist
        DatabaseSetup.initialize();

        System.out.println(
                "Smart Retail System"
        );

        System.out.println(
                "Purchase History Test"
        );

        PurchaseHistory.showHistory();
    }
}