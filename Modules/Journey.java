package Modules;

import java.io.Serializable;

/**
 *Immutable record of data relating to a scheduled journey. Identified by an
 *<code>id</code>, it holds information on the insertion order position
 *and an ordered list of <code> journeyStops</code>.
 *
 * Spatial Complexity:
 * O(S) S being the size of the array of stops
 * @param id Unique identifier for the journey.
 * @param position  Insertion order counter. Used to determine insertion order when there are
 *                 duplicates.
 * @param stops Ordered list of stops for this journey along the line.
 */
public record Journey(String id, long position, JourneyStop[] stops) implements Serializable {
    public static final long serialVersionUID = 1L;

    /**
     * Compares this journey to another object for equality based on case-insensitive
     * journey identifiers.
     *
     * Time Complexity:
     * Best Case: O(1)  if comparing to the same reference, different types or different lengths of ID.
     * Worst Case: O(N) where N is the length of the <code>id</code> string.
     *
     * @param other The object to compare with this journey.
     * @return <code>true</code> if <code>other</code> is a <code>Journey</code> with the same
     *         identifier (case-insensitive),<code>else</code> <code>false</code> .
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Journey journey)) {
            return false;
        }
        if (id == null) {
            return journey.id == null;
        }
        return id.equalsIgnoreCase(journey.id);
    }

    /**
     * Computes a hash code for this journey that is consistent with <code>equals</code>,
     *The hashcode uses the lowercase version of the journey id.
     *
     * Time Complexity:
     * Best case: O(1) if <code>id</code> is <code>null</code>.
     * Worst case: O(N) where N is the length of the <code>id</code> string.
     *
     * @return the hash code value for this journey.
     */
    @Override
    public int hashCode() {
        if (id == null) {
            return 0;
        }
        return id.toLowerCase().hashCode();
    }

    /**
     *Performs a binary search to find a stop at the given station line index.
     *This works because we know that the stops list will always be in order of increasing
     *  <code>lineIdx.</code>
     *
     * Time Complexity:
     * Best Case: O(1) when the target station is located at the middle index in the first iteration    .
     * Worst Case: O(log N) where N is the number of stops in the journey.
     *
     * @param lineIdx the index of the station.
     * @return the index of the stop in the <code>stops</code> array.Returns <code>-1</code> if no
     * stop can be found.
     */
    public int indexOfStop(int lineIdx) {
        int lo = 0;
        int hi = stops.length - 1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int currentIdx = stops[mid].lineIdx();

            if (currentIdx == lineIdx) {
                return mid;
            }
            if (currentIdx < lineIdx) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Returns the <code>JourneyStop</code> at the given index in the journeys stops array.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param idx the index in the <code>stops</code> array.
     * @return the <code>JourneyStop</code> at index <code>idx</code>.
     */
    public JourneyStop getStopAt(int idx) {
        return stops[idx];
    }

    /**
     * Finds the <code>JourneyStop</code> with the given station name
     * (case-insensitive).
     *
     * Time Complexity:
     * Best case: O(1) if the first stop in the array matches <code>stationName</code> parameter.
     * Worst case: O(N) where N is the total number of stops in the journey (linear scan).
     *
     * @param stationName The name of the station we are searching for.
     * @return the matching <code>JourneyStop</code>, or <code>null</code> if there is no
     * journey does not stop there.
     */
    public JourneyStop getStop(String stationName) {
        for (JourneyStop stop : stops) {
            if (stop.station().equalsIgnoreCase(stationName)) {
                return stop;
            }
        }
        return null;
    }

    /**
     * Calculates the number of stops between <code>origin</code> and
     * <code>destination</code> along this journey.
     *
     * Time Complexity:
     * Best Case: O(1) where <code>origin</code> is the first stop and <code>destination</code>
     * is the second stop.
     * Worst Case: O(N) where N is the number of stops in the journey.
     *
     * @param origin      the name of the origin station.
     * @param destination the name of the destination station.
     * @return the positive difference between the destination's stop index and origin's stop index.
     *<code>-1</code> if the station(s) are not found in order.
     */
    public int stopsBetween(String origin, String destination) {
        int iOrig = -1;
        for (int i = 0; i < stops.length; i++) {
            if (stops[i].station().equalsIgnoreCase(origin)) {
                iOrig = i;
            } else if (iOrig >= 0 && stops[i].station().equalsIgnoreCase(destination)) {
                return i - iOrig;
            }
        }
        return -1;
    }
}