package Modules;

import Exceptions.*;
import dataStructures.*;

import java.io.*;

/**
 * Implements the journey-planning operations over a transportation line.
 *
 * Spatial Complexity:
 * O(E + J + P), where E is the number of stations, J is the number of journeys,
 * and P is the total number of stops across all journeys. This accounts for the
 * station and journey maps, the station lookup array, the journeys and their stops,
 * and the departure indexes maintained by the stations.
 */
public class JourneyAppClass implements JourneyApp, Serializable {
    private static final long serialVersionUID = 1L;

    private Map<String, StationClass> line;
    private Map<String,Journey> journeys;
    private long nextPosition;
    private transient Station[] stations;


    /**
     * Constructs a new <code>JourneyAppClass</code> initialized with the ordered array
     * of station names defining the transportation line.
     *
     * Time Complexity:
     * Best Case: O(E) where E is the number of stations in <code>names</code>.
     * Worst Case: O(E^2) if severe hash collisions occur during insertion into the hash table;
     *
     * @param names ordered array of station names along the line.
     */
    public JourneyAppClass(String[] names){
        line = new SepChainHashTable<>(names.length);
        journeys = new SepChainHashTable<>();

        stations = new Station[names.length];


        for(int i = 0; i < names.length; i++){
            StationClass station = new StationClass(names[i],i);
            stations[i] = station;
            line.put(names[i].toLowerCase(), station);
        }
    }

    /**
     * Time Complexity:
     * Best Case: O(1) if a journey with <code>journeyId</code> already exists and is detected immediately.
     * Worst Case:O(S * (E + D)) with hash collisions where S is the number of stops,
     * D is the number of departures at the same minute on a station, and E is the number of stations.
     *
     * Spatial Complexity:
     * O(S) S being the number of stops in the journey
     */
    @Override
    public void addJourney(String journeyId, JourneyStop[] stops) throws JourneyAlreadyExistException{
        String id = journeyId.toLowerCase();
        if(journeys.get(id) != null) throw new JourneyAlreadyExistException();

        JourneyStop[] stopsArray = new JourneyStop[stops.length];

        for (int i = 0; i < stops.length; i++) {
            Station st = line.get(stops[i].station().toLowerCase());
            stopsArray[i] = new JourneyStop(st.getName(), st.getLineIdx(),
                    stops[i].arrival(), stops[i].departure());
        }

        Journey newJourney = new Journey(journeyId, ++nextPosition, stopsArray);
        journeys.put(id, newJourney);

        addStationDeparture(stopsArray, newJourney);
    }

    /**
     * Time Complexity:
     * Best Case: O(1) if validation fails immediately or a valid journey departs at the exact
     * requested minute and is the first in the departure list.
     * Worst Case: O(1440 * (log M + D * log S)) where M is the number of distinct departure
     * minutes at the origin station, D is the maximum departures at a given minute and S is the
     * number of stops per journey (every minute of the day may be visited).
     */
    @Override
    public Journey findJourney(String stationOrigin, String stationDestination, String arrivingOriginTime) throws
            InvalidStationException, InvalidTimeException, NoOrderException {

        Station originStation = line.get(stationOrigin.toLowerCase());
        Station destStation = line.get(stationDestination.toLowerCase());

        if (originStation == null || destStation == null) {
            throw new InvalidStationException();
        }
        int passengerTime = TimeUtil.parse(arrivingOriginTime);
        if (passengerTime == -1) {
            throw new InvalidTimeException();
        }
        checkOrder(originStation, destStation);


        int originIdx = originStation.getLineIdx();
        int destIdx = destStation.getLineIdx();

        for (int time = passengerTime; time < 1440; time++) {

            List<Journey> departures = originStation.getDeparturesAt(time);

            if (departures == null)
                continue;
            Iterator<Journey> sameTime = departures.iterator();

            while (sameTime.hasNext()) {
                Journey journey = sameTime.next();

                int iOrig = journey.indexOfStop(originIdx);
                int iDest = journey.indexOfStop(destIdx);

                if (iOrig >= 0 && iDest > iOrig) {
                    return journey;
                }
            }
        }
        return null;
    }

