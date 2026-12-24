package Modules;

import java.io.Serializable;

/**
 * Immutable data carrier representing a single scheduled stop within a journey,
 * storing the station name, its index on the line, and the arrival/departure times
 * in minutes since midnight.
 *
 * Time Complexity (automatically generated canonical constructor, accessors,
 * <code>equals</code>, <code>hashCode</code>, and <code>toString</code>):
 * Best Case: O(1)
 * Worst Case: O(1)
 *
 * Spatial Complexity:
 * O(1)
 *
 * @param station   the name of the station where the stop occurs.
 * @param lineIdx   the index of the station along the transportation line.
 * @param arrival   the arrival time at this station in minutes since midnight (or <code>-1</code> for the origin stop).
 * @param departure the departure time from this station in minutes since midnight (or <code>-1</code> for the final stop).
 */
public record JourneyStop(String station, int lineIdx, int arrival, int departure) implements Serializable {
    public static final long serialVersionUID = 1L;
}