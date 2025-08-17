package core;

/**
 * A custom Stack implementation (Last-In-First-Out) using generics
 */
public class CustomStack<T> {
    private CustomList<T> storage; // Using our existing CustomList interface
    
    public CustomStack() {
        this.storage = new ArrayList<>(); // Default to ArrayList implementation
    }

    /**
     * Pushes an item onto the stack
     * @param item The element to push
     */
    public void push(T item) {
        storage.add(item);
    }

    /**
     * Removes and returns the top item
     * @return The top element
     * @throws IllegalStateException if stack is empty
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return storage.remove(storage.size() - 1);
    }

    /**
     * Returns the top item without removing it
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return storage.get(storage.size() - 1);
    }

    /**
     * Checks if stack is empty
     */
    public boolean isEmpty() {
        return storage.isEmpty();
    }

    /**
     * Returns number of elements
     */
    public int size() {
        return storage.size();
    }
}