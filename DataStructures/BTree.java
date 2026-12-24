package dataStructures;
import java.io.Serial;

/**
 * Abstract base class representing a linked Binary Tree structure
 *
 * Space Complexity:O(N) where N is the number of nodes stored in the tree
 * (inherited from <code>LinkedTree</code>, storing one <code>BTNode</code> per element)
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
abstract class BTree<E> extends LinkedTree<E> {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * Constructs an empty binary tree.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public BTree() {

        super();
    }

    /**
     * Returns the height of the binary tree (where an empty tree has height -1
     * and a single-node tree has height 0)
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or consists solely of a root leaf node
     *
     * Worst Case: O(N) where N is the number of nodes in the tree (delegates to
     * <code>BTNode.getHeight()</code>, visiting every node once)
     *
     * @return the height of the tree ,or <code>-1</code> if the tree is empty.
     */
    public int getHeight() {
        if (isEmpty())
            return -1;

        return (( BTNode<E> ) root).getHeight();
    }

    /**
     * Returns the node more in left the binary  tree
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the root has no left child.
     * Worst Case: O(N) where N is the number of nodes in a tree leaning to left
     *
     * @return the leftmost <code>BTNode</code> in the tree or <code>null</code> if empty
     */
    BTNode<E> furtherLeftElement() {
        if (isEmpty()) {
            return null;
        }

        return ((BTNode<E>) root).furtherLeftElement();
    }

    /**
     * Returns the node more to the right in the binary tree
     * Time Complexity
     * Best Case: O(1) when the tree is empty or the root has no right child
     *
     * Worst Case:O(N) where N, is the number of nodes in a right-skewed tree
     *
     * @return the rightmost <code>BTNode</code> in the tree or <code>null</code> if empty
     */
    BTNode<E> furtherRightElement() {

        if ((isEmpty())) {

            return null;

        }

        return ((BTNode<E>) root).furtherRightElement();
    }
}