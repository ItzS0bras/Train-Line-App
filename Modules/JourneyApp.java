package Modules;

import Exceptions.*;

public interface JourneyApp{


    /**
     * Registers a new journey with the specified identifier and sequence of stops,
     * indexing its departures at each intermediate and origin station.
     *
     * @param journeyId unique identifier of the journey.
     * @param stops     ordered array of stops for the journey.
     * @throws JourneyAlreadyExistException if a journey with the same identifier already exists.
     */
    void addJourney(String journeyId, JourneyStop[] stops) throws
            JourneyAlreadyExistException;

    /**
     * Finds the earliest direct journey departing from <code>stationOrigin</code> at or after
     * <code>arrivingOriginTime</code> that stops at <code>stationDestination</code>.
     *
     * @param stationOrigin      name of the departure station.
     * @param stationDestination name of the arrival station.
     * @param arrivingOriginTime time at which the passenger arrives at the origin station (HH:MM).
     * @return the earliest valid <code>Journey</code>, or <code>null</code> if none is available.
     * @throws InvalidStationException if either station does not exist on the line.
     * @throws InvalidTimeException    if <code>arrivingOriginTime</code> is not a valid time format.
     * @throws NoOrderException        if <code>stationDestination</code> does not come after <code>stationOrigin</code>.
     */
    Journey findJourney(String stationOrigin,String stationDestination,String arrivingOriginTime)throws
            InvalidStationException,InvalidTimeException,NoOrderException;

    /**
     * Finds the direct journey between <code>stationOrigin</code> and <code>stationDestination</code>
     * departing within the inclusive interval [<code>minTime</code>, <code>maxTime</code>] that
     * minimizes the number of intermediate stops (breaking ties via <code>JourneyComparator</code>).
     *
     * @param stationOrigin      name of the departure station.
     * @param stationDestination name of the arrival station.
     * @param minTime            lower bound of the departure time window (HH:MM).
     * @param maxTime            upper bound of the departure time window (HH:MM).
     * @return the optimal <code>Journey</code> within the time window, or <code>null</code> if none exists.
     * @throws InvalidStationException  if either station does not exist on the line.
     * @throws InvalidTimeException     if either time string is invalid.
     * @throws InvalidIntervalException if <code>minTime</code> is strictly greater than <code>maxTime</code>.
     * @throws NoOrderException         if <code>stationDestination</code> does not come after <code>stationOrigin</code>.
     */
    Journey findMin(String stationOrigin,String stationDestination,String minTime,String maxTime)throws
            InvalidStationException,InvalidTimeException,InvalidIntervalException,NoOrderException;

    /**
     * Removes an existing journey from the application and cleans up its departure
     * entries from all associated stations.
     *
     * @param journeyId identifier of the journey to remove.
     * @throws InvalidJourneyException if no journey with <code>journeyId</code> is found.
     */
    void removeJourney(String journeyId)throws InvalidJourneyException;

    int findMinTransfers(String originStation,String destinationStation) throws InvalidStationException,
            NoOrderException;

    /**
     * Returns the total number of stations on the transportation line.
     *
     * @return the number of stations in the line.
     */
    int getStationCount();
}
