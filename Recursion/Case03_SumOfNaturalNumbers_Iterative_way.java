/**
 * Problem: Return the sum of the first n natural numbers: 1 + 2 + ... + n.
 * n must be non-negative. For n = 0, return 0.
 * Time: O(n). Extra space: O(1).
 */
public class Case03_SumOfNaturalNumbers_Iterative_way {
    public static long sumIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += i + 1;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumIterative(5));
    }
}
