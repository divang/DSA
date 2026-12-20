/**
 * Problem: Find the Index of the First Occurrence in a String (LeetCode 28)
 *
 * Given text and pattern, return the first index where pattern occurs in text.
 * Return -1 if there is no match. An empty pattern matches at index 0.
 *
 * Example:
 * Input: text = "abababc", pattern = "ababc"
 * Output: 2
 *
 * Pattern: Brute-force substring search
 *   Try every possible start in text and compare the pattern from scratch.
 *   On a mismatch, slide the pattern one position right.
 *
 * n = text length, m = pattern length.
 * Time: O(n * m) worst case. Extra space: O(1).
 * Worst case: text = "aaaaaaaaab", pattern = "aaab". Almost every start
 * matches "aaa" before failing on 'b', so earlier comparisons are repeated.
 * Case07 (KMP) removes that repeated work.
 */
public class Case06_BruteForceSubstringSearchPattern_FindFirstOccurrence {
    public static int findFirstOccurrence(String text, String pattern) {
        for (int start = 0; start <= text.length() - pattern.length(); start++) {
            int matched = 0;

            while (matched < pattern.length()
                    && text.charAt(start + matched) == pattern.charAt(matched)) {
                matched++;
            }

            if (matched == pattern.length()) {
                return start;
            }
        }

        return -1;
    }

    /*
     * Dry run: text = "abababc", pattern = "ababc".
     * start   Result
     * 0       Match "abab", then text 'a' != pattern 'c'; slide to start 1.
     * 1       'b' != 'a'; slide to start 2.
     * 2       Match "ababc"; return 2.
     *
     * At start 0 we already knew text[2..3] = "ab", but brute force compares
     * those characters again at start 2. KMP reuses them instead.
     */
    public static void main(String[] args) {
        System.out.println(findFirstOccurrence("abababc", "ababc"));  // 2
        System.out.println(findFirstOccurrence("hello", "xyz"));      // -1
        System.out.println(findFirstOccurrence("abc", ""));           // 0
    }
}
