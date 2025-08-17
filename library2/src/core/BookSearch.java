package core;

/**
 * Provides book search functionality for the library system.
 * Supports searching books by title using case-insensitive partial matching.
 */
public class BookSearch {
    
    // Reference to the inventory containing all books
    private Inventory inventory;

    /**
     * Constructs a BookSearch instance with access to the library inventory.
     * 
     * @param inventory The inventory containing all books to search through
     */
    public BookSearch(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Searches for books whose titles contain the specified search term.
     * The search is case-insensitive and matches partial titles.
     * 
     * @param title The search term to look for in book titles
     * @return A list of books matching the search criteria
     * 
     * Algorithm Details:
     * 1. Gets all books from inventory
     * 2. Converts search term to lowercase for case-insensitive comparison
     * 3. Checks each book's title (converted to lowercase) for containing the search term
     * 4. Returns all matching books in the order they appear in inventory
     * 
     * Performance Characteristics:
     * - Time Complexity: O(n) where n is number of books in inventory
     * - Space Complexity: O(m) where m is number of matching books
     */
    public CustomList<Book> searchByTitle(String title) {
        // Get all books from the inventory
        CustomList<Book> allBooks = inventory.getAllBooks();
        
        // Initialize results list
        CustomList<Book> results = new ArrayList<>();
        
        // Normalize search term to lower case for case-insensitive comparison
        String searchTerm = title.toLowerCase();
        
        // Iterate through all books
        for (int i = 0; i < allBooks.size(); i++) {
            Book book = allBooks.get(i);
            
            // Check if title contains search term (case-insensitive)
            if (book.getTitle().toLowerCase().contains(searchTerm)) {
                results.add(book);  // Add matching book to results
            }
        }
        
        return results;
    }
}