import Exceptions.*;
import Modules.*;
import java.io.*;
import java.util.Scanner;
/**
 * @author Francisco Roque, Francisco Sobral
 * In this project was used AI(Artificial Inteligence) to help us comment the code,find bugs, to
 * understand some of the dataStructures and to help us do the JUnit tests
 *
 * Spatial Complexity:
 * O(1) besides the transportation network held by the application.
 */
public class Main {
    /**
     * Spatial Complexity:
     * O(1)
     */

    // Initialization messages
    private final static String RESTORED_SUCCESS = "Transportation network restored successfully.";
    private final static String TRANSPORTATION_NOT_FOUND = "Transportation network not found.";
    private final static String MSG_LOADING_LINE = "Loading line definition. %d stations loaded.\n";
    private final static String NO_LINE = "No line definition.";

    // Journey management messages
    private final static String JOURNEY_ALREADY_EXIST = "Journey already exists.";
    private final static String JOURNEY_ADDED = "Journey successfully added.";
    private final static String JOURNEY_REMOVED = "Journey successfully removed.";
    private final static String INVALID_JOURNEY = "Invalid journey.";
    private final static String UNREACHABLE_DEST = "Destination is unreachable.";
    private final static String MIN_TRANSFERS_MSG = "Minimum number of transfers: %d\n";

    // Journey search messages
    private final static String JOURNEY_NOT_AVAILABLE = "No direct journey is available.";
    private final static String JOURNEY_INFO =
            "Journey: %s\n" +
                    "Departure station: %s\n" +
                    "Departure time: %s\n" +
                    "Arrival station: %s\n" +
                    "Arrival time: %s\n";

    // Validation messages
    private final static String INVALID_STATION = "Invalid station.";
    private final static String INVALID_TIME = "Invalid time.";
    private final static String INVALID_INTERVAL = "Invalid interval time.";
    private final static String INVALID_ORDER = "Stations are not in the correct order.";

    // Exit and persistence messages
    private final static String SAVE_FILE = "journeys.ser";
    private final static String EXIT_MSG = "Transportation network saved.\nGoodbye.\n";

    private final static String STOPS_INFO = "Stops: %d\n";

    /**
     * Entry point of the main application. Initializes the system by loading the
     * state stored in the save file or from the file indicated in the arguments,
     * and starts reading user commands.
     *
     * Time Complexity:
     * Best Case: O(1) when neither the save file nor command-line arguments are provided.
     * Worst Case: O(N + M + C * K) where N is the size of the serialized data, M is the
     * number of stations in the line file, C is the number of commands, and K is the cost
     * of the heaviest command.
     *
     * @param args command-line arguments; if present, args[0] contains
     *             the path to the file with the line of stations.
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        JourneyApp app = null;

        File file = new File(SAVE_FILE);

        if (file.exists()) {
            app = load();
            if (app != null) {
                System.out.println(RESTORED_SUCCESS);
            }
        }
        if(app == null && args.length > 0){
            app = readLine(args[0]);
            if(app!= null){
                System.out.println(TRANSPORTATION_NOT_FOUND);
                System.out.printf(MSG_LOADING_LINE,app.getStationCount());
            }
        }
        if(app == null){
            System.out.println(NO_LINE);
            return;
        }

        readCmd(in, app);
    }

    /**
     * Continuously reads user commands from the input and dispatches each valid
     * command to its corresponding handler until the QUIT command is entered.
     *
     * Time Complexity:
     * Best Case: O(N) when the first command entered is QUIT (where N is the size of the
     * application state saved on exit).
     * Worst Case: O(C * K + N) where C is the number of commands executed, K is the worst-case
     * complexity of a single command, and N is the cost of saving the state upon exit.
     *
     * @param in  input scanner used to read user commands.
     * @param app the <code>JourneyApp</code> instance managing the transportation network.
     */
    public static void readCmd(Scanner in,JourneyApp app){
        Command cmd;
        do{
            String input = in.nextLine().trim();
            cmd = Command.fromString(input);
            if(cmd!=null){
                switch (cmd) {
                    case QUIT -> quitMsg(app);
                    case HELP -> helpMsg();
                    case ADD_JOURNEY -> addJourney(in, app);
                    case FIND_JOURNEY -> findJourney(in, app);
                    case FIND_JOURNEY_MIN_STOPS -> findMin(in, app);
                    case REMOVE_JOURNEY  -> removeJourney(in,app);
                    case MIN_TRANSFERS ->  minTransfers(in,app);
                }
            }
        }while (cmd != Command.QUIT);
    }


    /**
     * Handles the HELP command.
     *
     * Time Complexity:
     * - Best Case: O(1)
     * - Worst Case: O(1) (constant time iteration).
     */
    public static void helpMsg(){
        for(Command cmd : Command.values()){
            System.out.println(cmd.getText());
        }
    }

