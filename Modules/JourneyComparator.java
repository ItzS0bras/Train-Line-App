package Modules;

import dataStructures.Comparator;
/**
 * Compares journey candidates according to the assignment's tie-breaking rules.
 *
 * Spatial Complexity:
 * O(1), because the comparator stores no instance data.
 */
public class JourneyComparator implements Comparator<Candidate> {

    /**
     * Compares two <code>Candidate</code> journeys to determine their relative priority.
     *
     * Time Complexity:
     * Best Case: O(1) (when the two candidates differ in their number of stops).
     * Worst Case: O(1) (at most four primitive integer/long comparisons).
     *
     * Spatial Complexity:
     * O(1)
     *
     * @param c1 the first <code>Candidate</code> to compare.
     * @param c2 the second <code>Candidate</code> to compare.
     * @return a negative integer, zero, or a positive integer as <code>c1</code> is better than,
     *         equal to, or worse than <code>c2</code>.
     */
    @Override
    public int compare(Candidate c1, Candidate c2) {
        if (c1.stops() != c2.stops())
            return Integer.compare(c1.stops(), c2.stops());
        if (c1.arrival() != c2.arrival())
            return Integer.compare(c1.arrival(), c2.arrival());
        if (c1.departure() != c2.departure())
            return Integer.compare(c1.departure(), c2.departure());

        return Long.compare(c1.journey().position(), c2.journey().position());
    }
}