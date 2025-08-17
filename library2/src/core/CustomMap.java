package core;

/**
 * A custom Map interface that defines the basic operations for a key-value mapping data structure.
 * This provides the contract for map implementations in the library system.
 *
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 */
public interface CustomMap<K, V> {
    
    /**
     * Associates the specified value with the specified key in this map.
     * If the map previously contained a mapping for the key, the old value is replaced.
     *
     * @param key the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     */
    void put(K key, V value);

    /**
     * Returns the value to which the specified key is mapped,
     * or null if this map contains no mapping for the key.
     *
     * @param key the key whose associated value is to be returned
     * @return the value to which the specified key is mapped, or null if no mapping exists
     */
    V get(K key);

    /**
     * Returns true if this map contains a mapping for the specified key.
     *
     * @param key the key whose presence is to be tested
     * @return true if this map contains a mapping for the key
     */
    boolean containsKey(K key);

    /**
     * Removes the mapping for a key from this map if it is present.
     *
     * @param key the key whose mapping is to be removed
     * @return the previous value associated with key, or null if no mapping existed
     */
    V remove(K key);

    /**
     * Returns the number of key-value mappings in this map.
     *
     * @return the number of key-value mappings
     */
    int size();

    /**
     * Returns true if this map contains no key-value mappings.
     *
     * @return true if empty
     */
    boolean isEmpty();

    /**
     * Removes all mappings from this map.
     */
    void clear();

    /**
     * Returns a list view of the keys contained in this map.
     * The order of keys is implementation-dependent.
     *
     * @return a list containing all keys in the map
     */
    CustomList<K> keySet();
}