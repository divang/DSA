/**
 * Problem: Longest Palindromic Substring (LeetCode 5)
 *
 * Given a string s, return its longest contiguous palindromic substring.
 * A palindrome reads the same forward and backward.
 * Compare characters exactly; do not ignore case or punctuation.
 * If multiple answers have the same maximum length, any is valid.
 *
 * Example:
 * Input: s = "babad"
 * Output: "bab" ("aba" is also valid)
 */
public class ExpandAroundCenterPattern_LongestPalindromicSubstring {
    // Time: O(n^2), where n is the string length. Extra space: O(1), excluding output.
    public static String longestPalindrome(String s) {
        int start = 0;
        int maximumLength = 0;

        for (int center = 0; center < s.length(); center++) {
            int oddLength = expandAroundCenter(s, center, center);
            int evenLength = expandAroundCenter(s, center, center + 1);
            int length = Math.max(oddLength, evenLength);

            if (length > maximumLength) {
                start = center - (length - 1) / 2;
                maximumLength = length;
            }
        }

        return s.substring(start, start + maximumLength);
    }

    // Time: O(n) per call. Extra space: O(1).
    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return right - left - 1;
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad"));
        System.out.println(longestPalindrome("cbbd"));
    }

    /*
     * Why two expansions?
     * Odd palindromes have one center character: "bab".
     * Even palindromes have a center between characters: "bb".
     *
     * Dry run: s = "babad"
     * center   Odd palindrome   Even length   Best so far
     * 0        b                0             b
     * 1        bab              0             bab
     * 2        aba              0             bab (keep earlier equal-length answer)
     * 3        a                0             bab
     * 4        d                0             bab
     *
     * For "cbbd", center 1 expands from indices 1 and 2 to find "bb".
     * start = center - (length - 1) / 2 works for both odd and even lengths.
     * Integer division discards the remainder.
     *
     * After expansion stops, left/right lie just outside the palindrome.
     * Its valid range is left + 1 through right - 1.
     * Length = (right - 1) - (left + 1) + 1 = right - left - 1.
     *
     * Edge cases:
     * "a" -> "a"; "aaaa" -> "aaaa"; "cbbd" -> "bb".
     * "abc" -> "a" (any single character is valid).
     * "Aa" -> "A": comparison is case-sensitive.
     * "" -> "": the method also handles an empty string.
     *
     * Time: O(n^2), where n is the string length.
     * There are n centers, two expansions per center, each taking at most O(n).
     * One expandAroundCenter call: O(n) time, O(1) extra space.
     *
     * Extra space: O(1), excluding the returned substring.
     * Only indices and lengths are stored; no intermediate substrings are built.
     * Creating the final Java substring takes O(L) time and output space,
     * where L is the answer length.
     */
}