    /**
     * Time Complexity:
     * Best Case: O(1) if input validation fails immediately (invalid station, time, interval, or order).
     * Worst Case: O(T * (log M + D * log S)) where T is the interval width in minutes,
     * M is the number of distinct departure minutes at the origin station,
     * D is the number of departures per minute, and S is the number of stops per journey.
     */
    @Override
    public Journey findMin(String stationOrigin, String stationDestination,
                           String minTime, String maxTime)
            throws InvalidStationException, InvalidTimeException,
            InvalidIntervalException, NoOrderException {

        Station originStation = line.get(stationOrigin.toLowerCase());
        Station destStation = line.get(stationDestination.toLowerCase());

        if (originStation == null || destStation == null) throw new InvalidStationException();

        int minT = TimeUtil.parse(minTime);
        int maxT = TimeUtil.parse(maxTime);

        if (minT == -1 || maxT == -1) throw new InvalidTimeException();
        if (minT > maxT) throw new InvalidIntervalException();
        checkOrder(originStation, destStation);

        int originIdx = originStation.getLineIdx();
        int destIdx = destStation.getLineIdx();

        JourneyComparator comparator = new JourneyComparator();
        Candidate best = null;

        for (int time = minT; time <= maxT; time++) {
            List<Journey> departures = originStation.getDeparturesAt(time);

            if (departures == null) continue;
            Iterator<Journey> sameTime = departures.iterator();

            while (sameTime.hasNext()) {
                Journey j = sameTime.next();
                int iDest = j.indexOfStop(destIdx);

                if (iDest < 0)
                    continue;
                int iOrig = j.indexOfStop(originIdx);
                Candidate c = new Candidate(j, iDest - iOrig, j.getStopAt(iDest).arrival(),
                        j.getStopAt(iOrig).departure());

                if (best == null || comparator.compare(c, best) < 0)
                    best = c;
            }
        }
        if (best == null)
            return null;
        else
            return best.journey();
    }


