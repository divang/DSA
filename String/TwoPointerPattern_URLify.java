/**
 * Problem: URLify
 *
 * Replace each space in the input string with "%20".
 * Calculate the input length and allocate enough buffer space internally.
 * Fill the buffer from the start and return the resulting string.
 * Every input character is meaningful; do not supply padding.
 * This replaces spaces only; it is not a complete URL encoder.
 *
 * Example:
 * Input: "a b"
 * Output: "a%20b"
 */
public class TwoPointerPattern_URLify {
    // Time: O(n), where n is the input length. Extra space: O(n).
    public static String urlify(String input) {
        int inputLength = input.length();

        int spaceCount = 0;
        for (int i = 0; i < inputLength; i++) {
            if (input.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int newLength = Math.addExact(inputLength, Math.multiplyExact(2, spaceCount));
        char[] buffer = new char[newLength];
        int write = 0;

        for (int read = 0; read < inputLength; read++) {
            if (input.charAt(read) == ' ') {
                buffer[write++] = '%';
                buffer[write++] = '2';
                buffer[write++] = '0';
            } else {
                buffer[write++] = input.charAt(read);
            }
        }

        return new String(buffer);
    }

    public static void main(String[] args) {
        System.out.println(urlify("Mr John Smith"));
    }

    /*
     * Why write forward?
     * A space expands from one character to three, needing two extra slots.
     * Input string and output buffer are separate, so no unread input is overwritten.
     * Backward writing is useful when expanding within the same array instead.
     *
     * Dry run: input = "a b", inputLength = 3.
     * spaceCount = 1; newLength = 3 + 2 = 5.
     * Allocate five output slots; read directly from the input string.
     *
     * read   write   Read character   Action
     * 0      0       a                Copy a to index 0
     * 1      1       space            Write %20 at indices 1, 2, 3
     * 2      4       b                Copy b to index 4
     * Result: "a%20b".
     *
     * Edge cases:
     * No spaces: the meaningful input stays unchanged.
     * Consecutive spaces: replace each one separately.
     * Leading/trailing spaces: replace them too; do not trim the input.
     * Empty input: return "".
     * No length argument or padding is needed from the caller.
     * addExact/multiplyExact calculate the buffer size and throw if it overflows.
     *
     * Time: O(n). Count n characters, then process n characters forward.
     * Extra space: O(n) for the working buffer, which has at most 3n characters.
     * Creating the returned String also takes O(n) time and output space.
     */
}
