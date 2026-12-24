package dataStructures;

import dataStructures.exceptions.*;

/**
 * Sequence Linked List.
 *
 * Space Complexity: O(N) where N is the number of elements stored in the list
 * (inherited from LinkedList, storing one node per element).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
abstract class SequenceLinkedList<E> extends LinkedList<E> implements List<E> {

    /**
     * Constructor of an empty singly linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public SequenceLinkedList() {
        super();
    }

    /**
     * Returns the first element of the list.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (direct access through head)
     *
     * @return first element in the list
     * @throws NoSuchElementException if size() == 0
     */
    public E getFirst() {
        if (this.isEmpty())
            throw new NoSuchElementException();
        return head.getElement();
    }

    /**
     * Returns the last element of the list.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (direct access through tail)
     *
     * @return last element in the list
     * @throws NoSuchElementException if size() == 0
     */
    public E getLast() {
        if (this.isEmpty())
            throw new NoSuchElementException();
        return tail.getElement();
    }

    /**
     * Returns the element at the specified position in the list.
     * Range of valid positions: 0, ..., size()-1.
     * If the specified position is 0, it corresponds to getFirst.
     * If the specified position is size()-1, get corresponds to getLast.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 0 or size()-1, or the position is invalid)
     * Worst Case: O(N) (position is in the middle, requiring traversal of the list)
     *
     * @param position position of the element to be returned
     * @return element at position
     * @throws InvalidPositionException if position is not valid in the list
     */
    public E get(int position) {
        if (position < 0 || position >= currentSize)
            throw new InvalidPositionException();
        if (position == 0)
            return getFirst();
        if (position == currentSize - 1)
            return getLast();
        return getNode(position).getElement();
    }

    /**
     * Returns the node at the given position, traversing from the head.
     * Subclasses may override it with a faster traversal.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 0, no traversal needed)
     * Worst Case: O(N) (position is close to the tail, requiring traversal of almost
     * the entire list)
     *
     * @param position position of the node, 0 <= position < size()
     * @return the node at that position
     */
    LinkedNode<E> getNode(int position) {
        LinkedNode<E> node = head;
        for (int i = 0; i < position; i++)
            node = node.getNext();
        return node;
    }

    /**
     * Returns the position of the specified element in the list
     * if the list contains the element.
     * Otherwise, returns -1.
     *
     * Time Complexity:
     * Best Case: O(1) (the element is at the head of the list, or the list is empty)
     * Worst Case: O(N) (the element is at the end of the list or does not exist)
     *
     * @param element element to be searched in the list
     * @return position of the element in the list (or -1)
     */
    public int indexOf(E element) {
        int index = 0;
        for (LinkedNode<E> node = head; node != null; node = node.getNext()) {
            if (node.getElement().equals(element))
                return index;
            index++;
        }
        return NOT_FOUND;
    }

    /**
     * Inserts the specified element at the first position in the list.
     *
     * Time Complexity (expected from implementations):
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param element to be inserted
     */
    public abstract void addFirst(E element);

    /**
     * Inserts the specified element at the last position in the list.
     *
     * Time Complexity (expected from implementations):
     * Best Case: O(1)
     * Worst Case: O(1) (direct access through tail)
     *
     * @param element to be inserted
     */
    public abstract void addLast(E element);

    /**
     * Inserts the specified element at the specified position in the list.
     * Range of valid positions: 0, ..., size().
     * If the specified position is 0, add corresponds to addFirst.
     * If the specified position is size(), add corresponds to addLast.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 0 or size(), or the position is invalid)
     * Worst Case: O(N) (position is in the middle, requiring traversal of the list)
     *
     * @param position position where to insert the element
     * @param element  element to be inserted
     * @throws InvalidPositionException if position is not valid in the list
     */
    public void add(int position, E element) {
        if (position < 0 || position > currentSize)
            throw new InvalidPositionException();
        if (position == 0)
            addFirst(element);
        else if (position == currentSize)
            addLast(element);
        else
            addMiddle(position, element);
    }

    /**
     * Inserts the element at a middle position of the list.
     * Pre-condition: 0 < position < size().
     *
     * Time Complexity (expected from implementations):
     * Best Case: O(1) (position is next to the head; DoublyLinkedList also reaches
     * O(1) next to the tail)
     * Worst Case: O(N) (position is far from the ends of the list)
     *
     * @param position middle position for the insertion
     * @param element  element to be inserted
     */
    abstract void addMiddle(int position, E element);

    /**
     * Returns the node at the given position together with its previous node.
     * Pre-condition: 0 < position < size().
     *
     * Time Complexity:
     * Best Case: O(1) (position is 1, so the previous node is the head)
     * Worst Case: O(N) (position is close to the tail, requiring traversal of almost
     * the entire list)
     *
     * @param position position of the node
     * @return pair (previous, node)
     */
    pairNode<E> getNodes(int position) {
        LinkedNode<E> prevNode = this.getNode(position - 1);
        return new pairNode<>(prevNode, prevNode.getNext());
    }

    /**
     * Removes and returns the element at the first position in the list.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (direct access through head)
     *
     * @return element removed from the first position of the list
     * @throws NoSuchElementException if size() == 0
     */
    public E removeFirst() {
        if (isEmpty())
            throw new NoSuchElementException();
        return super.removeFirstNode();
    }

    /**
     * Removes and returns the element at the last position in the list.
     *
     * Time Complexity:
     * Best Case: O(1) (the list has a single element, or the list is empty)
     * Worst Case: O(N) (a singly linked list has to traverse the list to find the node
     * before the tail; DoublyLinkedList reaches it in O(1) through the tail)
     *
     * @return element removed from the last position of the list
     * @throws NoSuchElementException if size() == 0
     */
    public E removeLast() {
        if (isEmpty())
            throw new NoSuchElementException();
        if (size() == 1)
            return removeFirst();
        pairNode<E> pair = this.getNodes(size() - 1);
        return super.removeLastNode(pair);
    }

    /**
     * Removes and returns the element at the specified position in the list.
     * Range of valid positions: 0, ..., size()-1.
     * If the specified position is 0, remove corresponds to removeFirst.
     * If the specified position is size()-1, remove corresponds to removeLast.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 0, or the position is invalid)
     * Worst Case: O(N) (position is in the middle or at the end of a singly linked list,
     * requiring traversal of the list)
     *
     * @param position position of the element to be removed
     * @return element removed at position
     * @throws InvalidPositionException if position is not valid in the list
     */
    @Override
    public E remove(int position) {
        if (position < 0 || position >= currentSize)
            throw new InvalidPositionException();
        if (position == 0)
            return removeFirst();
        if (position == currentSize - 1)
            return removeLast();
        return removeMiddle(position);
    }

    /**
     * Removes and returns the element at a middle position of the list.
     * Pre-condition: 0 < position < size() - 1.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 1, so the previous node is the head)
     * Worst Case: O(N) (position is close to the tail, requiring traversal of almost
     * the entire list)
     *
     * @param position position of the element to be removed
     * @return element removed from the given position
     */
    E removeMiddle(int position) {
        return removeMiddleNode(position).node().getElement();
    }

    /**
     * Unlinks the node at the given position from the list and returns it together
     * with its previous node.
     * Pre-condition: 0 < position < size() - 1.
     *
     * Time Complexity:
     * Best Case: O(1) (position is 1, so the previous node is the head)
     * Worst Case: O(N) (position is close to the tail, requiring traversal of almost
     * the entire list)
     *
     * @param position position of the node to be removed
     * @return pair (previous, removed node)
     */
    pairNode<E> removeMiddleNode(int position) {
        pairNode<E> pair = getNodes(position);
        super.removeMiddleNode(pair);
        return pair;
    }

    /**
     * Adds an element at the end of the list. Used when rebuilding the list during
     * deserialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (delegates to addLast)
     *
     * @param element element to be added
     */
    void addElem(E element) {
        addLast(element);
    }
}