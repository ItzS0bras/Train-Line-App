package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * In-order Binary Tree iterator that traverses elements in sorted ascending order
 * using parent pointers without requiring an auxiliary stack.
 *
 * Space Complexity: O(1) (maintains only two node references, root and next, regardless of tree size).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class InOrderIterator<E> implements Iterator<E> {

    /**
     * Node with the current element.
     */
    private BTNode<E> next;

    /**
     * Root Node.
     */
    private final BTNode<E> root;

    /**
     * Constructs a new in-order iterator starting at the leftmost node of the tree
     * rooted at the given node.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the root has no left child.
     * Worst Case: O(N) where N is the number of nodes in a left-skewed tree (O(log N) if balanced).
     *
     * @param root the root node of the binary tree to traverse.
     */
    public InOrderIterator(BTNode<E> root) {
        this.root = root;
        rewind();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true iff the iteration has more elements
     */
    @Override
    public boolean hasNext() {
        return next != null;
    }

    /**
     * Returns the next element in the iteration and advances the cursor to its
     * in-order successor.
     *
     * Time Complexity:
     * Best Case: O(1) when the current node is a left child with no right subtree.
     * Worst Case: O(N) where N is the number of nodes in an unbalanced tree (O(log N) if balanced;
     * O(1) amortized per step across a full traversal).
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException if call is made without verifying pre-condition
     */
    @Override
    public E next() {
        if (!hasNext())
            throw new NoSuchElementException();
        E elem = next.getElement();
        advance();
        return elem;
    }

    /**
     * Advances the current node pointer to its in-order successor in the binary tree.
     *
     * Time Complexity:
     * Best Case: O(1) when the current node is a left child with no right subtree.
     * Worst Case: O(N) where N is the number of nodes in an unbalanced tree (O(log N) if balanced).
     */
    private void advance() {
        if (next.getRightChild() != null) {
            // Successor is the leftmost descendant in the right subtree
            next = ((BTNode<E>) next.getRightChild()).furtherLeftElement();
        } else {
            // Ascend parent links until finding the first ancestor reached from its left child
            BTNode<E> child = next;
            BTNode<E> parent = (BTNode<E>) child.getParent();
            while (parent != null && parent.getRightChild() == child) {
                child = parent;
                parent = (BTNode<E>) parent.getParent();
            }
            next = parent;
        }
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the root has no left child.
     * Worst Case: O(N) where N is the number of nodes in a left-skewed tree (O(log N) if balanced).
     */
    public void rewind() {
        if (root == null)
            next = null;
        else
            next = root.furtherLeftElement();
    }
}