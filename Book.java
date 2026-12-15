import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a single book in the Michigan Tech library system.
 * Stores metadata including title, author, unique ID, and keywords.
 */

public class Book {

    /** The title of the book. */
    private String title;

    /** The full name of the book's author. */
    private String author;

    /** The unique integer identifier for the book. */
    private int id;

    /** A list of descriptive keywords associated with the book. */
    private List<String> keywords;

    /**
     * Constructs a Book with default empty values.
     */
    public Book() {
        this.title = "";
        this.author = "";
        this.id = 0;
        this.keywords = new ArrayList<>();
    }

    /**
     * Constructs a Book with the specified title, author, ID, and keywords.
     *
     * @param title    The title of the book
     * @param author   The author of the book
     * @param id       The unique integer ID of the book
     * @param keywords A list of keywords associated with the book
     */
    public Book(String title, String author, int id, List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        if (keywords != null) {
            this.keywords = new ArrayList<>(keywords);
        } else {
            this.keywords = new ArrayList<>();
        }
    }

    /**
     * Retrieves the title of the book.
     *
     * @return The book's title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Updates the title of the book.
     *
     * @param title The new title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Retrieves the author of the book.
     *
     * @return The book's author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Updates the author of the book.
     *
     * @param author The new author to set
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Retrieves the unique integer ID of the book.
     *
     * @return The book's ID
     */
    public int getId() {
        return id;
    }

    /**
     * Updates the unique integer ID of the book.
     *
     * @param id The new integer ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retrieves a copy of the list of keywords associated with this book.
     *
     * @return A list of keyword strings
     */
    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    /**
     * Updates the list of keywords associated with this book.
     *
     * @param keywords The new list of keywords to set
     */
    public void setKeywords(List<String> keywords) {
        if (keywords != null) {
            this.keywords = new ArrayList<>(keywords);
        } else {
            this.keywords = new ArrayList<>();
        }
    }

    /**
     * Checks whether this Book is equal to another object based on ID,
     * title, author, and keywords.
     *
     * @param obj The object to compare against
     * @return true if the objects represent the same book, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Book other = (Book) obj;
        return id == other.id
                && Objects.equals(title, other.title)
                && Objects.equals(author, other.author)
                && Objects.equals(keywords, other.keywords);
    }

    /**
     * Generates a hash code for this Book.
     *
     * @return The integer hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, id, keywords);
    }

    /**
     * Returns a human-readable string representation of the book.
     *
     * @return Formatted string containing book details
     */
    @Override
    public String toString() {
        return String.format("[%d] \"%s\" by %s | Keywords: %s",
                id, title, author, keywords);
    }
}