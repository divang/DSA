import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Return whether a string containing only (), [] and {} is balanced.
 * Each closing bracket must match the most recent unmatched opening bracket.
 * For example, "([])" is valid and "([)]" is not. The empty string is valid.
 */
public class Case04_MatchingPattern_ValidParentheses {
    // Time: O(n). Extra space: O(n).
    public static boolean isValid(String brackets) {
        Deque<Character> expectedClosings = new ArrayDeque<>();
        for (int i = 0; i < brackets.length(); i++) {
            char bracket = brackets.charAt(i);
            switch (bracket) {
                case '(':
                    expectedClosings.push(')');
                    break;
                case '[':
                    expectedClosings.push(']');
                    break;
                case '{':
                    expectedClosings.push('}');
                    break;
                default:
                    if (expectedClosings.isEmpty() || expectedClosings.pop() != bracket) {
                        return false;
                    }
            }
        }
        return expectedClosings.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("([]){}")); // true
        System.out.println(isValid("([)]"));   // false
        System.out.println(isValid("("));      // false
        System.out.println(isValid(""));       // true
    }
}
