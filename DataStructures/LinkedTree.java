package dataStructures;

import java.io.*;

/**
 * Abstract base class for a linked tree data structure.
 *
 * Space Complexity: O(N) where N is the number of elements stored in the tree
 * (stores one node per element).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic element
 */
abstract class LinkedTree<E> implements Serializable {
    @Serial
    private static final long serialVersionUID = 0L;

    /**
     * Root node of the tree.
     */
    transient InfoNode<E> root;

    /**
     * Number of elements currently stored in the tree.
     */
    transient int currentSize;

    /**
     * Constructs an empty linked tree.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public LinkedTree() {
        root = null;
        currentSize = 0;
    }

    /**
     * Returns true iff the tree contains no entries.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true if the tree is empty
     */
    public boolean isEmpty() {
        return currentSize == 0;
    }

    /**
     * Returns the number of entries in the tree.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return number of elements in the tree
     */
    public int size() {
        return currentSize;
    }

    /**
     * Returns the root node of the tree.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the root InfoNode of the tree, or null if empty
     */
    InfoNode<E> root() {
        return root;
    }

    /**
     * Returns a level-order (breadth-first) iterator over the elements of the tree,
     * used to preserve tree topology during serialization.
     *
     * @return a level-order iterator of the tree elements
     */
    abstract Iterator<E> iteratorLevel();

    /**
     * Custom serialization hook that writes subclass metadata, tree size, and all
     * elements in level-order to the output stream.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty.
     * Worst Case: O(N) where N is the number of elements in the tree.
     *
     * @param oos the ObjectOutputStream to write the object state to
     * @throws IOException if an I/O error occurs during writing
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        writeData(oos);
        oos.writeInt(currentSize); // write the size
        Iterator<E> it = iteratorLevel();
        while (it.hasNext()) {
            E elem = it.next();
            oos.writeObject(elem); // write each element
        }
    }

    /**
     * Custom deserialization hook that restores subclass metadata and reinserts all
     * serialized elements into the tree.
     *
     * Time Complexity:
     * Best Case: O(1) when the serialized tree is empty.
     * Worst Case: O(N^2) in an unbalanced tree where each insertion takes O(N)
     * (O(N log N) if the tree remains balanced).
     *
     * @param ois the ObjectInputStream from which to read the object state
     * @throws IOException            if an I/O error occurs during reading
     * @throws ClassNotFoundException if the class of a serialized object cannot be found
     */
    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        readData(ois);
        int size = ois.readInt(); // read the size
        for (int i = 0; i < size; i++) { // add each element on the list
            @SuppressWarnings("unchecked")
            E element = (E) ois.readObject();
            addElem(element);
        }
    }

    /**
     * Inserts a single element into the tree during deserialization.
     *
     * @param element the element to insert
     */
    abstract void addElem(E element);

    /**
     * Subclass hook for writing additional implementation-specific fields during serialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param oos the ObjectOutputStream to write subclass data to
     * @throws IOException if an I/O error occurs during writing
     */
    void writeData(ObjectOutputStream oos) throws IOException {
    }

    /**
     * Subclass hook for reading additional implementation-specific fields during deserialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param ois the ObjectInputStream from which to read subclass data
     * @throws IOException            if an I/O error occurs during reading
     * @throws ClassNotFoundException if a serialized class cannot be found
     */
    void readData(ObjectInputStream ois) throws IOException, ClassNotFoundException {
    }
}