package dataStructures;
/**
 * AVL Tree Node: a binary tree node that also stores the height of the subtree rooted at it.
 *
 * Spatial Complexity:
 * O(1) per node: the element, the links to the parent and to the two children, and one int.
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> {
    int height;

    /**
     * Creates a node with no parent and no children.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem element stored in the node
     */
    public AVLNode(E elem) {
        super(elem);
        height=0;
    }

    /**
     * Creates a leaf node with the given parent.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem element stored in the node
     * @param parent parent of the new node
     */
    public AVLNode(E elem, AVLNode<E> parent) {
        super(elem, parent, null, null);
        height = 0;
    }

    /**
     * Creates a node with the given parent and children and computes its height.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param elem element stored in the node
     * @param parent parent of the new node
     * @param left left child
     * @param right right child
     */
    public AVLNode(E elem, AVLNode<E> parent, AVLNode<E> left, AVLNode<E> right) {
        super(elem, parent, left, right);
        height = 0;
        setHeight();
    }
    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the stored height of the subtree rooted at this node
     */
    @Override
    int getHeight() {
        return height;
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param node a node, possibly null
     * @return the height of the node, or -1 if it is null
     */
    static int height(AVLNode<?> node) {
        return node == null ? -1 : node.height;
    }

    /**
     * Recomputes the height from the children (which must be up to date):
     * height = 1 + max(height(left), height(right)).
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    void setHeight() {
        height = 1 + Math.max(height(left()), height(right()));
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return height(left) - height(right)
     */
    int balanceFactor() {
        return height(left()) - height(right());
    }


    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     * @return the left child as an <code>AVLNode</code>, or null.
     */
    AVLNode<E> left() {
        return (AVLNode<E>) getLeftChild();
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     * @return the right child as an <code>AVLNode</code>, or null.
     */
    AVLNode<E> right() {
        return (AVLNode<E>) getRightChild();
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the parent as an <code>AVLNode</code>, or null for the root.
     */
    AVLNode<E> parent() {
        return (AVLNode<E>) getParent();
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return true iff this node is the left child of its parent
     * @pre: the node has a parent
     */
    boolean isLeftChild() {
        return parent().getLeftChild() == this;
    }

}
