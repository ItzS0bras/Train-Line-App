package Modules;


import dataStructures.Iterator;
import dataStructures.List;

public interface Station {
    /**
     * Returns the name of this station.
     * @return the station name.
     */
    String getName();

    /**
     * Returns the position index of this station along the line.
     * @return the station's line index.
     */
    int getLineIdx();

    /**
     * Registers a journey departing from this station at the specified time,
     * maintaining departures at the same minute ordered by insertion position.
     *
     * @param time    departure time in minutes since midnight.
     * @param journey the <code>Journey</code> departing at <code>time</code>.
     */
    void addDeparture(int time, Journey journey);

    /**
     * Removes a journey departure at the specified time from this station's schedule,
     * removing the time entry altogether if no departures remain at that minute.
     *
     * @param time    departure time in minutes since midnight.
     * @param journey the <code>Journey</code> to remove.
     */
    void removeDeparture(int time, Journey journey);

    /**
     * Retrieves the list of journeys departing from this station at the exact given minute.
     *
     * @param time departure time in minutes since midnight.
     * @return the <code>List</code> of departing journeys at <code>time</code>, or <code>null</code> if none exist.
     */
    List<Journey> getDeparturesAt(int time);

    Iterator<Journey> getDepartingJourneys();


}

