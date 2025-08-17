package core;

import java.io.*;

/**
 * Manages the collection of all library borrowers.
 * Provides CRUD operations and persistence functionality.
 */
public class BorrowerRegistry {
    // Uses a HashMap to store borrowers by their ID for O(1) access
    private CustomMap<String, Borrower> borrowers; // ID -> Borrower mapping

    /**
     * Constructs an empty BorrowerRegistry.
     * Initializes the underlying HashMap.
     */
    public BorrowerRegistry() {
        this.borrowers = new HashMap<>();
    }

    /**
     * Adds a new borrower to the registry.
     * @param borrower The borrower to add
     */
    public void addBorrower(Borrower borrower) {
        borrowers.put(borrower.getId(), borrower);
    }

    /**
     * Retrieves a borrower by their ID.
     * @param id The borrower's unique ID
     * @return The Borrower object, or null if not found
     */
    public Borrower getBorrower(String id) {
        return borrowers.get(id);
    }

    /**
     * Returns all borrowers in the registry.
     * @return CustomList containing all borrowers
     */
    public CustomList<Borrower> getAllBorrowers() {
        ArrayList<Borrower> allBorrowers = new ArrayList<>();
        CustomList<String> ids = borrowers.keySet();
        for (int i = 0; i < ids.size(); i++) {
            allBorrowers.add(borrowers.get(ids.get(i)));
        }
        return allBorrowers;
    }

    /**
     * Prints all registered borrowers to the console.
     * Formats output with numbering and borrower details.
     */
    public void listBorrowers() {
        CustomList<Borrower> allBorrowers = getAllBorrowers();
        if (allBorrowers.isEmpty()) {
            System.out.println("No registered borrowers.");
            return;
        }
        
        System.out.println("\n👥 Registered Borrowers:");
        for (int i = 0; i < allBorrowers.size(); i++) {
            System.out.println((i + 1) + ". " + allBorrowers.get(i));
        }
    }

    /**
     * Loads borrower data from "borrowers.txt" file.
     * File format: name,id,contact,fines,book1;book2;book3
     * Silently handles missing file (first run scenario).
     */
    public void loadBorrowers() {
        try (BufferedReader reader = new BufferedReader(new FileReader("borrowers.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    ArrayList<String> borrowedBooks = new ArrayList<>();
                    double fines = 0.0;
                    
                    // Parse fines if present
                    if (parts.length > 3) {
                        fines = Double.parseDouble(parts[3]);
                    }
                    // Parse borrowed books if present
                    if (parts.length > 4) {
                        String[] books = parts[4].split(";");
                        for (String isbn : books) {
                            if (!isbn.isEmpty()) {
                                borrowedBooks.add(isbn);
                            }
                        }
                    }
                    
                    // Create and add borrower
                    Borrower borrower = new Borrower(
                        parts[0], parts[1], borrowedBooks, fines, parts[2]
                    );
                    addBorrower(borrower);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet (normal for first run)
        }
    }

    /**
     * Saves all borrower data to "borrowers.txt" file.
     * Maintains same format as loadBorrowers().
     * Prints error message if saving fails.
     */
    public void saveBorrowers() {
        // 1. Create data directory if it doesn't exist
        new File("data").mkdirs();
        
        // 2. Use try-with-resources for auto-closing
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/borrowers.txt"))) {
            // 3. Write CSV header
            writer.write("Name,ID,Contact,Fines,BorrowedBooks\n");
            
            // 4. Process each borrower
            CustomList<Borrower> allBorrowers = getAllBorrowers();
            for (int i = 0; i < allBorrowers.size(); i++) {
                Borrower borrower = allBorrowers.get(i);
                
                // 5. Build the line safely
                StringBuilder sb = new StringBuilder();
                sb.append(escapeCsv(borrower.getName())).append(",")
                  .append(escapeCsv(borrower.getId())).append(",")
                  .append(escapeCsv(borrower.getContactInfo())).append(",")
                  .append(String.format("%.2f", borrower.getFinesOwed())).append(",");
                
                // 6. Handle borrowed books
                CustomList<String> borrowedBooks = borrower.getBorrowedBooks();
                for (int j = 0; j < borrowedBooks.size(); j++) {
                    if (j > 0) sb.append(";");
                    sb.append(escapeCsv(borrowedBooks.get(j)));
                }
                
                // 7. Write the line
                writer.write(sb.toString() + "\n");
            }
            
            System.out.println("Successfully saved " + allBorrowers.size() + " borrowers");
            
        } catch (IOException e) {
            System.err.println("Error saving borrowers:");
            e.printStackTrace(); // More detailed error info
        }
    }

    // Helper method to handle CSV special characters
    private String escapeCsv(String input) {
        if (input == null) return "";
        return input.contains(",") ? "\"" + input + "\"" : input;
    }
}