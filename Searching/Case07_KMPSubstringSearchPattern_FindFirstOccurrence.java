/**
 * Problem: Find the Index of the First Occurrence in a String (LeetCode 28)
 *
 * Given text and pattern, return the first index where pattern occurs in text.
 * Return -1 if there is no match. Characters must match exactly.
 * An empty pattern matches at index 0.
 *
 * Example:
 * Input: text = "abababc", pattern = "ababc"
 * Output: 2
 *
 * Improves Case06 (brute force, O(n * m)) by never moving the text index
 * backward. Time: O(n + m). Extra space: O(m).
 */
public class Case07_KMPSubstringSearchPattern_FindFirstOccurrence {
    // Time: O(n + m). Extra space: O(m).
    public static int findFirstOccurrenceKMP(String text, String pattern) {
        if (pattern.isEmpty()) {
            return 0;
        }
        if (pattern.length() > text.length()) {
            return -1;
        }

        int[] lps = buildLPS(pattern);
        int textIndex = 0;
        int patternIndex = 0;

        while (textIndex < text.length()) {
            if (text.charAt(textIndex) == pattern.charAt(patternIndex)) {
                textIndex++;
                patternIndex++;

                if (patternIndex == pattern.length()) {
                    return textIndex - patternIndex;
                }
            } else if (patternIndex > 0) {
                patternIndex = lps[patternIndex - 1];
            } else {
                textIndex++;
            }
        }

        return -1;
    }

    // Time: O(m). Extra space: O(m) for the returned LPS array.
    private static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int prefixLength = 0;
        int index = 1;

        while (index < pattern.length()) {
            if (pattern.charAt(index) == pattern.charAt(prefixLength)) {
                prefixLength++;
                lps[index] = prefixLength;
                index++;
            } else if (prefixLength > 0) {
                prefixLength = lps[prefixLength - 1];
            } else {
                lps[index] = 0;
                index++;
            }
        }

