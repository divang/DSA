/**
 * Problem: URLify
 *
 * Replace each space in the input character array with "%20".
 * Calculate the input length and allocate enough buffer space internally.
 * Fill the buffer from the start and return the resulting character array.
 * Every input character is meaningful; do not supply padding.
 * The original input array is not modified.
 * This replaces spaces only; it is not a complete URL encoder.
 *
 * Example:
 * Input: ['a', ' ', 'b']
 * Output: ['a', '%', '2', '0', 'b']
 */
public class TwoPointerPattern_URLify {
    // Time: O(n), where n is the input length. Extra space: O(n).
    public static char[] urlify(char[] input) {
        int inputLength = input.length;

        int spaceCount = 0;
        for (int i = 0; i < inputLength; i++) {
            if (input[i] == ' ') {
                spaceCount++;
            }
        }

        int newLength = Math.addExact(inputLength, Math.multiplyExact(2, spaceCount));
        char[] buffer = new char[newLength];
        int write = 0;

        for (int read = 0; read < inputLength; read++) {
            if (input[read] == ' ') {
                buffer[write++] = '%';
                buffer[write++] = '2';
                buffer[write++] = '0';
            } else {
                buffer[write++] = input[read];
            }
        }

        return buffer;
    }

    public static void main(String[] args) {
        char[] input = {'M', 'r', ' ', 'J', 'o', 'h', 'n', ' ', 'S', 'm', 'i', 't', 'h'};
        System.out.println(urlify(input));
    }

    /*
     * Why write forward?
     * A space expands from one character to three, needing two extra slots.
     * Input and output are separate arrays, so no unread input is overwritten.
     * Backward writing is useful when expanding within the same array instead.
     *
     * Dry run: input = ['a', ' ', 'b'], inputLength = 3.
     * spaceCount = 1; newLength = 3 + 2 = 5.
     * Allocate five output slots; read directly from the input array.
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
     * Empty input: return an empty character array.
     * No length argument or padding is needed from the caller.
     * addExact/multiplyExact calculate the buffer size and throw if it overflows.
     *
     * Time: O(n). Count n characters, then process n characters forward.
     * Space: O(n) for the output buffer, which has at most 3n characters.
     * Excluding output, auxiliary space is O(1): only counts and indices.
     * Returning the buffer takes O(1); no character-array/String conversion needed.
     */
}
