package Modules;

/**
 * Enumeration of commands a user can enter into the transport application,
 * mapping each command keyword to its corresponding help description.
 *
 * Space Complexity: O(1) (fixed set of 6 constant enum instances, each storing two String references).
 */
public enum Command {
    ADD_JOURNEY("addJourney", "addJourney: Inserts a new journey into the transportation network."),
    FIND_JOURNEY("findJourney", "findJourney: Finds the earliest journey that allows a passenger to travel from one station to another."),
    FIND_JOURNEY_MIN_STOPS("findJourneyMinStops", "findJourneyMinStops: Finds the direct journey with the minimum number of stops."),
    REMOVE_JOURNEY("removeJourney", "removeJourney: Removes the given journey from the transportation network."),
    MIN_TRANSFERS("minTransfers","minTransfers: Determines the minimum number of transfers " +
            "required to travel between two stations."),
    HELP("help", "help: Displays the list of available commands."),
    QUIT("quit", "quit: Saves the transportation network and terminates the application.");

    private final String commandText;
    private final String text;

    /**
     * Constructs a Command with the associated command keyword
     * and help text.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param commandText is keyword that can be used to call the command.
     * @param text is the formatted text shown when the help command is used.
     */
    Command(String commandText, String text) {
        this.commandText = commandText;
        this.text = text;
    }

    /**
     * Returns the help description for this command.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @return a description text of the command.
     */
    public String getText() {
        return text;
    }

    /**
     * Takes an input string from a user and returns the relevant Command constant,
     * ignoring leading/trailing whitespace and letter case.
     *
     * Time Complexity:
     * Best Case: O(1) when input is null or matches the first
     * enum constant (ADD_JOURNEY).
     * Worst Case: O(1) (specifically O(K * L), where K = 6,there are a fixed number of enum
     * constants and L is the length of the input string.)
     *
     * @param input The raw string inputted by the user.
     * @return The relevant Command constant.Returns null if
     *         input is null or does not match any command.
     */
    public static Command fromString(String input) {
        if (input == null) return null;
        for (Command command : Command.values()) {
            if (command.commandText.equalsIgnoreCase(input.trim())) {
                return command;
            }
        }
        return null;
    }
}