package dataStructures;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Separate Chaining Hash Table implementation of a Map, resolving collisions
 * through an array of SetLinkedList buckets.
 *
 * Space Complexity: O(M + N) where M is the bucket array length and N is the number
 * of entries stored in the hash table.
 *
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class SepChainHashTable<K, V> extends HashTable<K, V> {

    // Load factors
    static final float IDEAL_LOAD_FACTOR = 0.75f;
    static final float MAX_LOAD_FACTOR = 0.9f;

    // The array of sets (buckets).
    private transient Set<Entry<K, V>>[] table;

    /**
     * Constructs an empty separate chaining hash table with the default initial capacity.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (allocates and initializes a fixed default-sized bucket array).
     */
    public SepChainHashTable() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Constructs an empty separate chaining hash table sized to accommodate at least
     * the specified expected capacity at the ideal load factor.
     *
     * Time Complexity:
     * Best Case: O(M) where M is the prime bucket array length chosen for capacity.
     * Worst Case: O(M) where M is the prime bucket array length chosen for capacity.
     *
     * @param capacity the expected initial number of entries
     */
    public SepChainHashTable(int capacity) {
        super();
        table = createTable(capacity);
    }

    /**
     * Allocates and initializes a new array of empty SetLinkedList buckets sized to the
     * next prime strictly greater than (capacity / IDEAL_LOAD_FACTOR).
     *
     * Time Complexity:
     * Best Case: O(M) where M is the resulting prime table length.
     * Worst Case: O(M) where M is the resulting prime table length.
     *
     * @param capacity the target capacity before load factor adjustment
     * @return the newly initialized bucket array
     */
    @SuppressWarnings("unchecked")
    private Set<Entry<K, V>>[] createTable(int capacity) {
        Set<Entry<K, V>>[] aux;
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        maxSize = (int) (arraySize * MAX_LOAD_FACTOR);
        // Compiler gives a warning.
        aux = (Set<Entry<K, V>>[]) new Set[arraySize];
        for (int i = 0; i < arraySize; i++)
            aux[i] = new SetLinkedList<>();
        return aux;
    }

    /**
     * Doubles the capacity factor, allocates a larger prime-sized bucket array,
     * and rehashes all existing entries into the new table.
     *
     * Time Complexity:
     * Best Case: O(M + N) where M is the new table length and N is the current number of entries.
     * Worst Case: O(M + N^2) if all N keys collide into the same bucket in the new table
     * (O(M + N) expected under uniform hashing).
     */
    private void rehash() {
        Set<Entry<K, V>>[] oldTable = table;
        table = createTable(oldTable.length * FACTOR);

        for (Set<Entry<K, V>> entrySet : oldTable) {
            Iterator<Entry<K, V>> it = entrySet.iterator();
            while (it.hasNext()) {
                Entry<K, V> next = it.next();
                int idx = hash(next.key());
                table[idx].put(next);
            }
        }
    }

    /**
     * Computes the non-negative bucket index for the specified key.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (assuming constant-time hashCode computation).
     *
     * @param key the key to hash
     * @return the bucket index in the range [0, table.length - 1]
     */
    int hash(K key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when key is null, the bucket is empty, or the key is at the head of the bucket.
     * Worst Case: O(N) where N is the number of entries in the map if all keys collide into one bucket
     * (O(1) expected under uniform hashing).
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     *         or null if the dictionary does not have an entry with that key
     */
    @Override
    public V get(K key) {
        if (key == null) return null;
        int idx = hash(key);
        Entry<K, V> entryToGet = table[idx].get(new Entry<>(key, null));
        if (entryToGet == null) return null;
        return entryToGet.value();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when no rehash is needed and the bucket is empty or contains the key at its head.
     * Worst Case: O(M + N^2) when a rehash is triggered and all N keys collide into one bucket
     * (O(1) amortized expected time under uniform hashing).
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with the key,
     *         or null if the dictionary does not have an entry with that key
     */
    @Override
    public V put(K key, V value) {
        if (isFull())
            rehash();
        int idx = hash(key);
        Entry<K, V> entry = new Entry<>(key, value);
        if (table[idx].contains(entry)) {
            Entry<K, V> oldEntry = table[idx].replace(entry);
            return oldEntry.value();
        } else {
            table[idx].put(entry);
            currentSize++;
        }
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when the bucket is empty or the matching entry is at the head of the bucket.
     * Worst Case: O(N) where N is the number of entries in the map if all keys collide into one bucket
     * (O(1) expected under uniform hashing).
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with the key,
     *         or null if the dictionary does not have an entry with that key
     */
    @Override
    public V remove(K key) {
        int idx = hash(key);
        Entry<K, V> entryToGet = new Entry<>(key, null);
        Entry<K, V> entryToRemove = table[idx].remove(entryToGet);

        if (entryToRemove != null) {
            currentSize--;
            return entryToRemove.value();
        }
        return null;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * Time Complexity:
     * Best Case: O(1) when the first bucket is non-empty.
     * Worst Case: O(M) where M is the bucket array length (when the table is empty or only the last bucket is occupied).
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHTIterator<>(table);
    }

    /**
     * Writes the bucket array length to the output stream during serialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param oos the ObjectOutputStream to write metadata to
     * @throws IOException if an I/O error occurs during writing
     */
    void writeData(ObjectOutputStream oos)
            throws IOException {
        oos.writeInt(table.length);
    }

    /**
     * Reads the bucket array length from the input stream and initializes the empty
     * bucket array during deserialization.
     *
     * Time Complexity:
     * Best Case: O(1) if length is invalid (throws IOException immediately).
     * Worst Case: O(M) where M is the serialized bucket array length.
     *
     * @param ios the ObjectInputStream from which to read metadata
     * @throws IOException            if an I/O error occurs or the capacity is non-positive
     * @throws ClassNotFoundException if a serialized class cannot be found
     */
    @SuppressWarnings("unchecked")
    void readData(ObjectInputStream ios)
            throws IOException, ClassNotFoundException {

        int length = ios.readInt();

        if (length <= 0) {
            throw new IOException("Invalid hash table capacity");
        }

        table = (Set<Entry<K, V>>[]) new Set[length];

        for (int i = 0; i < length; i++) {
            table[i] = new SetLinkedList<>();
        }
    }
}