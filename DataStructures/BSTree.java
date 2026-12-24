package dataStructures;

import dataStructures.exceptions.EmptyMapException;
import dataStructures.Map.Entry;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;

/**
 * Binary Search Tree Sorted Map implementation.
 *
 * Space Complexity: O(N) where N is the number of entries stored in the tree
 * (each entry requires one tree node with parent and child references).
 *
 * @author AED Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTree<K extends Comparable<K>, V> extends BTree<Entry<K, V>> implements SortedMap<K, V> {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Comparator used to order keys in the tree.
     */
    private Comparator<K> comparator;

    /**
     * Default comparator relying on the natural ordering of <code>Comparable</code> keys.
     *
     * @param <K> Generic Key type
     */
    static class DefaultComparator<K extends Comparable<K>> implements Comparator<K> {
        @Serial
        private static final long serialVersionUID = 1L;

        /**
         * Compares two keys using their natural ordering.
         *
         * Time Complexity:
         * Best Case: O(1)
         * Worst Case: O(1)
         *
         * @param a the first key to compare.
         * @param b the second key to compare.
         * @return a negative integer, zero, or a positive integer as <code>a</code> is less than,
         *         equal to, or greater than <code>b</code>.
         */
        public int compare(K a, K b) {
            return a.compareTo(b);
        }
    }

    /**
     * Constructs an empty <code>BSTree</code> using the natural ordering of keys.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public BSTree() {
        super();
        comparator = new DefaultComparator<>();
    }

    /**
     * Constructs an empty <code>BSTree</code> using the specified key comparator.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param compare the comparator used to order keys in this map.
     */
    public BSTree(Comparator<K> compare) {
        super();
        comparator = compare;
    }

    /**
     * Returns the entry with the smallest key in the map.
     *
     * Time Complexity:
     * Best Case: O(1) when the map is empty or the root has no left child.
     * Worst Case: O(N) where N is the number of entries in a left-skewed tree.
     *
     * @return the entry with the minimum key.
     * @throws EmptyMapException if the map contains no entries.
     */
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Returns the entry with the largest key in the map.
     *
     * Time Complexity:
     * Best Case: O(1) when the map is empty or the root has no right child.
     * Worst Case: O(N) where N is the number of entries in a right-skewed tree (O(log N) if balanced).
     *
     * @return the entry with the maximum key.
     * @throws EmptyMapException if the map contains no entries.
     */
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns <code>null</code>.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the target key is at the root.
     * Worst Case: O(N) where N is the number of entries in an unbalanced tree (O(log N) if balanced).
     *
     * @param key whose associated value is to be returned.
     * @return value of entry in the dictionary whose key is the specified key,
     *         or <code>null</code> if the dictionary does not have an entry with that key.
     */
    public V get(K key) {
        if (getNode(key) != null) {
            return getNode(key).getElement().value();
        }
        return null;
    }

    /**
     * Searches the binary search tree for the node containing the specified key.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the key matches the root node.
     * Worst Case: O(N) where N is the number of nodes in an unbalanced tree.
     *
     * @param key the key to search for.
     * @return the <code>BTNode</code> holding the matching key, or <code>null</code> if not found.
     */
    BTNode<Entry<K, V>> getNode(K key) {
        BTNode<Entry<K, V>> node = (BTNode<Entry<K, V>>) root();
        while (node != null) {
            int cmp = comparator.compare(key, node.getElement().key());
            if (cmp == 0) return node;
            else if (cmp < 0) {
                node = (BTNode<Entry<K, V>>) node.getLeftChild();
            } else {
                node = (BTNode<Entry<K, V>>) node.getRightChild();
            }
        }
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns <code>null</code>.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the key matches the root node.
     * Worst Case: O(N) where N is the number of entries in an unbalanced tree (O(log N) if balanced).
     *
     * @param key   with which the specified value is to be associated.
     * @param value to be associated with the specified key.
     * @return previous value associated with key,
     *         or <code>null</code> if the dictionary did not have an entry with that key.
     */
    public V put(K key, V value) {
        if (currentSize == 0) {
            root = new BTNode<>(new Entry<>(key, value));
            currentSize++;
            return null;
        }
        BTNode<Entry<K, V>> node = getNode(key);
        if (node != null) {
            V oldVal = node.getElement().value();
            node.setElement(new Entry<>(key, value));
            return oldVal;
        } else {
            BTNode<Entry<K, V>> parent = getNodeBeforeNew(key);
            BTNode<Entry<K, V>> newNode = new BTNode<>(new Entry<>(key, value), parent);
            int cmp = comparator.compare(key, parent.getElement().key());
            if (cmp < 0) {
                parent.setLeftChild(newNode);
            } else
                parent.setRightChild(newNode);
        }
        currentSize++;
        return null;
    }

    /**
     * Traverses the tree from the root to locate the parent node under which a new
     * key should be inserted.
     *
     * Time Complexity:
     * Best Case: O(1) when the root has no child in the insertion direction.
     * Worst Case: O(N) where N is the number of nodes in an unbalanced tree (O(log N) if balanced).
     *
     * @param key the key to be inserted.
     * @return the parent <code>BTNode</code> where the new entry will be attached.
     */
    private BTNode<Entry<K, V>> getNodeBeforeNew(K key) {
        BTNode<Entry<K, V>> node = (BTNode<Entry<K, V>>) root();
        BTNode<Entry<K, V>> parent = null;
        while (node != null) {
            parent = node;
            int cmp = comparator.compare(key, node.getElement().key());
            if (cmp < 0) {
                node = (BTNode<Entry<K, V>>) node.getLeftChild();
            } else {
                node = (BTNode<Entry<K, V>>) node.getRightChild();
            }
        }
        return parent;
    }

    /**
     * If there is an entry in the map whose key is the specified key,
     * removes it from the map and returns its value;
     * otherwise, returns <code>null</code>.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty, the key is not at the root and root is a leaf,
     * or the root is removed and has at most one child.
     * Worst Case: O(N) where N is the number of entries in an unbalanced tree.
     *
     * @param key whose entry is to be removed from the map.
     * @return previous value associated with key,
     *         or <code>null</code> if the dictionary did not have an entry with that key.
     */
    public V remove(K key) {
        BTNode<Entry<K, V>> node = getNode(key);
        if (node == null || comparator.compare(key, node.getElement().key()) != 0)
            return null;
        V old = node.getElement().value();
        if (node.getLeftChild() != null && node.getRightChild() != null) {
            BTNode<Entry<K, V>> succ = ((BTNode<Entry<K, V>>) node.getRightChild()).furtherLeftElement();
            node.setElement(succ.getElement());
            node = succ;
        }
        unlink(node);
        currentSize--;
        return old;
    }

    /**
     * Unlinks a node with at most one non-null child from the tree, reconnecting
     * its child directly to its parent.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param node the node to remove from the tree structure.
     */
    private void unlink(BTNode<Entry<K, V>> node) {
        InfoNode<Entry<K, V>> child =
                node.getLeftChild() != null ? node.getLeftChild() : node.getRightChild();
        BTNode<Entry<K, V>> parent = (BTNode<Entry<K, V>>) node.getParent();
        if (child != null)
            ((BTNode<Entry<K, V>>) child).setParent(parent);
        if (parent == null) root = child;
        else if (parent.getLeftChild() == node) parent.setLeftChild(child);
        else parent.setRightChild(child);
    }

    /**
     * Returns an in-order iterator of the entries in the dictionary (sorted by ascending key).
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the root has no left child.
     * Worst Case: O(N) where N is the number of entries in a left-skewed tree.
     *
     * @return in-order iterator of the entries in the dictionary.
     */
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K, V>>) root);
    }

    /**
     * Returns a breadth-first iterator of the entries in the tree, used for manual serialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return breadth-first iterator of the entries in the tree.
     */
    Iterator<Entry<K, V>> iteratorLevel() {
        return new BreadthIterator<>((BTNode<Entry<K, V>>) root);
    }

    /**
     * Inserts a key-value entry directly into the tree during deserialization.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty.
     * Worst Case: O(N) where N is the number of entries in an unbalanced tree.
     *
     * @param element the entry to insert into the tree.
     */
    void addElem(Entry<K, V> element) {
        put(element.key(), element.value());
    }

    /**
     * Serializes the tree's key comparator to the given output stream.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param oos the <code>ObjectOutputStream</code> to write the comparator to.
     * @throws IOException if an I/O error occurs during writing.
     */
    void writeData(ObjectOutputStream oos) throws IOException {
        oos.writeObject(comparator);
    }

    /**
     * Deserializes the tree's key comparator from the given input stream.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param ois the <code>ObjectInputStream</code> from which to read the comparator.
     * @throws IOException            if an I/O error occurs during reading.
     * @throws ClassNotFoundException if the comparator class cannot be found.
     */
    @SuppressWarnings("unchecked")
    void readData(ObjectInputStream ois)
            throws IOException, ClassNotFoundException {
        comparator = (Comparator<K>) ois.readObject();
    }
}