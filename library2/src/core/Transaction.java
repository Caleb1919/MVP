// core/Transaction.java
package core;

public class Transaction {
    private String bookIsbn;
    private String borrowerId;
    private String borrowDate;
    private String returnDate;
    private String status; // "Borrowed", "Returned", "Overdue"

    public Transaction(String bookIsbn, String borrowerId, String borrowDate, String returnDate) {
        this.bookIsbn = bookIsbn;
        this.borrowerId = borrowerId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = "Borrowed";
    }

    // Getters and setters
    public String getBookIsbn() { return bookIsbn; }
    public String getBorrowerId() { return borrowerId; }
    public String getBorrowDate() { return borrowDate; }
    public String getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public boolean isOverdue(String currentDate) {
        return status.equals("Borrowed") && currentDate.compareTo(returnDate) > 0;
    }

    @Override
    public String toString() {
        return "Book: " + bookIsbn + ", Borrower: " + borrowerId + 
               ", Status: " + status + ", Due: " + returnDate;
    }
}