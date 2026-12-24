package Modules;
/**
 * Utility methods for parsing and formatting times in HH:mm format.
 *
 * Spatial Complexity:
 * O(1), because the class has no instance fields and its methods use only a
 * fixed number of local variables.
 */
public final class TimeUtil {
    private TimeUtil() {}

    /**
     * Checks whether a given character is an ASCII decimal digit.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param decimalC the character to evaluate.
     * @return <code>true</code> if <code>c</code> is a digit between '0' and '9',
     *         <code>false</code> otherwise.
     */
    private static boolean digit(char decimalC) { return decimalC >= '0' && decimalC <= '9'; }

    /**
     * Parses a 24-hour time string in <code>HH:MM</code> format into the total
     * number of minutes since midnight (0 to 1439).
     *
     * Time Complexity:
     * Best Case: O(1) Fixed 5-character validation and arithmetic.
     * Worst Case: O(1) Constant number of character checks and arithmetic operations.
     *
     * Spatial Complexity:
     * O(1)
     *
     * @param timeString the time string to parse (expected format: <code>HH:MM</code>).
     * @return the number of minutes since 00:00 if valid, or <code>-1</code> if
     *         <code>s</code> is <code>null</code>, malformed, or out of range.
     */
    public static int parse(String timeString){
        if (timeString == null || timeString.length() != 5 || timeString.charAt(2) != ':'
                || !digit(timeString.charAt(0)) || !digit(timeString.charAt(1))
                || !digit(timeString.charAt(3)) || !digit(timeString.charAt(4)))
            return -1;
        int h = (timeString.charAt(0) - '0') * 10 + (timeString.charAt(1) - '0');
        int m = (timeString.charAt(3) - '0') * 10 + (timeString.charAt(4) - '0');
        if (h > 23 || m > 59) return -1;
        return h * 60 + m;
    }

    /**
     * Formats a time value given in minutes since midnight into a 24-hour
     * <code>HH:MM</code> stri  ng.
     *
     * Time Complexity:
     * Best Case: O(1)
     * Worst Case: O(1)
     *
     * @param time the time in minutes since midnight (0 to 1439).
     * @return the formatted time string in <code>HH:MM</code> format.
     */
    public static String format(int time) {
        int h = time / 60, m = time % 60;
        if (h < 10) return "0" + h + ":" + (m < 10 ? "0" : "") + m;
        return "" + h + ":" + (m < 10 ? "0" : "") + m;
    }
}