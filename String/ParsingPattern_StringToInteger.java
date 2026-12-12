/**
 * Problem: String to Integer (atoi), adapted from LeetCode 8
 * atoi means "ASCII to integer": convert numeric text into an integer, e.g., "42" -> 42.
 *
 * Skip leading spaces, read one optional '+' or '-' sign, then read digits.
 * Stop at the first non-digit. Return 0 if no digits were read.
 * Throw NumberFormatException for values outside the signed 32-bit integer range.
 * This teaching contract differs from LeetCode 8, which requires clamping.
 *
 * Example:
 * Input: "   -42abc"
 * Output: -42
 */
public class ParsingPattern_StringToInteger {
    // Time: O(n), where n is the string length. Extra space: O(1).
    public static int myAtoi(String s) {
        int index = 0;
        int sign = 1;
        long result = 0;

        while (index < s.length() && s.charAt(index) == ' ') {
            index++;
        }

        if (index < s.length() && (s.charAt(index) == '+' || s.charAt(index) == '-')) {
            if (s.charAt(index) == '-') {
                sign = -1;
            }
            index++;
        }

        while (index < s.length()) {
            char current = s.charAt(index);
            if (current < '0' || current > '9') {
                break;
            }

            int digit = current - '0';
            result = result * 10 + digit;
            long signedResult = sign * result;
            if (signedResult < Integer.MIN_VALUE || signedResult > Integer.MAX_VALUE) {
                throw new NumberFormatException("Numeric prefix is outside the signed 32-bit integer range.");
            }
            index++;
        }

        return (int) (sign * result);
    }

    public static void main(String[] args) {
        System.out.println(myAtoi("   -42abc"));
        System.out.println(myAtoi("4193 with words"));
        System.out.println(myAtoi("words and 987"));
        System.out.println(myAtoi("-214748364998"));
    }

    /*
     * Pattern: parsing with explicit rules.
     * 1. Skip leading spaces.
     * 2. Read at most one sign.
     * 3. Build the number while characters are digits.
     * 4. Stop at a non-digit; throw if the numeric prefix exceeds the int range.
     *
     * Dry run: s = "   -42abc".
     * index   Character   Action                          sign   result
     * 0-2     spaces      Skip                            1      0
     * 3       -           Set sign; advance               -1     0
     * 4       4           result = 0 * 10 + 4              -1     4
     * 5       2           result = 4 * 10 + 2              -1     42
     * 6       a           Stop reading digits             -1     42
     * Return sign * result = -42.
     *
     * Why use long while building the number?
     * It safely holds the next value before checking the int range.
     * Check after every digit, so even a very long input cannot overflow long:
     * the previous magnitude is at most 2147483648 before appending a digit.
     * "-2147483648" is valid; "2147483648" throws NumberFormatException.
     * Convert to int only after verifying that the signed value fits.
     * Callers decide how to report or handle the exception; do not silently clamp.
     * Missing digits still return 0 under this prefix-parsing contract.
     *
     * Edge cases:
     * "" or "   " -> 0; "+" or "-" -> 0.
     * "words and 987" -> 0: do not search ahead for digits.
     * "+-12" -> 0: only one sign is allowed.
     * "  +0012abc" -> 12; "3.14" -> 3.
     * "0-1" -> 0: stop at the first non-digit.
     * "2147483648" -> NumberFormatException.
     * "-2147483649" or "-91283472332" -> NumberFormatException.
     * Only leading literal spaces are skipped, not arbitrary whitespace.
     *
     * Time: O(n). The index moves forward; each character is processed O(1) times.
     * Extra space: O(1). Only an index, sign, result, character, and digit are stored.
     */
}
