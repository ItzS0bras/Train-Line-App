package dataStructures;

import java.io.*;

/**
 * Linked List
 * Includes description of general methods to be implemented by linked lists.
 *
 * Space Complexity: O(N), where N is the number of elements stored in the list.
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
abstract class LinkedList<E> implements Serializable {
    @Serial
    private static final long serialVersionUID = 0L;
    /**
     *  Node at the head of the list.
     */
    transient LinkedNode<E> head;
    /**
     * Node at the tail of the list.
     */
    transient LinkedNode<E> tail;
    /**
     * Number of elements in the list.
     */
    transient int currentSize;


    /**
     * Constructor of an empty linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     */
    public LinkedList(){
        head=null;
        tail=null;
        currentSize=0;
    }

    /**
     * Returns true iff the list contains no elements.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @return true if the list is empty
     */
    public boolean isEmpty() {
        return currentSize == 0;
    }

    /**
     * Returns the number of elements in the list.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @return number of elements in the list
     */
    public int size() {
        return currentSize;
    }

    /**
     * Returns an iterator of the elements in the list (in a proper sequence).
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (only creates the iterator; traversing it costs O(N))
     *
     * @return Iterator of the elements in the list
     */
    public Iterator<E> iterator() {
        return new LinkedIterator<>(head);
    }

    /**
     * Inserts a node at the head of the list.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @param newNode node to be inserted
     */
    void addFirstNode(LinkedNode<E> newNode){
        newNode.setNext(head);
        if(isEmpty()){
            tail = newNode;
        }
        head = newNode;
        currentSize++;
    }

    /**
     * Inserts a node at the tail of the list.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (direct access through tail)
     *
     * @param newNode node to be inserted
     */
    void addLastNode(LinkedNode<E> newNode){
        if(this.isEmpty()) addFirstNode(newNode);
        else {
            tail.setNext(newNode);
            tail = newNode;
            currentSize++;
        }
    }

    /**
     * Record with two consecutive nodes of the list.
     *
     * @param prev the node before node and null if the node is the head
     * @param node the node itself
     */
    record pairNode<E>(LinkedNode<E> prev, LinkedNode<E> node){}

    /**
     * Inserts the node (newNode) between pair.prev() and pair.node().
     * Pre-condition: pair.prev() != null && pair.node() != null.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (the pair is already given, so no traversal is needed)
     *
     * @param pair    the two consecutive nodes between which the new node is inserted
     * @param newNode node to be inserted
     */
    void addMiddleNode(pairNode<E> pair,LinkedNode<E> newNode){
        pair.prev().setNext(newNode);
        newNode.setNext(pair.node());
        currentSize++;
    }

    /**
     * Removes the first node of the list.
     * Pre-condition: !isEmpty().
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @return the element of the removed node
     */
    E removeFirstNode(){
        E elem = head.getElement();
        head = head.getNext();
        currentSize--;

        if(isEmpty()){
            tail = null;
        }
        return elem;
    }

    /**
     * Removes the last node of the list (pair.node()); pair.prev() becomes the new tail.
     * Pre-condition: !isEmpty(). If size() == 1 the pair is ignored and the only node
     * is removed.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (the pair is already given, so no traversal is needed)
     *
     * @param pair the last node of the list and the node before it
     * @return the element of the removed node
     */
    E removeLastNode(pairNode<E> pair){
        if(size()==1)
            return removeFirstNode();
        E elem = pair.node().getElement();
        pair.prev().setNext(null);
        tail = pair.prev();
        currentSize--;
        return elem;
    }

    /**
     * Removes the node pair.node() from the list, linking pair.prev() to its next node.
     * Pre-condition: pair.prev() != null && pair.node() != null.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (the pair is already given, so no traversal is needed)
     *
     * @param pair the node to be removed and the node before it
     */
    void removeMiddleNode(pairNode<E> pair) {
        pair.prev().setNext(pair.node().getNext());
        currentSize--;
    }

    /**
     * Searches for the node that contains the given element.
     *
     * Time Complexity:
     * - Best Case: O(1) (the element is at the head of the list, or the list is empty)
     * - Worst Case: O(N) (the element is at the end of the list or does not exist, making it
     * necessary to go through the N nodes)
     *
     * @param element element to be searched in the list
     * @return pair with the previous node and the node of the element, or null if the
     * list does not contain the element
     */
    pairNode<E>  nodeOf(E element){
        LinkedNode<E> prev = null;
        LinkedNode<E> node = head;

        while (node!= null){
            if(node.getElement().equals(element)){
                return new pairNode<>(prev,node);
            }
            prev = node;
            node = node.getNext();
        }
        return null;
    }

    /**
     * Returns the first node of the list.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @return the head node, or null if the list is empty
     */
    LinkedNode<E> getFirstNode(){
        return head;
    }

    /**
     * Returns the last node of the list.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @return the tail node, or null if the list is empty
     */
    LinkedNode<E> getLastNode(){
        return tail;
    }

    /**
     * Serializes the list: first the data written by {@link #writeData}, then the
     * size and finally the elements, in order. The nodes themselves are not
     * serialized, which avoids deep recursion in long lists.
     *
     * Time Complexity:
     * - Best Case: O(1) (the list is empty)
     * - Worst Case: O(N) (iterates through all the nodes to write them on the stream)
     *
     * @param oos Used to write the data to the stream
     * @throws IOException if an I/O error occurs while writing
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        writeData(oos);
        oos.writeInt(currentSize);
        LinkedNode<E> node = head;
        while (node != null) {
            oos.writeObject(node.getElement());
            node = node.getNext();
        }
    }

    /**
     * Deserializes the list: reads the data handled by {@link #readData}, then the
     * size and rebuilds the list by adding each element with {@link #addElem}.
     *
     * Time Complexity:
     * - Best Case: O(1) (the list is empty)
     * - Worst Case: O(N) (reads and adds all the elements, each addElem being O(1))
     *
     * @param ois Used to read the data from the stream
     * @throws IOException if an I/O error occurs while reading
     * @throws ClassNotFoundException if the class of a serialized element cannot be found
     */
    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        readData(ois);
        int size = ois.readInt();
        for (int i = 0; i < size; i++) {
            @SuppressWarnings("unchecked")
            E element = (E) ois.readObject();
            addElem(element);
        }
    }

    /**
     * Hook that lets subclasses write their own fields during serialization.
     * Does nothing by default.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (for the default implementation; overrides may differ)
     *
     * @param out stream where the data is written
     * @throws IOException if an I/O error occurs while writing
     */
    void writeData(ObjectOutputStream out) throws IOException {}

    /**
     * Hook that lets subclasses read their own fields during deserialization.
     * Does nothing by default.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (for the default implementation; overrides may differ)
     *
     * @param in stream where the data is read from
     * @throws IOException            if an I/O error occurs while reading
     * @throws ClassNotFoundException if the class of a serialized object cannot be found
     */
    void readData(ObjectInputStream in) throws IOException, ClassNotFoundException {}

    /**
     * Adds an element at the end of the list. Used to rebuild the list during
     * deserialization.
     *
     * Time Complexity (expected from implementations):
     * - Best Case: O(1)
     * - Worst Case: O(1)
     *
     * @param element element to be added
     */
    abstract void addElem(E element);
}
