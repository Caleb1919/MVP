package core;

/**
 * Represents a library borrower with personal information, borrowed books, and fines.
 * Each borrower is uniquely identified by their ID.
 */
public class Borrower {
    // Borrower's personal information
    private String name;          // Full name of the borrower
    private String id;            // Unique identifier for the borrower
    private String contactInfo;   // Contact information (email/phone)
    
    // Library-specific data
    private CustomList<String> borrowedBooks;  // List of ISBNs of currently borrowed books
    private double finesOwed;                  // Outstanding fines in dollars

    /**
     * Constructs a new Borrower with all necessary information.
     * 
     * @param name           Full name of the borrower
     * @param id             Unique identifier
     * @param borrowedBooks  Initial list of borrowed book ISBNs
     * @param finesOwed      Initial fines owed
     * @param contactInfo    Contact information
     */
    public Borrower(String name, String id, CustomList<String> borrowedBooks, 
                   double finesOwed, String contactInfo) {
        this.name = name;
        this.id = id;
        this.borrowedBooks = borrowedBooks;
        this.finesOwed = finesOwed;
        this.contactInfo = contactInfo;
    }

    // ==================== ACCESSOR METHODS ==================== //

    /**
     * @return The borrower's full name
     */
    public String getName() { return name; }

    /**
     * @return The borrower's unique ID
     */
    public String getId() { return id; }

    /**
     * @return List of ISBNs of currently borrowed books
     */
    public CustomList<String> getBorrowedBooks() { return borrowedBooks; }

    /**
     * @return Total fines owed by the borrower
     */
    public double getFinesOwed() { return finesOwed; }

    /**
     * @return The borrower's contact information
     */
    public String getContactInfo() { return contactInfo; }

    // ==================== MUTATOR METHODS ==================== //

    /**
     * Sets the borrower's outstanding fines.
     * 
     * @param finesOwed New fines amount (must be >= 0)
     */
    public void setFinesOwed(double finesOwed) { 
        this.finesOwed = finesOwed; 
    }

    // ==================== LIBRARY OPERATIONS ==================== //

    /**
     * Records a book being borrowed by adding its ISBN to the borrower's list.
     * 
     * @param isbn The ISBN of the borrowed book
     */
    public void borrowBook(String isbn) {
        borrowedBooks.add(isbn);
    }

    /**
     * Records a book being returned by removing its ISBN from the borrower's list.
     * 
     * @param isbn The ISBN of the returned book
     * @return true if the book was successfully removed, false if not found
     */
    public boolean returnBook(String isbn) {
        return borrowedBooks.remove(isbn);
    }

    /**
     * Adds to the borrower's outstanding fines.
     * 
     * @param amount The amount to add (must be positive)
     */
    public void addFine(double amount) {
        finesOwed += amount;
    }

    /**
     * Reduces the borrower's fines by the specified payment amount.
     * Fines will never go below zero.
     * 
     * @param amount The payment amount to apply
     */
    public void payFine(double amount) {
        finesOwed = Math.max(0, finesOwed - amount);
    }

    // ==================== OBJECT METHODS ==================== //

    /**
     * Returns a string representation of the borrower.
     * Format: "Name (ID) - Fines: $X.XX"
     * 
     * @return Formatted string with borrower details
     */
    @Override
    public String toString() {
        return name + " (" + id + ") - Fines: $" + String.format("%.2f", finesOwed);
    }

    /**
     * Compares borrowers for equality based on their unique ID.
     * 
     * @param obj The object to compare with
     * @return true if IDs match, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;                   // Same instance
        if (obj == null || getClass() != obj.getClass()) return false;  // Null or different class
        Borrower borrower = (Borrower) obj;             // Cast to Borrower
        return id.equals(borrower.id);                  // Compare by ID
    }

    /**
     * Generates a hash code based on the borrower's ID.
     * Consistent with equals() implementation.
     * 
     * @return Hash code value
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}