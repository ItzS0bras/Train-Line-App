package dataStructures;

import dataStructures.exceptions.EmptyQueueException;

/**
 * Queue implementation backed by a SinglyLinkedList.
 *
 * Space Complexity: O(N) where N is the number of elements stored in the queue
 * (each element occupies one linked list node).
 *
 * @param <E> Generic Element
 */
public class QueueInList<E> implements Queue<E> {

    // Memory of the queue: a list.
    private final List<E> list;

    /**
     * Constructs an empty queue backed by a SinglyLinkedList.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public QueueInList() {
        list = new SinglyLinkedList<>();
    }

    /**
     * Returns true iff the queue contains no elements.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true if the queue is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return number of elements in the queue
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Inserts the specified element at the rear of the queue.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1) (SinglyLinkedList maintains a tail pointer for constant-time addLast)
     *
     * @param element the element to be added to the queue
     */
    @Override
    public void enqueue(E element) {
        list.addLast(element);
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the element at the front of the queue
     * @throws EmptyQueueException if the queue is empty
     */
    @Override
    public E peek() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return list.getFirst();
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the element removed from the front of the queue
     * @throws EmptyQueueException if the queue is empty
     */
    @Override
    public E dequeue() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return list.removeFirst();
    }
}