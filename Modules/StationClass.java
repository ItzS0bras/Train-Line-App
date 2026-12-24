package Modules;

import dataStructures.*;
import java.io.*;

/**
 * Represents a station and indexes the journeys that depart from it.
 *
 * Spatial Complexity:
 * O(T + K + L), where T is the number of distinct departure times indexed at
 * this station, K is the total number of journey departures stored in its lists,
 * and L is the length of the station name. The AVL tree stores one entry per
 * distinct departure time, while the linked lists store the corresponding
 * journeys.
 */
public class StationClass implements Station, Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int lineIndex;
    private transient SortedMap<Integer, List<Journey>> journeysStoppingByTime;
    private transient List<Journey> journeyStoppingHere;

    /**
     * Constructs a new <code>StationClass</code> with the specified station name
     * and position index along the line.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     *
     *
     * @param name the name of the station.
     * @param lineIndex the sequential index of the station on the line.
     */
    public StationClass(String name, int lineIndex) {
        this.name = name;
        this.lineIndex = lineIndex;
        this.journeysStoppingByTime = new AVLTree<>();
        this.journeyStoppingHere = new SinglyLinkedList<>();
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    @Override
    public int getLineIdx() {
        return lineIndex;
    }

    /**
     * Time Complexity:
     * Best Case: O(1) when the BST is empty or the root matches <code>time</code>, and the
     * journey is appended to the end of the list.
     * Worst Case: O(T + D) where T is the number of distinct departure times in the BST
     * and D is the number of journeys departing at that exact minute.
     *
     */
    @Override
    public void addDeparture(int time, Journey journey) {
        List<Journey> stopsByTime = journeysStoppingByTime.get(time);

        if (stopsByTime == null) {
            stopsByTime = new SinglyLinkedList<>();
            journeysStoppingByTime.put(time, stopsByTime);
        }
        stopsByTime.addLast(journey);
        journeyStoppingHere.addLast(journey);

    }

    /**
     * Time Complexity:
     * Best Case: O(1) when the BST is empty or the root does not contain <code>time</code>.
     * Worst Case: O(T + D) where T is the number of distinct departure times in the BST
     * and D is the number of journeys departing at that exact minute.
     */
    @Override
    public void removeDeparture(int time, Journey journey) {
        List<Journey> list = journeysStoppingByTime.get(time);
        if (list == null) {
            return;
        }
        int idx = list.indexOf(journey);
        if (idx >= 0) {
            list.remove(idx);
        }
        if (list.isEmpty()) {
            journeysStoppingByTime.remove(time);
        }

        int idxOfJourney = journeyStoppingHere.indexOf(journey);
        if(idxOfJourney >= 0){
            journeyStoppingHere.remove(idxOfJourney);
        }
    }

    /**
     * Time Complexity:
     * Best Case: O(1) if the requested <code>time</code> is at the root.
     * Worst Case: O(T) where T is the number of distinct departure times in the BST
     * (O(log T) on average).
     */
    @Override
    public List<Journey> getDeparturesAt(int time) {
        return journeysStoppingByTime.get(time);
    }

    /**
     * Time Complexity:
     * Best Case and Worst Case: O(1).
     */
    public Iterator<Journey> getDepartingJourneys() {
        return journeyStoppingHere.iterator();
    }


    /**
     * Compares this station to another object for equality based on case-insensitive station names.
     *
     * Time Complexity:
     * Best Case: O(1) when comparing the same reference, different types, or strings of differing lengths.
     * Worst Case: O(L) where L is the length of the station name string.
     *
     * @param other the object to compare with this station.
     * @return <code>true</code> if <code>other</code> is a <code>Station</code> with the same name
     *         (ignoring case), <code>false</code> otherwise.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Station station)) {
            return false;
        }
        if (name == null) {
            return station.getName() == null;
        }
        return name.equalsIgnoreCase(station.getName());
    }

    /**
     * Computes a hash code for this station consistent with <code>equals</code>,
     * derived from the lowercase station name.
     *
     * Time Complexity:
     * Best Case: O(1) if <code>name</code> is <code>null</code>.
     * Worst Case: O(N) where N is the length of the station name string.
     *
     * @return the hash code value for this station.
     */
    @Override
    public int hashCode() {
        if (name == null) {
            return 0;
        }
        return name.toLowerCase().hashCode();
    }

    /**
     * Custom deserialization hook that restores the station's fields and reinitializes
     * the transient departure tree as an empty <code>BSTree</code>.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param in the <code>ObjectInputStream</code> from which the object is read.
     * @throws IOException            if an I/O error occurs during deserialization.
     * @throws ClassNotFoundException if the class of a serialized object cannot be found.
     */
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {

        in.defaultReadObject();

        journeysStoppingByTime = new AVLTree<>();
        journeyStoppingHere = new SinglyLinkedList<>();
    }
}