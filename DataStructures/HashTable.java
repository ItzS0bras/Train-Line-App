package dataStructures;
import java.io.*;

/**
 * Abstract base class for Hash Table implementations of the Map interface.
 *
 * Space Complexity: O(M + N) where M is the table capacity and N is the number
 * of entries stored in the map (plus O(1) constant space for the static PRIMES table).
 *
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
abstract class HashTable<K, V> implements Map<K, V> {
    @Serial
    private static final long serialVersionUID = 1L;

    // Default size of the hash table.
    static final int DEFAULT_CAPACITY = 50;
    // Resize Factor
    static final int FACTOR = 2;

    // Number of entries in the hash table.
    transient int currentSize;

    // Number of entries to reach MAX_LOAD_FACTOR.
    transient int maxSize;

    /**
     * Constructs an empty hash table with zero entries.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public HashTable() {
        currentSize = 0;
    }

    /**
     * Returns the smallest prime number from the predefined PRIMES array that is
     * strictly greater than the specified number, or 0 if none exists.
     *
     * Time Complexity:
     * Best Case: O(1) when number is smaller than the first prime (11).
     * Worst Case: O(1) (iterates over a fixed-size constant array of 48 primes).
     *
     * @param number the lower bound value.
     * @return the next prime strictly greater than number, or 0 if out of range.
     */
    protected static int nextPrime(int number) {
        for (int prime : PRIMES) {
            if (prime > number)
                return prime;
        }
        return 0;
    }

    protected static final int[] PRIMES = {11, 17, 19, 31, 47, 73,
            113, 181, 277, 421, 643, 967,
            1451, 2179, 3299, 4951, 7433,
            11173, 16763, 25163, 37747, 56671, 85009,
            127529, 191299, 287003, 430517, 645787, 968689,
            1453043, 2179571, 3269377, 4904077, 7356119,
            11034223, 16551361, 24827059, 37240597, 55860923, 83791441,
            125687173, 188530777, 282796177, 424194271, 636291413, 954437161,
            1431655751, 2147483647};

    /**
     * Checks whether the hash table has reached its maximum load threshold and requires rehashing.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true if currentSize equals maxSize, false otherwise.
     */
    protected boolean isFull() {
        return currentSize == maxSize;
    }

    /**
     * Returns true iff the map contains no entries.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true if the map is empty
     */
    public boolean isEmpty() {
        return currentSize == 0;
    }

    /**
     * Returns the number of entries in the map.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return number of elements in the map
     */
    public int size() {
        return currentSize;
    }

    /**
     * If there is an entry in the map whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the map whose key is the specified key,
     *         or null if the map does not have an entry with that key
     */
    public abstract V get(K key);

    /**
     * If there is an entry in the map whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with the key,
     *         or null if the map does not have an entry with that key
     */
    public abstract V put(K key, V value);

    /**
     * If there is an entry in the map whose key is the specified key,
     * removes it from the map and returns its value;
     * otherwise, returns null.
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with the key,
     *         or null if the map does not have an entry with that key
     */
    public abstract V remove(K key);

    /**
     * Returns an iterator of the entries in the map.
     *
     * @return iterator of the entries in the map
     */
    public abstract Iterator<Entry<K, V>> iterator();

    /**
     * Custom serialization hook that writes metadata and all map entries sequentially
     * to the output stream.
     *
     * Time Complexity:
     * Best Case: O(M) when the table is empty (scans M buckets to initialize/advance iterator).
     * Worst Case: O(M + N) where M is the table capacity and N is the number of entries.
     *
     * @param oos the ObjectOutputStream to write the object state to.
     * @throws IOException if an I/O error occurs during serialization.
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject(); // write the normal attributes
        writeData(oos);
        oos.writeInt(maxSize);
        oos.writeInt(currentSize); // write the size
        Iterator<Entry<K, V>> it = iterator();
        while (it.hasNext())
            oos.writeObject(it.next()); // write each element
    }

    /**
     * Custom deserialization hook that restores metadata and reinserts all serialized
     * entries into the hash table.
     *
     * Time Complexity:
     * Best Case: O(1) when the serialized map is empty.
     * Worst Case: O(N^2) if all N keys collide into the same bucket (O(N) amortized under uniform hashing).
     *
     * @param ois the ObjectInputStream from which to read the object state.
     * @throws IOException            if an I/O error occurs during deserialization.
     * @throws ClassNotFoundException if the class of a serialized object cannot be found.
     */
    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject(); // read the normal attributes
        readData(ois);
        maxSize = ois.readInt();
        int size = ois.readInt(); // read the size
        for (int i = 0; i < size; i++) { // add each element on the list
            @SuppressWarnings("unchecked")
            Entry<K, V> element = (Entry<K, V>) ois.readObject();
            put(element.key(), element.value());
        }
    }

    /**
     * Subclass hook for writing additional implementation-specific fields during serialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param out the ObjectOutputStream to write subclass data to.
     * @throws IOException if an I/O error occurs during writing.
     */
    void writeData(ObjectOutputStream out) throws IOException {
    }

    /**
     * Subclass hook for reading additional implementation-specific fields during deserialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param in the ObjectInputStream from which to read subclass data.
     * @throws IOException            if an I/O error occurs during reading.
     * @throws ClassNotFoundException if a serialized class cannot be found.
     */
    void readData(ObjectInputStream in) throws IOException, ClassNotFoundException {
    }
}