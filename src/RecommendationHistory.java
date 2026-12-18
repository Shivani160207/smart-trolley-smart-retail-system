import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RecommendationHistory {

    private List<String> history;

    public RecommendationHistory() {
        history = new ArrayList<>();
    }

    public void addRecommendation(String recommendation) {

        if (recommendation == null ||
                recommendation.trim().isEmpty()) {
            return;
        }

        history.add(recommendation);
    }

    public List<String> getHistory() {
        return history;
    }

    public void displayHistory() {

        System.out.println(
                "\nRECOMMENDATION HISTORY"
        );

        if (history.isEmpty()) {

            System.out.println(
                    "No recommendation history."
            );

            return;
        }

        for (String recommendation : history) {

            System.out.println(
                    "- " + recommendation
            );
        }
    }

    public void exportToCSV(
            String fileName) {

        try (FileWriter writer =
                     new FileWriter(fileName)) {

            writer.write(
                    "Recommendation\n"
            );

            for (String recommendation :
                    history) {

                writer.write(
                        "\"" +
                                recommendation.replace(
                                        "\"", "\"\"") +
                                "\"\n"
                );
            }

            System.out.println(
                    "Recommendation history exported successfully."
            );

            System.out.println(
                    "CSV Location: " + fileName
            );

        } catch (IOException e) {

            System.out.println(
                    "CSV export error: "
                            + e.getMessage()
            );
        }
    }
}