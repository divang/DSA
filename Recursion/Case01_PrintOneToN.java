/**
 * Problem: Print the numbers from 1 to n, one number per line.
 * n must be non-negative. For n = 0, print nothing.
 * Time: O(n). Extra space: O(n) for the call stack.
 */
public class Case01_PrintOneToN {
    public static void printRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0) {
            return;
        }

        printRecursive(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) {
        System.out.println("Recursive:");
        printRecursive(5);
    }
}
