package dataStructures;

import java.io.Serializable;

/**
 * Comparator interface defining a total ordering function over a collection of objects.
 *
 * Space Complexity: O(1) (stateless interface contract; implementations typically require
 * no auxiliary data storage).
 *
 * @author AED Team
 * @version 1.0
 * @param <E> Generic Element
 */
public interface Comparator<E> extends Serializable {

    /**
     * Compares its two arguments for order.
     * Returns a negative integer, zero, or a positive integer as the first argument
     * is less than, equal to, or greater than the second.
     * Must ensure that:
     * - signum(compare(x, y)) == -signum(compare(y, x)) for all x and y.
     * - relation is transitive: ((compare(x, y) > 0) && (compare(y, z) > 0)) implies compare(x, z) > 0.
     * - compare(x, y) == 0 implies that signum(compare(x, z)) == signum(compare(y, z)) for all z.
     *
     * Time Complexity:
     * Best Case: O(1) (dependent on the concrete implementation and element type).
     * Worst Case: O(1) (assuming constant-time element comparison; dependent on implementation).
     *
     * @param x the first element to be compared.
     * @param y the second element to be compared.
     * @return a negative integer, zero, or a positive integer as the first argument
     *         is less than, equal to, or greater than the second.
     */
    int compare(E x, E y);
}