package dataStructures;

import java.io.Serial;
import java.io.Serializable;

/**
 * Binary Tree Node storing an element along with references to its parent,
 * left child, and right child nodes.
 *
 * Space Complexity: O(1) per node instance (stores a fixed number of object references).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
class BTNode<E> implements InfoNode<E>, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    // Element stored in the node.
    private E element;
    // (Pointer to) the father.
    private InfoNode<E> parent;
    // (Pointer to) the left child.
    private InfoNode<E> leftChild;
    // (Pointer to) the right child.
    private InfoNode<E> rightChild;

    /**
     * Constructs a leaf binary tree node with the specified element and null links.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem the element to store in this node.
     */
    BTNode(E elem) {
        this(elem, null, null, null);
    }

    /**
     * Constructs a binary tree node with the specified element and parent reference.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem   the element to store in this node.
     * @param parent the parent node of this node.
     */
    BTNode(E elem, BTNode<E> parent) {
        this(elem, parent, null, null);
    }

    /**
     * Constructs a binary tree node with the specified element, parent, left child,
     * and right child references.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem       the element to store in this node.
     * @param parent     the parent node of this node.
     * @param leftChild  the left child node of this node.
     * @param rightChild the right child node of this node.
     */
    BTNode(E elem, BTNode<E> parent, BTNode<E> leftChild, BTNode<E> rightChild) {
        element = elem;
        this.parent = parent;
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }

    /**
     * Returns the element stored in this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the element stored in this node.
     */
    public E getElement() {
        return element;
    }

    /**
     * Returns the left child of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the left child node, or <code>null</code> if none exists.
     */
    InfoNode<E> getLeftChild() {
        return leftChild;
    }

    /**
     * Returns the right child of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the right child node, or <code>null</code> if none exists.
     */
    InfoNode<E> getRightChild() {
        return rightChild;
    }

    /**
     * Returns the parent of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the parent node, or <code>null</code> if this node is the root.
     */
    InfoNode<E> getParent() {
        return parent;
    }

    /**
     * Updates the element stored in this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem the new element to store in this node.
     */
    public void setElement(E elem) {
        element = elem;
    }

    /**
     * Updates the left child reference of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param node the new left child node.
     */
    void setLeftChild(InfoNode<E> node) {
        leftChild = node;
    }

    /**
     * Updates the right child reference of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param node the new right child node.
     */
    void setRightChild(InfoNode<E> node) {
        rightChild = node;
    }

    /**
     * Updates the parent reference of this node.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param node the new parent node.
     */
    void setParent(InfoNode<E> node) {
        parent = node;
    }

    /**
     * Recursively computes and returns the height of the subtree rooted at this node
     *
     * Time Complexity:
     * Best Case: O(1) when this node is a leaf
     * Worst Case: O(N) where N is the number of nodes in the subtree rooted at this node.
     *
     * @return the height of the subtree rooted at this node.
     */
    int getHeight() {
        int leftHeight;
        int rightHeight;

        if (leftChild == null) {
            leftHeight = -1;
        } else {
            leftHeight = ((BTNode<E>) leftChild).getHeight();
        }

        if (rightChild == null) {
            rightHeight = -1;
        } else {
            rightHeight = ((BTNode<E>) rightChild).getHeight();
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }

    /**
     * Returns the leftmost descendant node in the subtree rooted at this node.
     *
     * Time Complexity:
     * Best Case: O(1) when this node has no left child.
     * Worst Case: O(N) where N is the number of nodes in a left-skewed subtree
     *
     * @return the leftmost <code>BTNode</code> in this subtree.
     */
    BTNode<E> furtherLeftElement() {
        BTNode<E> current = this;
        while (current.getLeftChild() != null) {
            current = (BTNode<E>) current.getLeftChild();
        }
        return current;
    }

    /**
     * Returns the rightmost descendant node in the subtree rooted at this node.
     *
     * Time Complexity:
     * Best Case: O(1) when this node has no right child.
     * Worst Case: O(N) where N is the number of nodes in a right-skewed subtree
     *
     * @return the rightmost <code>BTNode</code> in this subtree.
     */
    BTNode<E> furtherRightElement() {
        BTNode<E> current = this;
        while (current.getRightChild() != null) {
            current = (BTNode<E>) current.getRightChild();
        }
        return current;
    }
}