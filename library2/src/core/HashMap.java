package core;

/**
 * A custom implementation of a HashMap that stores key-value pairs.
 * This implementation uses separate chaining for collision resolution.
 *
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 */
public class HashMap<K, V> implements CustomMap<K, V> {
    
    // Constants for default configuration
    private static final int DEFAULT_CAPACITY = 16;         // Default initial capacity
    private static final float LOAD_FACTOR = 0.75f;        // Load factor for resizing
    
    // The hash table array where entries are stored
    private Entry<K, V>[] table;
    private int size;                                      // Number of key-value mappings
    
    /**
     * Inner class representing a key-value pair entry in the hash map.
     * Contains references to form a linked list for collision resolution.
     */
    private static class Entry<K, V> {
        final K key;      // The key (immutable once set)
        V value;          // The value associated with the key
        Entry<K, V> next; // Reference to next entry in the bucket (for chaining)
        
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    /**
     * Constructs an empty HashMap with the default initial capacity.
     * Uses unchecked cast to create generic array (safe in this context).
     */
    @SuppressWarnings("unchecked")
    public HashMap() {
        this.table = (Entry<K, V>[]) new Entry<?,?>[DEFAULT_CAPACITY];
        this.size = 0;
    }
    
    /**
     * Associates the specified value with the specified key in this map.
     * If the map previously contained a mapping for the key, the old value is replaced.
     *
     * @param key the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     * @throws IllegalArgumentException if the key is null
     */
    @Override
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        // Calculate hash and determine bucket index
        int hash = hash(key);
        int index = hash % table.length;
        
        // Check if key already exists in bucket
        Entry<K, V> entry = table[index];
        while (entry != null) {
            if (entry.key.equals(key)) {
                // Update existing value
                entry.value = value;
                return;
            }
            entry = entry.next;
        }
        
        // Create new entry and add to head of bucket's chain
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
        size++;
        
        // Resize if load factor exceeded
        if ((float)size / table.length > LOAD_FACTOR) {
            resize();
        }
    }
    
    /**
     * Returns the value to which the specified key is mapped,
     * or null if this map contains no mapping for the key.
     *
     * @param key the key whose associated value is to be returned
     * @return the value to which the specified key is mapped, or null if no mapping
     * @throws IllegalArgumentException if the key is null
     */
    @Override
    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        int hash = hash(key);
        int index = hash % table.length;
        
        // Search through bucket's chain
        Entry<K, V> entry = table[index];
        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
            entry = entry.next;
        }
        return null;
    }
    
    /**
     * Returns true if this map contains a mapping for the specified key.
     *
     * @param key the key whose presence is to be tested
     * @return true if this map contains a mapping for the key
     */
    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }
    
    /**
     * Removes the mapping for a key from this map if it is present.
     *
     * @param key the key whose mapping is to be removed
     * @return the previous value associated with key, or null if no mapping
     * @throws IllegalArgumentException if the key is null
     */
    @Override
    public V remove(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        
        int hash = hash(key);
        int index = hash % table.length;
        
        Entry<K, V> prev = null;
        Entry<K, V> entry = table[index];
        
        while (entry != null) {
            if (entry.key.equals(key)) {
                // Remove entry from chain
                if (prev == null) {
                    table[index] = entry.next;  // Remove head of chain
                } else {
                    prev.next = entry.next;     // Remove from middle/end
                }
                size--;
                return entry.value;
            }
            prev = entry;
            entry = entry.next;
        }
        return null;
    }
    
    /**
     * Returns the number of key-value mappings in this map.
     *
     * @return the number of key-value mappings
     */
    @Override
    public int size() {
        return size;
    }
    
    /**
     * Returns true if this map contains no key-value mappings.
     *
     * @return true if empty
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Removes all mappings from this map.
     */
    @Override
    public void clear() {
        for (int i = 0; i < table.length; i++) {
            table[i] = null;
        }
        size = 0;
    }
    
    /**
     * Returns a list view of the keys contained in this map.
     *
     * @return a list of keys
     */
    @Override
    public CustomList<K> keySet() {
        ArrayList<K> keys = new ArrayList<>();
        // Iterate through all buckets
        for (int i = 0; i < table.length; i++) {
            Entry<K, V> entry = table[i];
            // Iterate through chain in each bucket
            while (entry != null) {
                keys.add(entry.key);
                entry = entry.next;
            }
        }
        return keys;
    }
    
    /**
     * Computes the hash value for a key, ensuring it's non-negative.
     *
     * @param key the key to hash
     * @return the computed hash value
     */
    private int hash(K key) {
        // Mask off sign bit to ensure positive index
        return key.hashCode() & 0x7FFFFFFF;
    }
    
    /**
     * Doubles the size of the hash table and rehashes all entries.
     * Called when load factor exceeds threshold.
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] oldTable = table;
        // Create new table with double capacity
        table = (Entry<K, V>[]) new Entry<?,?>[oldTable.length * 2];
        size = 0;
        
        // Rehash all existing entries
        for (int i = 0; i < oldTable.length; i++) {
            Entry<K, V> entry = oldTable[i];
            while (entry != null) {
                put(entry.key, entry.value);  // Re-insert with new table size
                entry = entry.next;
            }
        }
    }
}