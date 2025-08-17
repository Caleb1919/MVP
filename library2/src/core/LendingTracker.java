package core;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LendingTracker {
    private Inventory inventory;
    private BorrowerRegistry borrowerRegistry;
    private CustomQueue<Transaction> transactions;        // All transactions (FIFO order)
    private CustomQueue<Transaction> activeTransactions;  // Active (not yet returned)
    private CustomStack<Transaction> recentlyReturned;    // Last 10 returned books (LIFO)
    
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private SimpleDateFormat dateFormatter;
    private static final int RECENT_RETURN_HISTORY_SIZE = 10;
    
    

    public LendingTracker(Inventory inventory, BorrowerRegistry borrowerRegistry) {
        this.inventory = inventory;
        this.borrowerRegistry = borrowerRegistry;
        this.transactions = new CustomQueue<>();
        this.activeTransactions = new CustomQueue<>();
        this.recentlyReturned = new CustomStack<>();
        this.dateFormatter = new SimpleDateFormat(DATE_FORMAT);
    }

    public boolean lendBook(String isbn, String borrowerId) {
        Book book = inventory.getBook(isbn);
        Borrower borrower = borrowerRegistry.getBorrower(borrowerId);
        
        if (book == null || borrower == null) {
            return false;
        }
        
        String borrowDate = getCurrentDate();
        String returnDate = addDays(borrowDate, 14); // 2 weeks to return
        
        Transaction transaction = new Transaction(isbn, borrowerId, borrowDate, returnDate);
        transactions.enqueue(transaction);       // enqueue into transaction history
        activeTransactions.enqueue(transaction); // enqueue into active list
        borrower.borrowBook(isbn);
        
        return true;
    }

    public boolean returnBook(String isbn, String borrowerId) {
        int size = activeTransactions.size();
        boolean found = false;
        CustomQueue<Transaction> tempQueue = new CustomQueue<>();

        for (int i = 0; i < size; i++) {
            Transaction t = activeTransactions.dequeue();
            if (!found && t.getBookIsbn().equals(isbn) && t.getBorrowerId().equals(borrowerId)) {
                t.setStatus("Returned");
                Borrower borrower = borrowerRegistry.getBorrower(borrowerId);
                if (borrower != null) {
                    borrower.returnBook(isbn);

                    if (t.isOverdue(getCurrentDate())) {
                        long daysOverdue = daysBetween(t.getReturnDate(), getCurrentDate());
                        double fine = daysOverdue * 0.50; // $0.50 per day
                        borrower.addFine(fine);
                    }
                }
                found = true;
                // Add to recently returned stack (LIFO)
                if (recentlyReturned.size() >= RECENT_RETURN_HISTORY_SIZE) {
                    recentlyReturned.pop(); // Remove oldest if stack is full
                }
                recentlyReturned.push(t);
            } else {
                tempQueue.enqueue(t);
            }
        }
        activeTransactions = tempQueue;
        return found;
    }

    public void listTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
            return;
        }
        
        System.out.println("\n📝 Transaction History:");
        int size = transactions.size();
        CustomQueue<Transaction> tempQueue = new CustomQueue<>();
        
        for (int i = 0; i < size; i++) {
            Transaction t = transactions.dequeue();
            System.out.println((i + 1) + ". " + t);
            tempQueue.enqueue(t);
        }
        transactions = tempQueue;
    }

    public void listRecentlyReturned() {
        if (recentlyReturned.isEmpty()) {
            System.out.println("No recently returned books.");
            return;
        }
        
        System.out.println("\n🔄 Last " + recentlyReturned.size() + " Returned Books:");
        CustomStack<Transaction> tempStack = new CustomStack<>();
        int count = 1;
        
        // Pop all elements to print in chronological order
        while (!recentlyReturned.isEmpty()) {
            Transaction t = recentlyReturned.pop();
            System.out.println((count++) + ". " + t);
            tempStack.push(t);
        }
        
        // Restore the stack
        while (!tempStack.isEmpty()) {
            recentlyReturned.push(tempStack.pop());
        }
    }

    public CustomList<Transaction> getActiveTransactionsAsList() {
        CustomList<Transaction> listCopy = new CustomArrayList<>();
        int size = activeTransactions.size();
        CustomQueue<Transaction> tempQueue = new CustomQueue<>();

        for (int i = 0; i < size; i++) {
            Transaction t = activeTransactions.dequeue();
            listCopy.add(t);
            tempQueue.enqueue(t);
        }

        activeTransactions = tempQueue;
        return listCopy;
    }

    public void loadTransactions() {
        try (BufferedReader reader = new BufferedReader(new FileReader("transactions.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    Transaction t = new Transaction(parts[0], parts[1], parts[2], parts[3]);
                    t.setStatus(parts[4]);
                    transactions.enqueue(t);
                    if (t.getStatus().equals("Borrowed")) {
                        activeTransactions.enqueue(t);
                    } else if (t.getStatus().equals("Returned")) {
                        if (recentlyReturned.size() >= RECENT_RETURN_HISTORY_SIZE) {
                            recentlyReturned.pop();
                        }
                        recentlyReturned.push(t);
                    }
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, that's fine
        }
    }

    public void saveTransactions() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.txt"))) {
            int size = transactions.size();
            CustomQueue<Transaction> tempQueue = new CustomQueue<>();

            for (int i = 0; i < size; i++) {
                Transaction t = transactions.dequeue();
                writer.write(String.format("%s,%s,%s,%s,%s\n",
                    t.getBookIsbn(), t.getBorrowerId(),
                    t.getBorrowDate(), t.getReturnDate(),
                    t.getStatus()));
                tempQueue.enqueue(t);
            }
            transactions = tempQueue;
        } catch (IOException e) {
            System.err.println("Error saving transactions: " + e.getMessage());
        }
    }

    // Date handling methods remain unchanged
    public String getCurrentDate() {
        return dateFormatter.format(new Date());
    }

    public String addDays(String dateStr, int days) {
        try {
            Date date = dateFormatter.parse(dateStr);
            long millisecondsPerDay = 24 * 60 * 60 * 1000;
            long newTime = date.getTime() + (days * millisecondsPerDay);
            return dateFormatter.format(new Date(newTime));
        } catch (Exception e) {
            System.err.println("Error adding days to date: " + e.getMessage());
            return dateStr;
        }
    }

    public long daysBetween(String dateStr1, String dateStr2) {
        try {
            Date date1 = dateFormatter.parse(dateStr1);
            Date date2 = dateFormatter.parse(dateStr2);
            long diff = date2.getTime() - date1.getTime();
            return diff / (24 * 60 * 60 * 1000);
        } catch (Exception e) {
            System.err.println("Error calculating days between dates: " + e.getMessage());
            return 0;
        }
    }
}