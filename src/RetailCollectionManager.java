import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.Vector;

public class RetailCollectionManager {

    private ArrayList<Product> productList;

    private HashMap<String, Product> productMap;

    private Stack<String> recentActions;

    private Vector<String> productCategories;

    public RetailCollectionManager() {

        productList =
                new ArrayList<>();

        productMap =
                new HashMap<>();

        recentActions =
                new Stack<>();

        productCategories =
                new Vector<>();
    }


    // ==============================
    // ARRAYLIST
    // ==============================

    public void addProduct(Product product) {

        if (product == null) {
            return;
        }

        productList.add(product);

        recentActions.push(
                "Added product: "
                        + product.getName()
        );
    }


    public ArrayList<Product> getProductList() {
        return productList;
    }


    // ==============================
    // HASHMAP
    // ==============================

    public void mapProduct(Product product) {

        if (product == null) {
            return;
        }

        productMap.put(
                product.getId(),
                product
        );
    }


    public Product findProduct(
            String productId) {

        return productMap.get(productId);
    }


    // ==============================
    // STACK
    // ==============================

    public void addAction(
            String action) {

        if (action != null &&
                !action.trim().isEmpty()) {

            recentActions.push(action);
        }
    }


    public void showRecentActions() {

        System.out.println(
                "\nRECENT ACTIONS - STACK"
        );

        if (recentActions.isEmpty()) {

            System.out.println(
                    "No recent actions."
            );

            return;
        }

        Stack<String> copy =
                (Stack<String>)
                        recentActions.clone();

        while (!copy.isEmpty()) {

            System.out.println(
                    "- " + copy.pop()
            );
        }
    }


    // ==============================
    // VECTOR
    // ==============================

    public void addCategory(
            String category) {

        if (category != null &&
                !category.trim().isEmpty()) {

            productCategories.add(
                    category
            );
        }
    }


    public Vector<String> getCategories() {

        return productCategories;
    }


    // ==============================
    // DISPLAY
    // ==============================

    public void displayCollections() {

        System.out.println(
                "\nARRAYLIST - PRODUCTS"
        );

        for (Product product :
                productList) {

            System.out.println(
                    product.getId()
                            + " - "
                            + product.getName()
            );
        }


        System.out.println(
                "\nHASHMAP - PRODUCT LOOKUP"
        );

        for (String id :
                productMap.keySet()) {

            Product product =
                    productMap.get(id);

            System.out.println(
                    id + " -> "
                            + product.getName()
            );
        }


        System.out.println(
                "\nVECTOR - CATEGORIES"
        );

        for (String category :
                productCategories) {

            System.out.println(
                    "- " + category
            );
        }
    }
}