    /**
     * Handles the QUIT command by saving the current application state and printing
     * the exit message.
     *
     * Time Complexity:
     * Best Case: O(N) where N is the total size of stations and journeys to be serialized.
     * Worst Case: O(N) serialization scales linearly with the size of the object graph.
     *
     * @param app the <code>JourneyApp</code> instance to be saved.
     */
    public static void quitMsg(JourneyApp app){
        save(app);
        System.out.printf(EXIT_MSG);
    }

    /**
     * Reads the details of a new journey and its stops from the input and adds it
     * to the application. Prints an error message if the journey already exists.
     *
     * Time Complexity:
     * Best Case: O(S) where S is the number of stops read from input.
     * Worst Case:O(S * E + J) where S is the number of stops, J is the number of
     * existing journeys, and E is the number of stations.
     *
     * @param in  input scanner used to read the journey identifier, number of stops, and stop details.
     * @param app the <code>JourneyApp</code> instance where the journey will be registered.
     */
    public static void addJourney(Scanner in, JourneyApp app){
        String journeyId = in.nextLine().trim();
        int numStops = in.nextInt();
        in.nextLine();

        JourneyStop[] stops  = new JourneyStop[numStops];

        for(int i = 0; i < numStops; i++) {
            String station = in.nextLine().trim();
            String arrival = null;
            String departure = null;
            if (i > 0) {
                arrival = in.nextLine().trim();
            }
            if (i < numStops - 1) {
                departure = in.nextLine().trim();
            }
            stops[i] = new JourneyStop(station, -1, TimeUtil.parse(arrival),
                    TimeUtil.parse(departure));
        }
        try{
            app.addJourney(journeyId,stops);
            System.out.println(JOURNEY_ADDED);
        }catch(JourneyAlreadyExistException e) {
            System.out.println(JOURNEY_ALREADY_EXIST);
        }
    }

    /**
     * Reads origin station, destination station, and desired arrival time at origin,
     * then searches for and displays the earliest direct journey matching the criteria.
     *
     * Time Complexity:
     * Best Case: O(1) if input validation fails immediately.
     * Worst Case: O(1440 * (log M + D * S)) where M is the number of distinct departure minutes
     * at the origin station, D the departures at the same minute and S the stops per journey.
     *
     * @param in  input scanner used to read origin, destination, and time parameters.
     * @param app the <code>JourneyApp</code> instance to query.
     */
    public static void findJourney(Scanner in, JourneyApp app){
        try {
            String stationOrigin = in.nextLine().trim();
            String stationDestination = in.nextLine().trim();
            String arrivingOriginTime = in.nextLine().trim();
            Journey journey = app.findJourney(stationOrigin,stationDestination,arrivingOriginTime);
            if(journey == null){
                System.out.println(JOURNEY_NOT_AVAILABLE);
            }
            else{
                printJourney(journey, stationOrigin, stationDestination);
            }
        }catch (InvalidStationException e){
            System.out.println(INVALID_STATION);
        }catch(InvalidTimeException e){
            System.out.println(INVALID_TIME);
        } catch (NoOrderException e){
            System.out.println(INVALID_ORDER);
        }
    }

    /**
     * Reads origin station, destination station, and a time interval, then searches for
     * and displays the direct journey with the minimum number of intermediate stops.
     *
     * Time Complexity:
     * Best Case: O(1) if input validation fails immediately.
     * Worst Case: O(T * (log M + D * S)) where T is the width of the interval in minutes, M the
     * number of distinct departure minutes at the origin station, D the departures at the same
     * minute and S the stops per journey.
     *
     * @param in  input scanner used to read origin, destination, and time interval parameters.
     * @param app the <code>JourneyApp</code> instance to query.
     */
    public static void findMin(Scanner in,JourneyApp app){
        try{
            String stationOrigin = in.nextLine().trim();
            String stationDestination = in.nextLine().trim();
            String[] timeInterval = in.nextLine().trim().split(" ");

            Journey journey = app.findMin(stationOrigin,stationDestination,timeInterval[0],timeInterval[1]);
            if (journey != null) {
                printJourney(journey, stationOrigin, stationDestination);
                System.out.printf(STOPS_INFO, journey.stopsBetween(stationOrigin, stationDestination));
            }
            else{
                System.out.println(JOURNEY_NOT_AVAILABLE);
            }
        }catch (InvalidStationException e){
            System.out.println(INVALID_STATION);
        }catch(InvalidTimeException e){
            System.out.println(INVALID_TIME);
        }catch(InvalidIntervalException e){
            System.out.println(INVALID_INTERVAL);
        }
        catch (NoOrderException e){
            System.out.println(INVALID_ORDER);
        }
    }

