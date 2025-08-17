package core;

/**
 * A custom List interface that defines the basic operations for an ordered collection.
 * This provides the contract for list implementations in the library system.
 *
 * @param <T> the type of elements in this list
 */
public interface CustomList<T> {
    
    /**
     * Appends the specified element to the end of the list.
     * 
     * @param item element to be appended to the list
     */
    void add(T item);

    /**
     * Inserts the specified element at the specified position.
     * Shifts subsequent elements to the right (adds one to their indices).
     * 
     * @param index index at which to insert the element
     * @param item element to be inserted
     * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index > size())
     */
    void add(int index, T item);

    /**
     * Returns the element at the specified position.
     * 
     * @param index index of the element to return
     * @return the element at the specified position
     * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index >= size())
     */
    T get(int index);

    /**
     * Removes and returns the element at the specified position.
     * Shifts subsequent elements to the left (subtracts one from their indices).
     * 
     * @param index index of the element to remove
     * @return the element that was removed
     * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index >= size())
     */
    T remove(int index);

    /**
     * Removes the first occurrence of the specified element if it exists.
     * 
     * @param item element to be removed
     * @return true if the element was found and removed, false otherwise
     */
    boolean remove(T item);

    /**
     * Returns the number of elements in the list.
     * 
     * @return the number of elements
     */
    int size();

    /**
     * Returns true if the list contains no elements.
     * 
     * @return true if empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all elements from the list.
     */
    void clear();

    /**
     * Replaces the element at the specified position.
     * 
     * @param index index of the element to replace
     * @param item new element to be stored
     * @throws IndexOutOfBoundsException if index is out of range (index < 0 || index >= size())
     */
    void set(int index, T item);
}