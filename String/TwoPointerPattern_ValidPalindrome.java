/**
 * Problem: Valid Palindrome (LeetCode 125)
 *
 * A palindrome reads the same forward and backward.
 * Given a string of printable ASCII characters, ignore non-alphanumeric
 * characters and compare letters without considering case.
 * Return true if the meaningful characters form a palindrome, otherwise false.
 *
 * Example:
 * Input: s = "A man, a plan, a canal: Panama"
 * Output: true
 */
public class TwoPointerPattern_ValidPalindrome {
    // Time: O(n), where n is the string length. Extra space: O(1).
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            } else {
                char leftCharacter = Character.toLowerCase(s.charAt(left));
                char rightCharacter = Character.toLowerCase(s.charAt(right));

                if (leftCharacter != rightCharacter) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("race a car"));
        System.out.println(isPalindrome(" "));
        System.out.println(isPalindrome("0P"));
    }

    /*
     * Dry run: s = "A,b:a"
     *
     * left   right   Characters   Action
     * 0      4       A / a        Match ignoring case; left = 1, right = 3
     * 1      3       , / :        Skip left comma; left = 2
     * 2      3       b / :        Skip right colon; right = 2
     * 2      2       b / b        Pointers meet; return true
     *
     * Edge cases:
     * " " or "!!!" -> true: no alphanumeric characters to compare.
     * "a" -> true: one character.
     * "0P" -> false: digits count, and '0' is not 'p'.
     * "" -> true: the method also handles an empty string.
     *
     * Time: O(n), where n is the string length.
     * Each pointer moves inward only; each character is processed O(1) times.
     *
     * Extra space: O(1).
     * Only pointers and two characters are stored.
     * No cleaned string is built.
     *
     * Manual equivalent of Character.isLetterOrDigit(ch) for ASCII input:
     *
     * Time: O(1) - a fixed number of character comparisons.
     * Extra space: O(1) - no arrays or other additional storage.
     * public static boolean isAsciiLetterOrDigit(char ch) {
     *     return (ch >= 'a' && ch <= 'z')
     *             || (ch >= 'A' && ch <= 'Z')
     *             || (ch >= '0' && ch <= '9');
     * }
     *
     * 'a', 'Z', '5' -> true; ' ', ',', ':' -> false.
     * Unlike this ASCII-only example, Java's built-in method also recognizes
     * Unicode letters and digits.
     *
     * Manual equivalent of Character.toLowerCase(ch) for ASCII input:
     *
     * Time: O(1). Extra space: O(1).
     * public static char toAsciiLowerCase(char ch) {
     *     if (ch >= 'A' && ch <= 'Z') {
     *         return (char) (ch + ('a' - 'A'));
     *     }
     *     return ch;
     * }
     *
     * 'A' -> 'a'; 'Z' -> 'z'; 'b', '5', ':' stay unchanged.
     * ASCII lowercase letters are 32 positions after uppercase letters.
     * Java's built-in method also handles Unicode lowercase mappings.
     */
}