    /**
     * Time Complexity:
     * Best Case: O(1) if the journey does not exist and <code>InvalidJourneyException</code> is
     * thrown immediately.
     * Worst Case:O(J + S * (E + D)) with hash collisions where S is the number of stops
     * in the removed journey, D is the number of departures at the same minute on a station, and J is
     * the total number of journeys.
     */
    @Override
    public void removeJourney(String journeyId)throws InvalidJourneyException {
        Journey journey = journeys.remove(journeyId.toLowerCase());
        if (journey == null) {
            throw new InvalidJourneyException();
        }

        JourneyStop[] stops = journey.stops();
        for (int i = 0; i < stops.length - 1; i++) {
            line.get(stops[i].station().toLowerCase()).removeDeparture(stops[i].departure(), journey);
        }
    }
    /**
     *Finds the minimum number of transfers required to travel from an origin station
     *to a destination station along the line.
     *
     *Time Complexity:
     *Best Case: O(1) if input validation fails immediately (invalid station or order).
     *Worst Case: O(E * J * S) where E is the number of stations, J is the number of journeys
     * departing a station, and S is the average number of stops per journey (with hash
     * collisions in <code>SepChainHashTable</code>).
     *
     *@param originStation the name of the origin station.
     *@param destinationStation the name of the destination station.
     *@return the minimum number of transfers needed, or -1 if no valid path exists.
     *@throws InvalidStationException if either origin or destination station does not exist.
     *@throws NoOrderException if the origin station does not come before the destination.
     */
    public int findMinTransfers(String originStation, String destinationStation) throws InvalidStationException, NoOrderException {

        Station origStation = line.get(originStation.toLowerCase());
        Station destStation = line.get(destinationStation.toLowerCase());

        if (origStation == null || destStation == null) throw new InvalidStationException();
        checkOrder(origStation,destStation);

        int originStationIdx = origStation.getLineIdx();
        int destinationStationIdx = destStation.getLineIdx();

        return searchMinTransfers(originStationIdx, destinationStationIdx);
    }
    /**
     * Performs a breadth-first search across station indices to find the minimum
     * number of transfers between the origin and destination stations.
     *
     * Time Complexity:
     * Best Case: O(E + J * S) where E is the number of stations, J is the number of journeys
     * per station, and S is the number of stops per journey.
     * Worst Case: O(E * J * S) with hash collisions when updating and querying
     * <code>minExpandedStopIdx</code>.
     *
     * @param originStationIdx the line index of the origin station.
     * @param destinationStationIdx the line index of the destination station.
     * @return the minimum number of transfers needed, or -1 if unreachable.
     */
    private int searchMinTransfers(int originStationIdx, int destinationStationIdx) {
        int[] journeysToStation = new int[stations.length];
        for (int i = 0; i < journeysToStation.length; i++) {
            journeysToStation[i] = -1;
        }

        Map<Journey, Integer> minExpandedStopIdx = new SepChainHashTable<>();
        Queue<Integer> stationQueue = new QueueInList<>();

        journeysToStation[originStationIdx] = 0;
        stationQueue.enqueue(originStationIdx);

        while (!stationQueue.isEmpty()){
            int currentStationIdx = stationQueue.dequeue();
            Iterator<Journey> departingJourneys = stations[currentStationIdx].getDepartingJourneys();

            while(departingJourneys.hasNext()){
                Journey journey = departingJourneys.next();
                int currentStopIdx = journey.indexOfStop(currentStationIdx);
                Integer previousMinStopIdx = minExpandedStopIdx.get(journey);
                int maxStopIdxToExplore;
                if (previousMinStopIdx == null) maxStopIdxToExplore = journey.stops().length;
                else maxStopIdxToExplore = previousMinStopIdx;

                if(currentStopIdx < maxStopIdxToExplore){
                    int foundTransfers = exploreJourney(journey, currentStopIdx, maxStopIdxToExplore,
                            currentStationIdx, destinationStationIdx, journeysToStation, stationQueue);
                    if (foundTransfers != -1) {
                        return foundTransfers;
                    }
                    minExpandedStopIdx.put(journey,currentStopIdx);
                }
            }
        }
        return -1;
    }
    /**
     * Explores subsequent stops along a given journey up to a maximum stop index,
     * enqueuing newly reached stations and returning the transfer count if the
     * destination is reached.
     *
     * Time Complexity:
     * Best Case: O(1) if no unvisited stops remain or the destination is found immediately.
     * Worst Case: O(S) where S is the number of stops in <code>journey</code>.
     *
     * @param journey the journey being explored.
     * @param currentStopIdx the stop index of the current station in <code>journey</code>.
     * @param maxStopIdxToExplore the upper bound stop index to explore for this journey.
     * @param currentStationIdx the line index of the current station.
     * @param destinationStationIdx the line index of the destination station.
     * @param journeysToStation array tracking minimum journey hops to each station.
     * @param stationQueue queue of station indices to visit in breadth-first order.
     * @return the transfer count if the destination station is found, or -1 otherwise.
     */
    private int exploreJourney(Journey journey, int currentStopIdx, int maxStopIdxToExplore, int currentStationIdx, int destinationStationIdx, int[] journeysToStation, Queue<Integer> stationQueue) {
        for (int i = currentStopIdx + 1; i < maxStopIdxToExplore; i++) {
            int nextStationIdx = journey.getStopAt(i).lineIdx();
            if(journeysToStation[nextStationIdx] == -1){
                journeysToStation[nextStationIdx] = journeysToStation[currentStationIdx] + 1;
                if(nextStationIdx == destinationStationIdx){
                    return journeysToStation[nextStationIdx] -1;
                }
                stationQueue.enqueue(nextStationIdx);
            }
        }
        return -1;
    }

    /**
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     */
    @Override
    public int getStationCount() {
        return line.size();
    }

    /**
     * Custom deserialization hook that restores the object's state and rebuilds
     * transient station departure indexes in insertion order.
     *
     * Time Complexity:
     * Best Case: O(E + J * log J + J * S) where E is the number of stations, J is the number of journeys,
     * and S is the average number of stops per journey.
     * Worst Case: O(E + J * log J + J * S * D) where D is the number of departures at the same minute.
     *
     * @param in the <code>ObjectInputStream</code> from which the object is read.
     * @throws IOException            if an I/O error occurs during deserialization.
     * @throws ClassNotFoundException if the class of a serialized object cannot be found.
     */
    @Serial
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {

        in.defaultReadObject();

        rebuildStationIndex();
        rebuildDepartureIndexes();
    }

