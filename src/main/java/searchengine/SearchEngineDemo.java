package searchengine;

import java.util.List;
import java.util.Set;

public class SearchEngineDemo {
    private static void printResults(List<Document> docs) {
        if (docs.isEmpty()) {
            System.out.println("No results found.");
            return;
        }

        for (Document doc : docs) {
            System.out.println(
                    "DocID: " + doc.getId() +
                            " | Content: \"" + doc.getContent() + "\"" +
                            " | Tags: " + doc.getTags()
            );
        }
    }

    public static void main(String[] args) {

        InMemorySearchEngine engine = new InMemorySearchEngine();

        // =========================
        // 1. Add Documents
        // =========================
        engine.addDoc(
                1,
                "Java concurrency design patterns",
                Set.of("backend", "java")
        );

        engine.addDoc(
                2,
                "Java hashmap implementation details",
                Set.of("java", "ds")
        );

        engine.addDoc(
                3,
                "Distributed search engine design",
                Set.of("backend", "system-design")
        );

        engine.addDoc(
                4,
                "Python machine learning basics",
                Set.of("ml", "python")
        );

        System.out.println("==== Documents Added ====\n");


        // =========================
        // 2. Search: Single Word
        // =========================
        System.out.println("Search: [java]");
        printResults(engine.searchDocuments(
                Set.of("java"),
                Set.of()
        ));

        // =========================
        // 3. Search: Multiple Words (AND)
        // =========================
        System.out.println("\nSearch: [java, design]");
        printResults(engine.searchDocuments(
                Set.of("java", "design"),
                Set.of()
        ));

        // =========================
        // 4. Search: With Tag Filter
        // =========================
        System.out.println("\nSearch: [design] + tag [backend]");
        printResults(engine.searchDocuments(
                Set.of("design"),
                Set.of("backend")
        ));

        // =========================
        // 5. Search: Only Tags
        // =========================
        System.out.println("\nSearch: [] + tag [java]");
        printResults(engine.searchDocuments(
                Set.of(),
                Set.of("java")
        ));

        // =========================
        // 6. Remove Document
        // =========================
        System.out.println("\nRemoving document with ID = 1...\n");
        engine.removeDoc(1);

        // =========================
        // 7. Search After Deletion
        // =========================
        System.out.println("Search after deletion: [java]");
        printResults(engine.searchDocuments(
                Set.of("java"),
                Set.of()
        ));
    }


}
