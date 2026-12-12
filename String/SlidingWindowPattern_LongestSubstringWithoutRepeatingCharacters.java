import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Longest Substring Without Repeating Characters (LeetCode 3)
 *
 * Given a string s, return its longest substring with no
 * repeated characters. A substring is contiguous, unlike a subsequence.
 * Spaces and symbols count as characters too.
 * This teaching variation returns the substring; LeetCode 3 asks for its length.
 * If answers tie, return the first longest substring.
 *
 * Example:
 * Input: s = "abcabcbb"
 * Output: "abc"
 */
public class SlidingWindowPattern_LongestSubstringWithoutRepeatingCharacters {
    // Expected time: O(n). Extra space: O(min(n, alphabet size)), excluding output.
    public static String longestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0;
        int maximumLength = 0;
        int bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            while (window.contains(current)) {
                window.remove(s.charAt(left));
                left++; 
                // "abcdec": remove a, b, c from the left; 
                // keep "de", then add the new c.
                // Window shrinking
            }

            window.add(current);
            int length = right - left + 1;
            if (length > maximumLength) {
                maximumLength = length;
                bestStart = left;
            }
        }

        return s.substring(bestStart, bestStart + maximumLength);
    }

    public static void main(String[] args) {
        System.out.println(longestSubstring("abcabcbb"));
        System.out.println(longestSubstring("bbbbb"));
        System.out.println(longestSubstring("pwwkew"));
    }

    /*
     * Pattern: variable-size sliding window.
     * The set contains exactly the characters in the current valid window.
     * When the new character repeats, remove characters from the left until
     * its previous occurrence is gone. Then add the new character.
     * Use while, not if: removing only one character may leave the duplicate.
     *
     * Dry run: s = "abba"
     * right   Character   Action                           left   Window   Best
     * 0       a           Add a                            0      a        1
     * 1       b           Add b                            0      ab       2
     * 2       b           Remove a, remove b, then add b    2      b        2
     * 3       a           Add a                            2      ba       2
     * Return "ab": bestStart = 0, maximumLength = 2.
     * Only update bestStart for a strictly longer window, keeping the first tie.
     *
     * Edge cases:
     * "" -> ""; "a" -> "a"; "bbbbb" -> "b"; "abc" -> "abc".
     * "pwwkew" -> "wke": it is contiguous; "pwke" is not.
     * " " -> " "; "a a" -> "a ": spaces are not skipped.
     * "Aa" -> "Aa": comparison is case-sensitive.
     *
     * Expected time: O(n), where n is the string length.
     * right visits each character once; left also moves forward at most n times.
     * The nested while loop does not restart left, so total work is O(n),
     * assuming efficient HashSet operations.
     *
     * Extra space: O(min(n, alphabet size)), excluding the returned substring.
     * The set stores only distinct characters in the current window.
     * Creating the final Java substring uses O(L) time and output space,
     * where L is the returned substring length.
     * Java char represents a UTF-16 code unit; this is not code-point processing.
     */
}
