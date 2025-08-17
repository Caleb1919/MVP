package core;

/**
 * Represents a book in the library system with all relevant metadata.
 * This class serves as the fundamental data unit for the library catalog.
 */
public class Book {
    // Instance fields storing book metadata
    private String title;          // The title of the book
    private String author;         // The author(s) of the book
    private String isbn;           // International Standard Book Number (unique identifier)
    private String category;       // Genre or classification category
    private int year;              // Publication year
    private String publisher;      // Publishing company
    private String shelfLocation;  // Physical location in library

    /**
     * Constructs a new Book with all required metadata.
     *
     * @param title         The title of the book
     * @param author        The author(s) of the book
     * @param isbn          The unique ISBN identifier
     * @param category      The genre or classification
     * @param year          The publication year
     * @param publisher     The publishing company
     * @param shelfLocation The physical location in library
     */
    public Book(String title, String author, String isbn, String category, 
               int year, String publisher, String shelfLocation) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.year = year;
        this.publisher = publisher;
        this.shelfLocation = shelfLocation;
    }

    // ==================== GETTER METHODS ==================== //

    /**
     * @return The title of the book
     */
    public String getTitle() { return title; }

    /**
     * @return The author(s) of the book
     */
    public String getAuthor() { return author; }

    /**
     * @return The unique ISBN identifier
     */
    public String getIsbn() { return isbn; }

    /**
     * @return The genre or classification category
     */
    public String getCategory() { return category; }

    /**
     * @return The publication year
     */
    public int getYear() { return year; }

    /**
     * @return The publishing company
     */
    public String getPublisher() { return publisher; }

    /**
     * @return The physical location in library
     */
    public String getShelfLocation() { return shelfLocation; }

    // ==================== OBJECT METHODS ==================== //

    /**
     * Returns a string representation of the book in format:
     * "Title by Author (ISBN)"
     *
     * @return Formatted string with basic book info
     */
    @Override
    public String toString() {
        return title + " by " + author + " (" + isbn + ")";
    }

    /**
     * Compares this book to another object for equality.
     * Books are considered equal if they have the same ISBN.
     *
     * @param obj The object to compare with
     * @return true if ISBNs match, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;                   // Same instance
        if (obj == null || getClass() != obj.getClass()) return false;  // Null or different class
        Book book = (Book) obj;                         // Cast to Book
        return isbn.equals(book.isbn);                  // Compare by ISBN
    }

    /**
     * Generates a hash code based on the ISBN.
     * Consistent with equals() implementation.
     *
     * @return Hash code value for this book
     */
    @Override
    public int hashCode() {
        return isbn.hashCode();  // ISBN serves as unique identifier
    }

    /**
     * Compares this book to another by title (case-insensitive).
     * Used for sorting books alphabetically by title.
     *
     * @param other The book to compare with
     * @return Negative, zero, or positive integer if this book's title
     *         is less than, equal to, or greater than the other book's title
     */
    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }
}