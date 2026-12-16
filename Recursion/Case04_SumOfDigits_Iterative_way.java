/**
 * Problem: Return the sum of an integer's digits, ignoring its sign.
 * Time: O(d), where d is the digit count. Extra space: O(1).
 */
public class Case04_SumOfDigits_Iterative_way {
    public static int sumIterative(int n) {
        int sum = 0;

        while (n != 0) {
            sum += Math.abs(n % 10);
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumIterative(1234));
    }
}
