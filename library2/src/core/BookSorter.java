package core;

public class BookSorter {
    private Inventory inventory;

    public BookSorter(Inventory inventory) {
        this.inventory = inventory;
    }

    public CustomList<Book> selectionSortByTitle() {
        CustomList<Book> books = inventory.getAllBooks();
        
        // Create a copy of the list to avoid modifying original inventory
        ArrayList<Book> sortedBooks = new ArrayList<>();
        for (int i = 0; i < books.size(); i++) {
            sortedBooks.add(books.get(i));
        }
        
        for (int i = 0; i < sortedBooks.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < sortedBooks.size(); j++) {
                if (sortedBooks.get(j).getTitle().compareToIgnoreCase(sortedBooks.get(minIndex).getTitle()) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Book temp = sortedBooks.get(i);
                sortedBooks.set(i, sortedBooks.get(minIndex));
                sortedBooks.set(minIndex, temp);
            }
        }
        
        return sortedBooks;
    }

    // Additional sorting methods
    public CustomList<Book> mergeSortByTitle() {
        CustomList<Book> books = inventory.getAllBooks();
        return mergeSort(books);
    }

    private CustomList<Book> mergeSort(CustomList<Book> list) {
        if (list.size() <= 1) {
            return list;
        }
        
        int mid = list.size() / 2;
        CustomList<Book> left = new ArrayList<>();
        CustomList<Book> right = new ArrayList<>();
        
        for (int i = 0; i < mid; i++) {
            left.add(list.get(i));
        }
        for (int i = mid; i < list.size(); i++) {
            right.add(list.get(i));
        }
        
        return merge(mergeSort(left), mergeSort(right));
    }

    private CustomList<Book> merge(CustomList<Book> left, CustomList<Book> right) {
        CustomList<Book> result = new ArrayList<>();
        int leftIndex = 0, rightIndex = 0;
        
        while (leftIndex < left.size() && rightIndex < right.size()) {
            if (left.get(leftIndex).getTitle().compareToIgnoreCase(right.get(rightIndex).getTitle()) < 0) {
                result.add(left.get(leftIndex++));
            } else {
                result.add(right.get(rightIndex++));
            }
        }
        
        while (leftIndex < left.size()) {
            result.add(left.get(leftIndex++));
        }
        
        while (rightIndex < right.size()) {
            result.add(right.get(rightIndex++));
        }
        
        return result;
    }

    public CustomList<Book> sortByYear() {
        CustomList<Book> books = inventory.getAllBooks();
        return insertionSortByYear(books);
    }

    private CustomList<Book> insertionSortByYear(CustomList<Book> list) {
        ArrayList<Book> sorted = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Book current = list.get(i);
            int j = 0;
            while (j < sorted.size() && sorted.get(j).getYear() < current.getYear()) {
                j++;
            }
            sorted.add(j, current);
        }
        return sorted;
    }
}