    /**
     * Reads a journey identifier from the input and removes the corresponding journey
     * from the application. Prints an error message if the journey does not exist.
     *
     * Time Complexity:
     * Best Case: O(1) if the journey does not exist.
     * Worst Case: O(J + S * (E + D)) as described in <code>JourneyApp.removeJourney</code>,
     * where the dominant term depends on hash collisions.
     *
     * @param in  input scanner used to read the journey identifier.
     * @param app the <code>JourneyApp</code> instance from which the journey will be removed.
     */
    public static void removeJourney(Scanner in,JourneyApp app){
        try{
            String journeyId = in.nextLine().trim();
            app.removeJourney(journeyId);
            System.out.println(JOURNEY_REMOVED);
        }catch(InvalidJourneyException e){
            System.out.println(INVALID_JOURNEY);
        }

    }


    /**
     * Reads an origin Station and a destination Station and finds the minimum number of transfers
     * needed between journeys to go from the first Station to the other.
     *
     * Time Complexity:
     * Best Case: O(L) when a station is invalid or the stations are not in the correct
     * order, where L is the length of a station name
     * Worst Case: O(E + P * (log S + J)) where P is the total number of stops of all journeys
     * and S the maximum number of stops of a journey (O(E + P * (log S + J)) and J being the number of journeys).
     *
     * @param in  input scanner used to read the journey identifier.
     * @param app the <code>JourneyApp</code> instance from which the journey will be removed.
     */
    public static void minTransfers(Scanner in,JourneyApp app){
        try{
            String originStation = in.nextLine().trim();
            String destinationStation = in.nextLine().trim();

            int minTransfers = app.findMinTransfers(originStation,destinationStation);
            if(minTransfers < 0)
                System.out.println(UNREACHABLE_DEST);
            else
                System.out.printf(MIN_TRANSFERS_MSG, minTransfers);
        }catch(InvalidStationException e) {
            System.out.println(INVALID_STATION);
        }catch(NoOrderException e){
            System.out.println(INVALID_ORDER);
        }
    }

    /**
     * Prints the identifier of a journey together with the departure station and time
     * at <code>origin</code> and the arrival station and time at <code>destination</code>.
     *
     * Time Complexity:
     * Best Case: O(1) when both stations are among the first stops of the journey.
     * Worst Case: O(S) where S is the number of stops of the journey (linear stop lookup).
     *
     * @param journey     the journey to display.
     * @param origin      the name of the departure station, as entered by the user.
     * @param destination the name of the arrival station, as entered by the user.
     */
    private static void printJourney(Journey journey, String origin, String destination) {
        JourneyStop from = journey.getStop(origin);
        JourneyStop to = journey.getStop(destination);
        System.out.printf(JOURNEY_INFO, journey.id(),
                from.station(), TimeUtil.format(from.departure()),
                to.station(), TimeUtil.format(to.arrival()));
    }

    /**
     * Loads and deserializes a previously saved <code>JourneyApp</code> instance from disk.
     *
     * Time Complexity:
     * Best Case: O(1) if the file cannot be opened or fails immediately on header read.
     * Worst Case: O(N) where N is the total size of the serialized object graph (stations and journeys).
     *
     * @return the restored <code>JourneyApp</code> instance, or <code>null</code> if loading fails.
     */
    public static JourneyApp load() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
            return (JourneyApp) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
        }
        return null;
    }

    /**
     * Serializes and saves the current <code>JourneyApp</code> instance to disk.
     *
     * Time Complexity:
     * Best Case: O(1) if an I/O error occurs immediately upon opening the output stream.
     * Worst Case: O(N) where N is the total size of the serialized object graph (stations and journeys).
     *
     * @param app the <code>JourneyApp</code> instance to serialize.
     */
    public static void save(JourneyApp app) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            out.writeObject(app);
        } catch (IOException e) {}
    }

    /**
     * Reads the station line definition from a text file and initializes a new
     * <code>JourneyApp</code> instance with those stations.
     *
     * Time Complexity:
     * Best Case: O(1) if the file does not exist or throws an exception on the first line.
     * Worst Case: O(E) where E is the number of stations listed in the line file.
     *
     * @param path file path to the line definition file.
     * @return a new <code>JourneyApp</code> initialized with the read stations, or <code>null</code> on error.
     */
    private static JourneyApp readLine(String path) {
        try (Scanner in = new Scanner(new File(path))) {
            int n = Integer.parseInt(in.nextLine().trim());
            String[] names = new String[n];
            for (int i = 0; i < n; i++)
                names[i] = in.nextLine().trim();
            return new JourneyAppClass(names);
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }
}
