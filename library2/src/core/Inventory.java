// core/Inventory.java
package core;

import java.io.*;

public class Inventory {
    private CustomMap<String, Book> booksByIsbn; // ISBN -> Book
    private CustomMap<String, CustomList<Book>> booksByCategory; // Category -> List of Books

    public Inventory() {
        this.booksByIsbn = new HashMap<>();
        this.booksByCategory = new HashMap<>();
    }

    public void addBook(Book book) {
        booksByIsbn.put(book.getIsbn(), book);
        
        if (!booksByCategory.containsKey(book.getCategory())) {
            booksByCategory.put(book.getCategory(), new ArrayList<>());
        }
        booksByCategory.get(book.getCategory()).add(book);
    }

    public boolean removeBook(String isbn) {
        Book book = booksByIsbn.get(isbn);
        if (book != null) {
            booksByIsbn.remove(isbn);
            CustomList<Book> categoryBooks = booksByCategory.get(book.getCategory());
            if (categoryBooks != null) {
                categoryBooks.remove(book);
                if (categoryBooks.isEmpty()) {
                    booksByCategory.remove(book.getCategory());
                }
            }
            return true;
        }
        return false;
    }

    public Book getBook(String isbn) {
        return booksByIsbn.get(isbn);
    }

    public CustomList<Book> getAllBooks() {
        ArrayList<Book> allBooks = new ArrayList<>();
        CustomList<String> categories = booksByCategory.keySet();
        for (int i = 0; i < categories.size(); i++) {
            String category = categories.get(i);
            CustomList<Book> books = booksByCategory.get(category);
            for (int j = 0; j < books.size(); j++) {
                allBooks.add(books.get(j));
            }
        }
        return allBooks;
    }

    public CustomList<Book> getBooksByCategory(String category) {
        return booksByCategory.containsKey(category) ? 
               booksByCategory.get(category) : new ArrayList<>();
    }

    public void listBooks() {
        CustomList<Book> allBooks = getAllBooks();
        if (allBooks.isEmpty()) {
            System.out.println("No books in inventory.");
            return;
        }
        
        System.out.println("\n📚 Book Inventory:");
        for (int i = 0; i < allBooks.size(); i++) {
            System.out.println((i + 1) + ". " + allBooks.get(i));
        }
    }

    public void loadBooks() {
        try (BufferedReader reader = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    Book book = new Book(
                        parts[0], parts[1], parts[2], parts[3],
                        Integer.parseInt(parts[4]), parts[5], parts[6]
                    );
                    addBook(book);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, that's fine
        }
    }
    
    public CustomList<String> getAllCategories() {
        return booksByCategory.keySet();
    }
    
    public void saveBooks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("books.txt"))) {
            CustomList<Book> allBooks = getAllBooks();
            for (int i = 0; i < allBooks.size(); i++) {
                Book book = allBooks.get(i);
                writer.write(String.format("%s,%s,%s,%s,%d,%s,%s\n",
                    book.getTitle(), book.getAuthor(), book.getIsbn(),
                    book.getCategory(), book.getYear(), book.getPublisher(),
                    book.getShelfLocation()));
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }
}