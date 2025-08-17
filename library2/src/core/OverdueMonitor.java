package core;

public class OverdueMonitor {
    private LendingTracker lendingTracker;
    private BorrowerRegistry borrowerRegistry;

    public OverdueMonitor(LendingTracker lendingTracker, BorrowerRegistry borrowerRegistry) {
        this.lendingTracker = lendingTracker;
        this.borrowerRegistry = borrowerRegistry;
    }

    public void loadBorrowedTransactions() {
        // Already loaded in LendingTracker
    }

    public void checkOverdues() {
        String currentDate = lendingTracker.getCurrentDate();
        CustomList<Transaction> activeTransactions = lendingTracker.getActiveTransactionsAsList(); // ✅ FIX
        boolean foundOverdue = false;
        
        for (int i = 0; i < activeTransactions.size(); i++) {
            Transaction t = activeTransactions.get(i);
            if (t.isOverdue(currentDate)) {
                t.setStatus("Overdue");
                Borrower borrower = borrowerRegistry.getBorrower(t.getBorrowerId());
                if (borrower != null) {
                    long daysOverdue = lendingTracker.daysBetween(t.getReturnDate(), currentDate);
                    if (daysOverdue > 14) {
                        double fine = (daysOverdue - 14) * 1.00; // $1.00 per day after 14 days
                        borrower.addFine(fine);
                    }
                }
                foundOverdue = true;
                System.out.println("Overdue: " + t);
            }
        }
        
        if (!foundOverdue) {
            System.out.println("No overdue books found.");
        }
    }
}
