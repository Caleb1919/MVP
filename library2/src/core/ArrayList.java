package core;

/**
 * A custom implementation of a resizable array list.
 * Implements the CustomList interface with generic type support.
 * 
 * @param <T> the type of elements in this list
 */
public class ArrayList<T> implements CustomList<T> {
    // Constants
    private static final int DEFAULT_CAPACITY = 10;  // Initial capacity when created
    
    // Fields
    private T[] elements;  // The array buffer where elements are stored
    private int size;      // The number of elements currently stored

    /**
     * Constructs an empty list with the default initial capacity.
     * Uses an unchecked cast to create a generic array (safe in this context).
     */
    @SuppressWarnings("unchecked")
    public ArrayList() {
        this.elements = (T[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Appends the specified element to the end of the list.
     * 
     * @param item element to be appended
     */
    @Override
    public void add(T item) {
        ensureCapacity();          // Ensure there's room for new element
        elements[size++] = item;   // Add at end and increment size
    }

    /**
     * Inserts the specified element at the specified position.
     * Shifts subsequent elements to the right.
     * 
     * @param index index at which to insert
     * @param item element to be inserted
     * @throws IndexOutOfBoundsException if index is out of range
     */
    @Override
    public void add(int index, T item) {
        // Check for valid index
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        ensureCapacity();  // Ensure capacity before adding
        
        // Shift elements to make room
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        
        elements[index] = item;  // Insert new element
        size++;                  // Increment size
    }

    /**
     * Returns the element at the specified position.
     * 
     * @param index index of the element to return
     * @return the element at the specified position
     * @throws IndexOutOfBoundsException if index is out of range
     */
    @Override
    public T get(int index) {
        // Check for valid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return elements[index];  // Return element
    }

    /**
     * Removes and returns the element at the specified position.
     * Shifts subsequent elements to the left.
     * 
     * @param index index of the element to remove
     * @return the element that was removed
     * @throws IndexOutOfBoundsException if index is out of range
     */
    @Override
    public T remove(int index) {
        // Check for valid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        T removed = elements[index];  // Element to return
        
        // Shift elements to fill gap
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        
        elements[--size] = null;  // Clear last reference and decrement size
        return removed;
    }

    /**
     * Removes the first occurrence of the specified element.
     * 
     * @param item element to be removed
     * @return true if element was found and removed, false otherwise
     */
    @Override
    public boolean remove(T item) {
        // Linear search for the element
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(item)) {
                remove(i);  // Use index-based remove
                return true;
            }
        }
        return false;  // Not found
    }

    /**
     * Returns the number of elements in the list.
     * 
     * @return the number of elements
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns true if the list contains no elements.
     * 
     * @return true if empty
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Replaces the element at the specified position.
     * 
     * @param index index of element to replace
     * @param item new element to be stored
     * @throws IndexOutOfBoundsException if index is out of range
     */
    @Override
    public void set(int index, T item) {
        // Check for valid index
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        elements[index] = item;  // Replace element
    }

    /**
     * Removes all elements from the list.
     */
    @Override
    public void clear() {
        // Clear references to help garbage collection
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;  // Reset size
    }

    /**
     * Ensures the underlying array has sufficient capacity.
     * If full, creates a new array double the current size
     * and copies all elements to it.
     */
    private void ensureCapacity() {
        if (size == elements.length) {
            @SuppressWarnings("unchecked")
            T[] newElements = (T[]) new Object[elements.length * 2];  // Double capacity
            // Copy elements to new array
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;  // Replace old array
        }
    }
}