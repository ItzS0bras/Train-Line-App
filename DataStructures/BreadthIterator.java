package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Breadth-First Search (Level-order) iterator for binary trees.
 *
 * Space Complexity: O(W) = O(N) where W is the max width of the tree and N is
 * the total number of nodes.The auxiliary queue contains at maximum one full level at a time).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
class BreadthIterator<E> implements Iterator<E>{
    private BTNode<E> root;

    private Queue<BTNode<E>> queue;

    /**
     * Constructs a new breadth-first iterator starting from the specified root node.
     *
     * Time Complexity
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param root the root node of the binary tree to be traverse.
     */
    public BreadthIterator(BTNode<E> root) {
        this.root = root;
        rewind();
    }

    /**
     * Checks if there are any more unvisited nodes
     *
     * Time Complexity:
     * Best Case:O(1)
     * Worst Case:O(1)
     *
     * @return <code>true </code> if there are more elements to be traversed,<code>false</code> otherwise.
     */
    @Override
    public boolean hasNext() {
        return !queue.isEmpty();
    }

    /**
     * Returns the next level order successor and adds left and right child to queue if they aren't
     * null.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the next element in the iteration.
     * @throws NoSuchElementException is thrown when there are no more elements to visit
     */
    @Override
    public E next() throws NoSuchElementException{
        if (!hasNext())
            throw new NoSuchElementException();

        BTNode<E> node = queue.dequeue();

        if (node.getLeftChild() != null) {
            queue.enqueue((BTNode<E>) node.getLeftChild());
        }
        if (node.getRightChild() != null) {
            queue.enqueue((BTNode<E>) node.getRightChild());
        }
        return node.getElement( );

    }

    /**
     * Reset the iterator back to the root node of the binary tree.
     *
     * Time Complexity:
     * Best Case: O(1)
     *
     * Worst Case: O(1)
     */
    @Override
    public void rewind() {
        queue = new QueueInList<>();

        if (root != null)
            queue.enqueue(root);
    }
}