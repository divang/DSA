/**
 * Problem: Return the factorial of a non-negative integer n.
 * 0! = 1. Accept n from 0 through 20, because 21! exceeds long's range.
 * Time: O(n). Extra space: O(1).
 */
public class Case02_Factorial_Iterative_way {
    public static long factorialIterative(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n must be between 0 and 20");
        }
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(factorialIterative(5));
    }
}
