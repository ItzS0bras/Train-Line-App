package dataStructures;

/**
 * Set implementation backed by a LinkedList, ensuring all elements are distinct.
 *
 * Space Complexity: O(N) where N is the number of elements stored in the set
 * (each element occupies one linked list node).
 *
 * @param <E> Generic Element
 */
public class SetLinkedList<E> extends LinkedList<E> implements Set<E> {

    public SetLinkedList(){
        super();
    }

    /**
     * Constructs an empty SetLinkedList.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    @Override
    void addElem(E element) {
        addLastNode(new SinglyListNode<>(element));
    }

    /**
     * Appends an element directly to the end of the list during deserialization.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param element the element to append
     */
    @Override
    public E get(E element) {
        pairNode<E> pair = nodeOf(element);
        if(pair == null) return null;
        return pair.node().getElement();
        
    }

    /**
     * If there is an element in the set equals to a specified element,
     * returns the element; otherwise, returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when the set is empty or the matching element is at the head.
     * Worst Case: O(N) where N is the number of elements in the set.
     *
     * @param element the element to search for
     * @return an element in the set equals to a specified element, or null otherwise
     */
    @Override
    public boolean contains(E element) {
        if (isEmpty())
            return false;
        return get(element)!=null;
    }

    /**
     * Inserts the element,
     * if there is not an element in the set equals to the specified element and returns true,
     * otherwise returns false.
     *
     * Time Complexity:
     * Best Case: O(1) when the set is empty or the duplicate element is at the head.
     * Worst Case: O(N) where N is the number of elements in the set (O(N^2) when assertions are enabled due to invariant check).
     *
     * @param element to be added
     * @return true if insert the element, otherwise false
     */
    public boolean put(E element){
        if(nodeOf(element) != null)
            return false;
        addLastNode(new SinglyListNode<>(element));
        invariant();
        return true;
    }

    /**
     * If there is an element in the set equals to the specified element,
     * replaces the element and returns the old element;
     * otherwise returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when the set is empty or the matching element is at the head.
     * Worst Case: O(N) where N is the number of elements in the set.
     *
     * @param element to be added
     * @return old element, otherwise null
     */
    @Override
    public E replace(E element) {
        pairNode<E> pair = nodeOf(element);
        if(pair == null) return null;
        E old = pair.node().getElement();
        pair.node().setElement(element);
        return old;
    }

    /**
     * If there is an element in the set equals to the specified element,
     * removes it from the set and returns the element;
     * otherwise, returns null.
     *
     * Time Complexity:
     * Best Case: O(1) when the set is empty or the matching element is at the head.
     * Worst Case: O(N) where N is the number of elements in the set (O(N^2) when assertions are enabled due to invariant check).
     *
     * @param element to be removed
     * @return element removed,
     *         or null if the set does not contain an equal element
     */
    @Override
    public E remove(E element) {
        pairNode<E> pair = nodeOf(element);
        if(pair == null) return null;
        E old = pair.node().getElement();
        if(pair.prev() == null)
            removeFirstNode();
        else if(pair.node() == tail){
            removeLastNode(pair);
        }
        else{
            removeMiddleNode(pair);
        }
        invariant();
        return old;
    }

    /**
     * Asserts that the set invariant holds (all elements are distinct).
     *
     * Time Complexity:
     * Best Case: O(1) when assertions are disabled or a duplicate is found immediately.
     * Worst Case: O(N^2) where N is the number of elements in the set (when assertions are enabled).
     */
    
    private void invariant(){
        assert allDif();
    }

    /**
     * Verifies pairwise that no two nodes in the linked list store equal elements.
     *
     * Time Complexity:
     * Best Case: O(1) when the list has fewer than 2 elements or the first two elements are equal.
     * Worst Case: O(N^2) where N is the number of elements in the set.
     *
     * @return true if all elements in the set are distinct, false otherwise
     */
    private boolean allDif() {
        for (LinkedNode<E> lN1 = head; lN1 != null; lN1 = lN1.getNext())
            for (LinkedNode<E> lN2 = lN1.getNext(); lN2 != null; lN2 = lN2.getNext())
                if(lN1.getElement().equals(lN2.getElement()))
                    return false;
        return true;
    }
}
