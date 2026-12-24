package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * SepChain Hash Table Iterator.
 *
 * Space Complexity: O(1) auxiliary space, as it only maintains a reference to the
 * bucket array, an integer index, and a bucket iterator.
 *
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
class SepChainHTIterator<K,V> implements Iterator<Map.Entry<K,V>> {

    private Set<Map.Entry<K,V>>[] table;
    private int currentIndex;
    private Iterator<Map.Entry<K,V>> currentIterator;

    /**
     * Constructs a new iterator over the specified hash table bucket array.
     *
     * Time Complexity:
     * Best Case: O(1) when the first bucket is non-empty.
     * Worst Case: O(M) where M is the bucket array length (when the table is empty
     * or only the last bucket contains entries).
     *
     * @param table the array of bucket sets backing the hash table
     */
    public SepChainHTIterator(Set<Map.Entry<K, V>>[] table) {
        this.table = table;
        rewind();
    }

    /**
     * Returns true if the iteration has more elements.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true iff the iteration has more elements
     */
    @Override
    public boolean hasNext() {
        return currentIterator != null && currentIterator.hasNext();
    }

/**
 * Returns the next entry in the iteration and advances to the next non-empty bucket
 * if the current bucket iterator is exhausted.
 *
 * Time Complexity:
 * Best Case: O(1) when the current bucket has another entry or the next bucket is non-empty.
 * Worst Case: O(M) where M is the bucket array length (when remaining buckets are empty).
 *
 * @return the next entry in the iteration
 * @throws NoSuchElementException if the iteration has no more elements
 *
 */
    @Override
    public Map.Entry<K, V> next() throws NoSuchElementException {
        if(!hasNext()){
            throw new NoSuchElementException();
        }

        Map.Entry<K,V> entry = currentIterator.next();

        while (!currentIterator.hasNext() && currentIndex < table.length - 1){
            currentIndex++;
            currentIterator = table[currentIndex].iterator();

            if(currentIterator.hasNext())
                break;
        }
        return entry;
    }

    @Override
    public void rewind() {
        currentIndex = 0;

        currentIterator = table[currentIndex].iterator();

        while (!currentIterator.hasNext() && currentIndex < table.length - 1) {
            currentIndex++;
            currentIterator = table[currentIndex].iterator();
        }
    }
}

