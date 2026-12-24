package dataStructures;

/**
 * Implementation of Singly Linked List.
 *
 * Space Complexity: O(N) where N is the number of elements stored in the list
 * (each element occupies one SinglyListNode).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class SinglyLinkedList<E> extends SequenceLinkedList<E> {

    /**
     * Constructs an empty SinglyLinkedList.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public SinglyLinkedList() {
        super();
    }

    /**
     * Inserts the specified element at the first position in the list.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param element to be inserted
     */
    @Override
    public void addFirst(E element) {
        addFirstNode(new SinglyListNode<>(element));
    }

    /**
     * Inserts the specified element at the last position in the list.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param element to be inserted
     */
    @Override
    public void addLast(E element) {
        addLastNode(new SinglyListNode<>(element));
    }

    /**
     * Inserts the specified element at the given valid middle position in the list
     * (0 < position < currentSize).
     *
     * Time Complexity:
     * Best Case: O(1) when inserting at position 1.
     * Worst Case: O(N) where N is the number of elements in the list (traverses to position - 1).
     *
     * @param position the index at which the element is to be inserted
     * @param element  the element to be inserted
     */
    void addMiddle(int position, E element) {
        LinkedNode<E> prev = getNode(position - 1);
        LinkedNode<E> newNode = new SinglyListNode<>(element);

        newNode.setNext(prev.getNext());

        prev.setNext(newNode);

        currentSize++;
    }
}