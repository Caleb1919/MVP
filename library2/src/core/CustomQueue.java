package core;

/**
 * A custom Queue implementation (First-In-First-Out) using generics
 */
public class CustomQueue<T> {
    private CustomList<T> storage;
    
    public CustomQueue() {
        this.storage = new ArrayList<>();
    }

    /**
     * Adds an item to the end of the queue
     * @param item The element to enqueue
     */
    public void enqueue(T item) {
        storage.add(item);
    }

    /**
     * Removes and returns the front item
     * @return The front element
     * @throws IllegalStateException if queue is empty
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return storage.remove(0);
    }

    /**
     * Returns the front item without removing it
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return storage.get(0);
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }

    public int size() {
        return storage.size();
    }
}