    /**
     *Reconstructs the station lookup array indexed by station line index
     *
     * Time complexity:
     * Best Case: O(1)
     * Worst Case : O(N)
     */
    private void rebuildStationIndex() {
        stations = new Station[line.size()];
        Iterator<StationClass> it = line.values();
        while (it.hasNext()){
            Station st = it.next();
            stations[st.getLineIdx()] = st;
        }
    }



    /**
     * Registers the departure times of a given journey at all its origin and intermediate
     * stations (excluding the final destination stop).
     *
     * Time Complexity:
     * Best Case: O(S) where S is the number of stops in <code>stopsArray</code> (assuming O(1) map lookup
     * and departure insertion).
     * Worst Case:O(S * (E + D)) with hash collisions where S is the number of stops,
     * D is the number of departures at the same minute on a station, and E is the number of stations.
     *
     * @param stopsArray ordered array of stops belonging to the journey.
     * @param newJourney the <code>Journey</code> instance to index at each departure station.
     */
    private void addStationDeparture(JourneyStop[] stopsArray, Journey newJourney) {
        for (int i = 0; i < stopsArray.length - 1; i++) {
            JourneyStop stop = stopsArray[i];
            line.get(stop.station().toLowerCase()).addDeparture(stop.departure(), newJourney);
        }
    }
    /**
     * Reconstructs the departure indexes for all stations by sorting stored journeys
     * according to their original insertion position and re-registering each stop's departure.
     *
     * Time Complexity:
     * Best Case: O(J * log J + J * S) where J is the number of journeys and S is the average stops per journey.
     * Worst Case: O(J * log J + J * S * D) where D is the maximum departures at a given minute on a station.
     *
     * Spatial Complexity:
     * O(2J + log J) J being the number of journeys that existed from the serialization file
     */
    private void rebuildDepartureIndexes() {

        Iterator<Journey> journeyIt = journeys.values();

        Journey[] orderedJourneys = new Journey[journeys.size()];
        int count = 0;

        while (journeyIt.hasNext()) {
            orderedJourneys[count++] = journeyIt.next();
        }
        Journey[] auxiliary = new Journey[count];

        mergeSortByPosition(orderedJourneys, auxiliary, 0, count - 1);

        for (int j = 0; j < count; j++) {

            Journey journey = orderedJourneys[j];
            JourneyStop[] stops = journey.stops();

            addStationDeparture(stops, journey);
        }
    }
    /**
     * Sorts a subarray of <code>Journey</code> objects in ascending order of their
     * insertion <code>position()</code> using the Merge Sort algorithm.
     *
     * Time Complexity:
     * Best Case: O(K * log K) where K is the number of elements in the subarray.
     * Worst Case: O(K * log K) as Merge Sort always divides the array in half and merges linearly.
     *
     * @param values    the array of journeys to be sorted.
     * @param auxiliary temporary auxiliary array used for merging sorted halves.
     * @param low       starting index of the subarray to sort.
     * @param high      ending index of the subarray to sort.
     */
    private void mergeSortByPosition(Journey[] values, Journey[] auxiliary, int low, int high) {
        if (low >= high) {
            return;
        }
        int middle = low + (high - low) / 2;
        mergeSortByPosition(values, auxiliary, low, middle);
        mergeSortByPosition(values, auxiliary, middle + 1, high);

        int left = low;
        int right = middle + 1;
        int index = low;

        while (left <= middle && right <= high) {
            if (values[left].position() <= values[right].position()) {
                auxiliary[index++] = values[left++];
            } else {
                auxiliary[index++] = values[right++];
            }
        }

        while (left <= middle) {
            auxiliary[index++] = values[left++];
        }
        while (right <= high) {
            auxiliary[index++] = values[right++];
        }
        for (int i = low; i <= high; i++) {
            values[i] = auxiliary[i];
        }
    }

    /**
     * Checks that the origin station comes strictly before the destination station on the line.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param origin      the origin station.
     * @param destination the destination station.
     * @throws NoOrderException if the origin does not come before the destination.
     */
    private void checkOrder(Station origin, Station destination) throws NoOrderException {
        if (destination.getLineIdx() <= origin.getLineIdx()) {
            throw new NoOrderException();
        }
    }

}
