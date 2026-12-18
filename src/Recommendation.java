import java.util.ArrayList;
import java.util.List;

public class Recommendation {

    private String recommendationType;

    public Recommendation() {
        this.recommendationType = "Category Based";
    }

    public Recommendation(String recommendationType) {
        this.recommendationType = recommendationType;
    }

    public List<Product> recommendProducts(
            Product[] products,
            Category category) {

        List<Product> recommendations =
                new ArrayList<>();

        if (products == null || category == null) {
            return recommendations;
        }

        String categoryName =
                category.getName().toLowerCase();

        for (Product product : products) {

            if (product == null) {
                continue;
            }

            String productName =
                    product.getName().toLowerCase();

            if (productName.contains(categoryName)) {
                recommendations.add(product);
            }
        }

        return recommendations;
    }

    public String getRecommendationType() {
        return recommendationType;
    }

    public void setRecommendationType(
            String recommendationType) {

        this.recommendationType =
                recommendationType;
    }

    @Override
    public String toString() {
        return "Recommendation{" +
                "recommendationType='" +
                recommendationType + '\'' +
                '}';
    }
}