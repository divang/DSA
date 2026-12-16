/**
 * Problem: Return the factorial of a non-negative integer n.
 * 0! = 1. Accept n from 0 through 20, because 21! exceeds long's range.
 * Time: O(n). Extra space: O(n) for the call stack.
 */
public class Case02_Factorial {
    public static long factorialRecursive(int n) {
        validateInput(n);
        if (n <= 1) {
            return 1;
        }

        return n * factorialRecursive(n - 1);
    }

    private static void validateInput(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n must be between 0 and 20");
        }
    }

    public static void main(String[] args) {
        System.out.println("Recursive: " + factorialRecursive(5));
    }
}
