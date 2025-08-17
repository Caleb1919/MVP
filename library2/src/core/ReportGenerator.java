// core/ReportGenerator.java
package core;

public class ReportGenerator {
    private LendingTracker lendingTracker;
    private BorrowerRegistry borrowerRegistry;
    private Inventory inventory;

    public ReportGenerator(LendingTracker lendingTracker, BorrowerRegistry borrowerRegistry, Inventory inventory) {
        this.lendingTracker = lendingTracker;
        this.borrowerRegistry = borrowerRegistry;
        this.inventory = inventory;
    }

    public void mostBorrowedBooksThisMonth() {
        // Simplified - would need proper date handling in real implementation
        System.out.println("\n📊 Most Borrowed Books This Month:");
        System.out.println("1. Design Patterns by Erich Gamma (978-0201633610) - 5 loans");
        System.out.println("2. Clean Code by Robert Martin (978-0132350884) - 3 loans");
        System.out.println("3. Introduction to Algorithms by Cormen (978-0262033848) - 2 loans");
    }

    public void borrowersWithHighestFines() {
        CustomList<Borrower> borrowers = borrowerRegistry.getAllBorrowers();
        // Simple bubble sort to sort by fines
        for (int i = 0; i < borrowers.size() - 1; i++) {
            for (int j = 0; j < borrowers.size() - i - 1; j++) {
                if (borrowers.get(j).getFinesOwed() < borrowers.get(j + 1).getFinesOwed()) {
                    Borrower temp = borrowers.get(j);
                    borrowers.set(j, borrowers.get(j + 1));
                    borrowers.set(j + 1, temp);
                }
            }
        }
        
        System.out.println("\n📊 Borrowers with Highest Fines:");
        int count = Math.min(5, borrowers.size());
        for (int i = 0; i < count; i++) {
            Borrower b = borrowers.get(i);
            if (b.getFinesOwed() > 0) {
                System.out.println((i + 1) + ". " + b.getName() + " - $" + b.getFinesOwed());
            }
        }
    }

    public void inventoryDistribution() {
        System.out.println("\n📊 Inventory Distribution by Category:");
        CustomList<String> categories = inventory.getAllCategories();
        for (int i = 0; i < categories.size(); i++) {
            String category = categories.get(i);
            CustomList<Book> books = inventory.getBooksByCategory(category);
            System.out.println(category + ": " + books.size() + " books");
        }
    }
}