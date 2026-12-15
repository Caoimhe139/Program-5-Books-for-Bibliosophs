import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Test driver to verify Book and Library functionality using sample data.
 */

public class Test {

    /**
     * Entry point for running tests on Library and Book.
     *
     * @param args Command-line arguments (unused)
     */
    public static void main(String[] args) {
        String sampleFile = "sample_books.txt";
        createSampleFile(sampleFile);

        Library mtuLibrary = new Library();
        mtuLibrary.loadBooks(sampleFile);

        System.out.println("=== All Books ===");
        for (Book b : mtuLibrary.getAllBooks()) {
            System.out.println(b);
        }

        System.out.println("\n=== Unique Keywords ===");
        System.out.println(mtuLibrary.getAllKeywords());

        System.out.println("\n=== Search by ID (2) ===");
        System.out.println(mtuLibrary.getBookById(2));

        System.out.println("\n=== Search by Author ('douglas adams') ===");
        System.out.println(mtuLibrary.getAllBooksByAuthor("douglas adams"));

        System.out.println("\n=== Search by Keyword ('science fiction') ===");
        System.out.println(mtuLibrary.getAllBooksWithKeyword("science fiction"));

        System.out.println("\n=== Search by Title Like ('galaxy') ===");
        System.out.println(mtuLibrary.getAllBooksWithTitleLike("galaxy"));

        System.out.println("\n=== Remove Book ID 1 ===");
        Book toRemove = mtuLibrary.getBookById(1);
        mtuLibrary.removeBook(toRemove);
        System.out.println("Remaining count: " + mtuLibrary.getAllBooks().size());
    }

    /**
     * Helper method to generate the sample data file for testing.
     *
     * @param filename Name of the file to write
     */
    private static void createSampleFile(String filename) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            out.println("2");
            out.println("1");
            out.println("The Hitchhiker's Guide to the Galaxy");
            out.println("Douglas Adams");
            out.println("Science Fiction,Comedy,Novel,Time Travel,British");
            out.println("2");
            out.println("Dune");
            out.println("Frank Herbert");
            out.println("Science Fiction,Philosophical Fiction");
        } catch (IOException e) {
            System.err.println("Failed to create sample file: " + e.getMessage());
        }
    }
}