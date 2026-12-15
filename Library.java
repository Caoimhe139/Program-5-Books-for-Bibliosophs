import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * Manages a collection of Book objects for the Michigan Tech library.
 * Provides functionality to load books from a file, modify the collection,
 * and perform case-insensitive searches by author, keyword, title, or ID.
 *
 * @author Caoimhe McDonnell
 * @email cmcdon2@mtu.edu
 * 
 * @date 14/12/2026
 */

public class Library {

    /** Internal list storing all books in the library. */
    private List<Book> books;

    /**
     * Constructs an empty Library with an initialized empty list of books.
     */
    public Library() {
        this.books = new ArrayList<>();
    }

    /**
     * Constructs a Library initialized with a shallow clone of the provided
     * list of books.
     *
     * @param books The initial list of books to populate the library
     */
    public Library(List<Book> books) {
        if (books != null) {
            this.books = new ArrayList<>(books);
        } else {
            this.books = new ArrayList<>();
        }
    }

    /**
     * Reads book records from a specified file and adds them to the library.
     * Expects the first line to be the integer count of books, followed by
     * 4 lines per book: ID, title, author, and comma-separated keywords.
     *
     * @param filename The path or name of the file to read
     */
    public void loadBooks(String filename) {
        File file = new File(filename);
        try (Scanner scanner = new Scanner(file)) {
            if (!scanner.hasNextLine()) {
                return;
            }

            int quantity = Integer.parseInt(scanner.nextLine().trim());

            for (int i = 0; i < quantity; i++) {
                if (!scanner.hasNextLine()) {
                    break;
                }
                int id = Integer.parseInt(scanner.nextLine().trim());
                String title = scanner.nextLine().trim();
                String author = scanner.nextLine().trim();
                String keywordLine = scanner.nextLine().trim();

                List<String> keywordList = new ArrayList<>();
                if (!keywordLine.isEmpty()) {
                    String[] rawKeywords = keywordLine.split(",");
                    for (String kw : rawKeywords) {
                        keywordList.add(kw.trim());
                    }
                }

                Book book = new Book(title, author, id, keywordList);
                this.books.add(book);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not find file '" + filename + "'.");
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid number format in '" + filename + "'.");
        }
    }

    /**
     * Returns a copy of the list of all books currently in the library.
     *
     * @return A new List containing all Book objects in the library
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(this.books);
    }

    /**
     * Removes the specified Book from the library's collection.
     *
     * @param book The Book object to remove
     */
    public void removeBook(Book book) {
        if (book != null) {
            this.books.remove(book);
        }
    }

    /**
     * Searches for and returns the book matching the given unique ID.
     *
     * @param id The unique integer ID to search for
     * @return The matching Book object, or null if no match is found
     */
    public Book getBookById(int id) {
        for (Book book : this.books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    /**
     * Collects and returns a list of every unique keyword across all books
     * in the library without duplicates.
     *
     * @return A List of unique keyword strings
     */
    public List<String> getAllKeywords() {
        Set<String> uniqueKeywords = new HashSet<>();
        for (Book book : this.books) {
            uniqueKeywords.addAll(book.getKeywords());
        }
        return List.copyOf(uniqueKeywords);
    }

    /**
     * Finds all books written by the specified author (case-insensitive).
     *
     * @param author The full name of the author to search for
     * @return A List of books written by that author
     */
    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        if (author == null) {
            return matches;
        }

        for (Book book : this.books) {
            if (book.getAuthor() != null
                    && book.getAuthor().equalsIgnoreCase(author.trim())) {
                matches.add(book);
            }
        }
        return matches;
    }

    /**
     * Finds all books tagged with the specified keyword (case-insensitive).
     *
     * @param keyword The keyword to search for
     * @return A List of books associated with the given keyword
     */
    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        if (keyword == null) {
            return matches;
        }

        String target = keyword.trim();
        for (Book book : this.books) {
            for (String kw : book.getKeywords()) {
                if (kw.equalsIgnoreCase(target)) {
                    matches.add(book);
                    break;
                }
            }
        }
        return matches;
    }

    /**
     * Finds all books whose title contains the given search string
     * (case-insensitive).
     *
     * @param searchString The substring to look for within book titles
     * @return A List of books with matching titles
     */
    public List<Book> getAllBooksWithTitleLike(String searchString) {
        List<Book> matches = new ArrayList<>();
        if (searchString == null) {
            return matches;
        }

        String lowerSearch = searchString.toLowerCase();
        for (Book book : this.books) {
            if (book.getTitle() != null
                    && book.getTitle().toLowerCase().contains(lowerSearch)) {
                matches.add(book);
            }
        }
        return matches;
    }
}