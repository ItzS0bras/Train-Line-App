package dataStructures;
import java.io.Serial;
import java.io.Serializable;

/**
 * Singly List Node Implementation.
 *
 * Space Complexity: O(1) per node instance (stores only a reference to the element and a reference to the next node).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
class SinglyListNode<E>  implements LinkedNode<E> {

    /**
     * Element stored in the node.
     */
    private E element;

    /**
     * (Pointer to) the next node.
     */
    private LinkedNode<E> next;

    /**
     * Constructs a SinglyListNode with the specified element and next node reference.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param theElement The element to be contained in the node
     * @param theNext    the next node
     */
    public SinglyListNode(E theElement, SinglyListNode<E> theNext) {
        element = theElement;
        next = theNext;
    }

    /**
     * Constructs a SinglyListNode with the specified element and a null next node reference.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param theElement to be contained in the node
     */
    public SinglyListNode(E theElement) {
        this(theElement, null);
    }

    /**
     * Returns the element stored in the node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the element contained in the node
     */
    public E getElement() {
        return element;
    }

    /**
     * Returns the next node in the linked structure.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the next node
     */
    public LinkedNode<E> getNext() {
        return next;
    }

    /**
     * Replaces the element stored in the node with a new element.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param newElement New element to replace the current element
     */
    public void setElement(E newElement) {
        element = newElement;
    }

    /**
     * Updates the pointer to the next node in the linked structure.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param newNext node to replace the next node
     */
    public void setNext(LinkedNode<E> newNext) {
        next = newNext;
    }
}