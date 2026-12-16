import java.util.Objects;

/**
 * Problem: Valid Palindrome (LeetCode 125).
 * Given a non-null printable ASCII string, return whether it reads the same
 * forward and backward, ignoring non-alphanumeric characters and letter case.
 * An empty string or a string without alphanumeric characters returns true.
 * Time: O(n). Extra space: O(n) for the call stack.
 */
public class Case07_ValidPalindrome {
    public static boolean isPalindromeRecursive(String text) {
        Objects.requireNonNull(text, "text must not be null");
        return isPalindrome(text, 0, text.length() - 1);
    }

    private static boolean isPalindrome(String text, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (!Character.isLetterOrDigit(text.charAt(left))) {
            return isPalindrome(text, left + 1, right);
        }
        if (!Character.isLetterOrDigit(text.charAt(right))) {
            return isPalindrome(text, left, right - 1);
        }

        char leftCharacter = Character.toLowerCase(text.charAt(left));
        char rightCharacter = Character.toLowerCase(text.charAt(right));

        if (leftCharacter != rightCharacter) {
            return false;
        }

        boolean remainingIsPalindrome = isPalindrome(text, left + 1, right - 1);
        return remainingIsPalindrome;
    }

    public static void main(String[] args) {
        System.out.println(isPalindromeRecursive("A man, a plan, a canal: Panama"));
        System.out.println(isPalindromeRecursive("race a car"));
    }
}
