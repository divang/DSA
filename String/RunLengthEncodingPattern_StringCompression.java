/**
 * Problem: String Compression (LeetCode 443)
 *
 * Compress consecutive runs in the input character array in place.
 * Write each run's character, followed by its count only when greater than 1.
 * Counts with multiple digits occupy separate character positions.
 * The helper modifies char[] in place and returns its compressed length.
 * The String wrapper returns only the meaningful compressed characters.
 * LeetCode 443 requires the helper's char[] input and int return.
 *
 * Example:
 * Input: ['a', 'a', 'b', 'b', 'b']
 * Output: length = 4, first four characters = ['a', '2', 'b', '3']
 */
public class RunLengthEncodingPattern_StringCompression {
    // Time: O(n). Temporary space: O(d), where d is the count's digit length.
    public static int compressHelper(char[] chars) {
        int read = 0;
        int write = 0;

        while (read < chars.length) {
            char current = chars[read];
            int count = 0;

            while (read < chars.length && chars[read] == current) {
                count++;
                read++;
            }

            chars[write++] = current;

            if (count > 1) {
                String digits = Integer.toString(count);
                for (int i = 0; i < digits.length(); i++) {
                    chars[write++] = digits.charAt(i);
                }
            }
        }
        return write;
    }

    // Time: O(n), where n is the input length. Extra space: O(n), excluding output.
    public static String compress(String input) {
        char[] chars = input.toCharArray();
        int length = compressHelper(chars);
        return new String(chars, 0, length);
    }

    public static void main(String[] args) {
        String chars = "aabbb";
        String compressed = compress(chars);
        System.out.println(compressed);
    }

    /*
     * Pattern: run-length counting with read/write pointers.
     * read scans a whole consecutive run before write replaces it.
     * The compressed run never needs more slots than its original run,
     * so writing forward does not overwrite unread input.
     * Count consecutive characters, not global frequencies.
     *
     * Dry run: chars = ['a', 'a', 'b', 'b', 'b'].
     * Run   Count   read after counting   Written   write after   Result prefix
     * a     2       2                     a2        2             a2
     * b     3       5                     b3        4             a2b3
     * Return 4. The remaining position is ignored; the array does not shrink.
     * The String wrapper uses that length to return "a2b3", not the leftover
     * fifth character. No additional trimming or copying loop is needed.
     *
     * Writing a multi-digit count:
     * Integer.toString(123) gives "123".
     * Copy '1', then '2', then '3' into the input array.
     * Python equivalent: digits = str(count); loop over its characters.
     *
     * Edge cases:
     * ['a'] -> length 1, prefix "a": do not write count 1.
     * ['a', 'b', 'c'] -> length 3, prefix "abc".
     * Twelve consecutive 'a' characters -> length 3, prefix "a12".
     * ['a', 'a', 'b', 'a', 'a'] -> length 5, prefix "a2ba2".
     * Digits, spaces, and symbols are valid characters; do not skip them.
     * Empty array -> length 0 (also handled by this method).
     *
     * Time: O(n).
     * read visits each character once. The total count-digit work is at most
     * proportional to the original run lengths, so nested loops stay O(n).
     *
     * Temporary space: O(d) for the count string, where d is its digit length.
     * In general, d grows as O(log n); Java int counts have at most 10 digits,
     * so this is bounded O(1) space for this Java implementation.
     * No separate compressed output array is created.
     *
     * String wrapper: O(n) time and O(n) extra space for its character array.
     * It returns a new String of the compressed length; the input is unchanged.
     */
}
