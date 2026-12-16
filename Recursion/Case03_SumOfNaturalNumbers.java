/**
 * Problem: Return the sum of the first n natural numbers: 1 + 2 + ... + n.
 * n must be non-negative. For n = 0, return 0.
 * Time: O(n). Extra space: O(n) for the call stack.
 */
public class Case03_SumOfNaturalNumbers {
    public static long sumRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0) {
            return 0;
        }

        return n + sumRecursive(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Recursive: " + sumRecursive(5));
    }
}
