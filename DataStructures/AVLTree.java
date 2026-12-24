package dataStructures;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serial;

/**
 * AVL Tree Sorted Map: a self-balancing binary search tree in which, for every node,
 * the heights of the left and right subtrees differ by at most 1.
 * Because of that, the height of a tree with n entries is always O(log n).
 *
 * Spatial Complexity:
 * O(n), where n is the number of entries stored. Each entry uses one <code>AVLNode</code>
 * (element, parent, two children and a height), i.e. O(1) per entry, plus O(1) for the
 * comparator and the size counter. The operations below use only O(1) extra space.
 *
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLTree<K extends Comparable<K>,V> extends BSTree<K,V> {
    @Serial
    private static final long serialVersionUID = 1L;

    private transient Comparator<K> cmp;

    /**
     * Creates an empty AVL tree that orders the keys by their natural order.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    public AVLTree() {
        super();
        cmp = new DefaultComparator<>();
    }

    /**
     * Creates an empty AVL tree that orders the keys with the given comparator.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param compare comparator used to order the keys
     */
    public AVLTree(Comparator<K> compare) {
        super(compare);
        cmp = compare;
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return the root of the tree viewed as an <code>AVLNode</code>, or null if the tree is empty
     */
    private AVLNode<Entry<K,V>> rootNode() {
        return (AVLNode<Entry<K,V>>) root;
    }

    /**
     * Searches the node that holds the given key, going down from the root.
     *
     * Time Complexity:
     * Best Case: O(1) when the tree is empty or the key is at the root.
     * Worst Case: O(log n), the height of the tree, where n is the number of entries.
     *
     * @param key key to search
     * @return the node with that key, or null if there is none
     */
    private AVLNode<Entry<K,V>> getAVLNode(K key) {
        AVLNode<Entry<K,V>> node = rootNode();
        while (node != null) {
            int c = cmp.compare(key, node.getElement().key());
            if (c == 0) return node;
            node = c < 0 ? node.left() : node.right();
        }
        return null;
    }

    /**
     * Replaces the child "oldChild" of "parent" by "newChild"
     * (parent == null means oldChild was the root).
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    private void replaceChild(AVLNode<Entry<K,V>> parent,
                              AVLNode<Entry<K,V>> oldChild,
                              AVLNode<Entry<K,V>> newChild) {
        if (parent == null)
            root = newChild;
        else if (parent.getLeftChild() == oldChild)
            parent.setLeftChild(newChild);
        else
            parent.setRightChild(newChild);
    }

    /**
     * Sets "child" as the left child of "parent" (both links), child may be null.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    private void linkLeft(AVLNode<Entry<K,V>> parent, AVLNode<Entry<K,V>> child) {
        parent.setLeftChild(child);
        if (child != null) child.setParent(parent);
    }

    /**
     * Sets "child" as the right child of "parent" (both links), child may be null.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    private void linkRight(AVLNode<Entry<K,V>> parent, AVLNode<Entry<K,V>> child) {
        parent.setRightChild(child);
        if (child != null) child.setParent(parent);
    }

    /**
     * Performs a tri-node restructuring (a single or double rotation).
     * x is a child of y, and y is a child of z (the unbalanced node).
     * Assumes the nodes are in one of following configurations:
     * <pre>
     *           z=c      z=c         z=a        z=a
     *           / \      / \         / \        / \
     *         y=b t4   y=a t4     t1 y=c      t1 y=b
     *        / \      / \             / \         / \
     *     x=a t3     t1 x=b         x=b t4       t2 x=c
     *    / \           / \        / \               / \
     *   t1 t2         t2 t3      t2 t3              t3 t4
     * </pre>
     * The heights of the nodes involved are updated.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1), only a constant number of links and heights are changed.
     *
     * @param x the grandchild of the unbalanced node z
     * @return the new root (b) of the restructured subtree
     */
    private AVLNode<Entry<K,V>> restructure(AVLNode<Entry<K,V>> x) {
        AVLNode<Entry<K,V>> y = x.parent();
        AVLNode<Entry<K,V>> z = y.parent();
        AVLNode<Entry<K,V>> a, b, c, t1, t2, t3, t4;

        if (y.isLeftChild()) {
            if (x.isLeftChild()) {
                a = x; b = y; c = z;
                t1 = x.left(); t2 = x.right(); t3 = y.right(); t4 = z.right();
            } else {
                a = y; b = x; c = z;
                t1 = y.left(); t2 = x.left(); t3 = x.right(); t4 = z.right();
            }
        } else {
            if (!x.isLeftChild()) {
                a = z; b = y; c = x;
                t1 = z.left(); t2 = y.left(); t3 = x.left(); t4 = x.right();
            } else {
                a = z; b = x; c = y;
                t1 = z.left(); t2 = x.left(); t3 = x.right(); t4 = y.right();
            }
        }


        AVLNode<Entry<K,V>> zParent = z.parent();
        replaceChild(zParent, z, b);
        b.setParent(zParent);

        linkLeft(a, t1);
        linkRight(a, t2);
        linkLeft(c, t3);
        linkRight(c, t4);
        linkLeft(b, a);
        linkRight(b, c);

        a.setHeight();
        c.setHeight();
        b.setHeight();
        return b;
    }

    /**
     * Goes up from "actual" to the root, updating heights and restructuring
     * every unbalanced node. Stops when the height of a node does not change.
     *
     * Time Complexity:
     * Best Case: O(1) when the height of the first node does not change.
     * Worst Case: O(log n), one step per level of the tree, each step being O(1).
     *
     * @param actual the first node to check, usually the parent of the inserted/removed node
     */
    private void rebalance(AVLNode<Entry<K,V>> actual) {
        while (actual != null) {
            int oldHeight = actual.getHeight();
            actual.setHeight();

            if (Math.abs(actual.balanceFactor()) > 1) {

                AVLNode<Entry<K,V>> y = AVLNode.height(actual.left()) > AVLNode.height(actual.right())
                        ? actual.left() : actual.right();
                AVLNode<Entry<K,V>> x;
                if (AVLNode.height(y.left()) > AVLNode.height(y.right()))
                    x = y.left();
                else if (AVLNode.height(y.left()) < AVLNode.height(y.right()))
                    x = y.right();
                else
                    x = y.isLeftChild() ? y.left() : y.right();
                actual = restructure(x);
            }

            if (actual.getHeight() == oldHeight)
                break;
            actual = actual.parent();
        }
    }

    /**
     * If exists an entry with this Key, update the node with new element
     * and return the old value of the entry
     * otherwise, insert the newNode, "rebalance" from the insertion position
     * and return value
     *
     * Time Complexity:
     * Best Case: O(1) when the key is at the root (its value is simply replaced) or the tree is empty.
     * Worst Case: O(log n), going down to a leaf plus rebalancing up to the root.
     *
     * @param key key of the entry
     * @param value value of the entry
     * @return the old value if the key existed, or null otherwise
     */
    public V put(K key, V value) {
        AVLNode<Entry<K,V>> parent = null;
        AVLNode<Entry<K,V>> node = rootNode();
        int c = 0;
        while (node != null) {
            c = cmp.compare(key, node.getElement().key());
            if (c == 0) {
                V old = node.getElement().value();
                node.setElement(new Entry<>(key, value));
                return old;
            }
            parent = node;
            node = c < 0 ? node.left() : node.right();
        }
        AVLNode<Entry<K,V>> newNode = new AVLNode<>(new Entry<>(key, value), parent);
        if (parent == null)
            root = newNode;
        else if (c < 0)
            parent.setLeftChild(newNode);
        else
            parent.setRightChild(newNode);
        currentSize++;

        rebalance(parent);
        invariant();
        return null;
    }

    /**
     * If it does not exist an entry with this Key, return null
     * otherwise, remove the node where is the element with this key,
     * "rebalance" from the removal position and return value
     *
     * Time Complexity:
     * Best Case: O(1) when the key does not exist and the tree is empty, or the key is a
     * leaf/root that needs no rebalancing.
     * Worst Case: O(log n), searching the key, finding its successor and rebalancing up to the root.
     *
     * @param key whose entry is to be removed from the map
     * @return the value of the removed entry, or null if the key does not exist
     */
    @Override
    public V remove(K key) {
        AVLNode<Entry<K,V>> node = getAVLNode(key);
        if (node == null)
            return null;
        V old = node.getElement().value();

        if (node.left() != null && node.right() != null) {
            AVLNode<Entry<K,V>> succ = node.right();
            while (succ.left() != null)
                succ = succ.left();
            node.setElement(succ.getElement());
            node = succ;
        }

        AVLNode<Entry<K,V>> child = node.left() != null ? node.left() : node.right();
        AVLNode<Entry<K,V>> parent = node.parent();
        if (child != null)
            child.setParent(parent);
        replaceChild(parent, node, child);
        currentSize--;

        rebalance(parent);
        invariant();
        return old;
    }

    /**
     * Checks the AVL invariant.
     *
     * Time Complexity:
     * Best Case: O(1) when assertions are disabled.
     * Worst Case: O(n) when assertions are enabled.
     */
    private void invariant(){
        assert isAVL(): "AVL tree";
    }

    /**
     * Time Complexity:
     * Best Case: O(1) when the tree has at most one entry.
     * Worst Case: O(n), every node is visited once.
     *
     * @return true iff the tree is a valid AVL tree
     */
    private boolean isAVL() {
        if (isEmpty() || size()==1)
            return true;
        return isAVL(rootNode(), null, null) != -2;
    }

    /**
     * Checks, for the subtree of "node": (1) left elements are smaller and
     * right elements are greater (keys in ]min,max[); (2) the stored height
     * is correct and the heights of the subtrees differ at most by 1.
     *
     * Time Complexity:
     * Best Case: O(1) when the root is null or the first check fails.
     * Worst Case: O(n), every node is visited once.
     *
     * @param node root of the subtree to check
     * @param min  exclusive lower bound for the keys, or null if none
     * @param max  exclusive upper bound for the keys, or null if none
     * @return the height of the subtree, or -2 if some property fails
     */
    private int isAVL(AVLNode<Entry<K,V>> node, K min, K max) {
        if (node == null)
            return -1;
        K key = node.getElement().key();
        if ((min != null && cmp.compare(key, min) <= 0) ||
                (max != null && cmp.compare(key, max) >= 0))
            return -2;
        int l = isAVL(node.left(), min, key);
        int r = isAVL(node.right(), key, max);
        if (l == -2 || r == -2 || Math.abs(l - r) > 1)
            return -2;
        int h = 1 + Math.max(l, r);
        return h == node.getHeight() ? h : -2;
    }

    /**
     * Time Complexity:
     * Best Case: O(n) because it writes all the entries
     * Worst Case: O(n)
     */
    @Override
    void writeData(ObjectOutputStream oos) throws IOException {
        super.writeData(oos);
        oos.writeObject(cmp);
    }

    /**
     * Time Complexity:
     * Best Case: O(n) because it reads all the entries.
     * Worst Case: O(n)
     */
    @Override
    @SuppressWarnings("unchecked")
    void readData(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        super.readData(ois);
        cmp = (Comparator<K>) ois.readObject();
    }
}