package Modules;

/**
 * Immutable data holder containing a possible Journey object with its metrics calculated
 * (number of intermediate stops, arrival time, and
 * departure time)
 *
 * O(1) extra space. Each instance stores one reference to Journey object and 3
 * primitive values (int).
 *
 * Time Complexity (for automatically generated constructor, getters,
 * equals, hashCode, and toString):
 * Best Case: O(1)
 * Worst Case: O(1)
 *
 *
 * @param journey   The candidate Journey being assessed.
 * @param stops     The number of stop between origin and destination.
 * @param arrival   The time the journey arrives at the destination expressed in minutes
 *                  after midnight.
 * @param departure The time the journey departs from the origin expressed in minutes after midnight.
 */
public record Candidate(Journey journey, int stops, int arrival, int departure) {}