        return lps;
    }

    public static void main(String[] args) {
        String text = "abababc";
        String pattern = "ababc";
        System.out.println(findFirstOccurrenceKMP(text, pattern));
    }

    /*
     * KMP: reuse previous matches instead of comparing them again.
     * LPS means longest proper prefix that is also a suffix.
     * "Proper" excludes the whole substring itself.
     *
     * LPS construction for pattern = "ababc":
     * index   Character   LPS   Reason
     * 0       a           0     No non-empty proper prefix/suffix.
     * 1       b           0     "ab" has no matching prefix/suffix.
     * 2       a           1     "aba" starts and ends with "a".
     * 3       b           2     "abab" starts and ends with "ab".
     * 4       c           0     No matching prefix/suffix.
     *
     * Step-by-step buildLPS:
     * Start: lps = [0, 0, 0, 0, 0], index = 1, prefixLength = 0.
     * index/prefixLength below are their values BEFORE each comparison.
     *
     * Step   index   prefixLength   Compared   Action                       LPS after
     * 1      1       0              b / a      Mismatch; lps[1]=0; index=2   [0,0,0,0,0]
     * 2      2       0              a / a      Match; prefix=1; index=3      [0,0,1,0,0]
     * 3      3       1              b / b      Match; prefix=2; index=4      [0,0,1,2,0]
     * 4      4       2              c / a      Mismatch; prefix=lps[1]=0     [0,0,1,2,0]
     * 5      4       0              c / a      Mismatch; lps[4]=0; index=5   [0,0,1,2,0]
     *
     * In match rows, store prefixLength in lps[index] before advancing index.
     * In step 4, index stays at 4: retry 'c' against the shorter prefix.
     *
     * Second LPS example, where a fallback keeps part of the match:
     * pattern = "aabaaab"   (indices 0..6: a a b a a a b)
     * Compared = pattern[index] / pattern[prefixLength].
     *
     * Step   index   prefixLength   Compared   Action                       LPS after
     * 1      1       0              a / a      Match; prefix=1; index=2      [0,1,0,0,0,0,0]
     * 2      2       1              b / a      Mismatch; prefix=lps[0]=0     [0,1,0,0,0,0,0]
     * 3      2       0              b / a      Mismatch; lps[2]=0; index=3   [0,1,0,0,0,0,0]
     * 4      3       0              a / a      Match; prefix=1; index=4      [0,1,0,1,0,0,0]
     * 5      4       1              a / a      Match; prefix=2; index=5      [0,1,0,1,2,0,0]
     * 6      5       2              a / b      Mismatch; prefix=lps[1]=1     [0,1,0,1,2,0,0]
     * 7      5       1              a / a      Match; prefix=2; index=6      [0,1,0,1,2,2,0]
     * 8      6       2              b / b      Match; prefix=3; index=7      [0,1,0,1,2,2,3]
     *
     * Step 6 is the key fallback. The current prefix "aa" cannot be extended
     * by 'a' (it expected 'b'). Instead of restarting from 0, it falls back to
     * lps[1] = 1: the shorter prefix "a" is still a suffix of "aabaa", so only
     * one more comparison is needed.
     *
     * Final lookup table used by search:
     * Pattern index:  0  1  2  3  4
     * Character:      a  b  a  b  c
     * LPS:            0  0  1  2  0
     *
     * Final LPS table: each column corresponds to a character in "ababc".
     * +---------------+---+---+---+---+---+
     * | Pattern index | 0 | 1 | 2 | 3 | 4 |
     * +---------------+---+---+---+---+---+
     * | Character     | a | b | a | b | c |
     * | LPS length    | 0 | 0 | 1 | 2 | 0 |
     * +---------------+---+---+---+---+---+
     * For example, column 3 describes "abab": prefix/suffix "ab" has length 2.
     *
     * Step-by-step KMP search: text = "abababc", pattern = "ababc".
     * i = textIndex; j = patternIndex. Values are BEFORE each comparison.
     *
     * Step   i   j   Compared   Action                              Next i,j
     * 1      0   0   a / a      Match; advance both                  1,1
     * 2      1   1   b / b      Match; advance both                  2,2
     * 3      2   2   a / a      Match; advance both                  3,3
     * 4      3   3   b / b      Match; advance both                  4,4
     * 5      4   4   a / c      Mismatch; j=lps[j-1]=lps[3]=2        4,2
     * 6      4   2   a / a      Match; advance both                  5,3
     * 7      5   3   b / b      Match; advance both                  6,4
     * 8      6   4   c / c      Match; j=5 means full match          7,5
     *
     * Return i - j = 7 - 5 = 2.
     *
     * Final match table: pattern "ababc" starts at text index 2.
     * +---------------+---+---+---+---+---+---+---+
     * | Text index    | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
     * +---------------+---+---+---+---+---+---+---+
     * | Text char     | a | b | a | b | a | b | c |
     * | Pattern char  |   |   | a | b | a | b | c |
     * | Pattern index |   |   | 0 | 1 | 2 | 3 | 4 |
     * +---------------+---+---+---+---+---+---+---+
     *
     * LPS is not searched for text characters; it supplies the next pattern
     * index after a mismatch. Use lps[j - 1], since j characters matched.
     *
     * Alignment after step 5:
     * Text:       a b a b a b c
     * Pattern:        a b a b c
     *                 ---       The first "ab" is already known to match.
     *
     * The previously matched "abab" ends with "ab", so two pattern characters
     * remain matched. Do not advance textIndex when falling back through LPS.
     * LPS construction uses the same idea to reuse shorter prefix matches.
     *
     * Edge cases:
     * Empty pattern -> 0 (also when text is empty).
     * Empty text with a non-empty pattern -> -1.
     * Pattern longer than text or absent -> -1.
     * Repeated/overlapping matches -> return the first starting index.
     * Case, spaces, and punctuation are compared exactly.
     *
     * n = text length; m = pattern length.
     * KMP: O(n + m) time, O(m) extra space.
     * Build LPS in O(m); search in O(n).
     * The text pointer never moves backward. Pattern fallbacks undo earlier
     * advances, so the total number of search steps is O(n), not O(n * m).
     * Only the LPS array and a few indices are stored.
     */
}
