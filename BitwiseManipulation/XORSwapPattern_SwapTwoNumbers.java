/**
 * Swap two integer variables using XOR, without a temporary variable.
 *
 * Example: a = 5, b = 9 -> a = 9, b = 5.
 */
public class XORSwapPattern_SwapTwoNumbers {
    public static void main(String[] args) {
        int a = 5;
        int b = 9;

        System.out.println("Before: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After: a = " + a + ", b = " + b);
    }

    /*
     * Pattern: XOR cancellation.
     * x ^ x = 0 and x ^ 0 = x.
     *
     * Let A and B mean the original values:
     * a = a ^ b -> a holds A ^ B.
     * b = a ^ b -> b holds (A ^ B) ^ B = A.
     * a = a ^ b -> a holds (A ^ B) ^ A = B.
     *
     * Dry run:
     * Step        a (binary)   b (binary)   a (decimal)   b (decimal)
     * Initially   0101         1001         5             9
     * a = a ^ b   1100         1001         12            9
     * b = a ^ b   1100         0101         12            5
     * a = a ^ b   1001         0101         9             5
     *
     * Only the lowest four bits are shown; Java int has 32 bits.
     * Equal values, zero and negative integers also work for distinct variables.
     * Do not apply this to the same storage location, such as arr[i] and arr[i]:
     * the first XOR would erase that value by setting it to zero.
     *
     * Java passes primitive arguments by value, so moving these steps into
     * swap(int a, int b) would not swap the caller's variables.
     * This is a learning exercise; a temporary variable is clearer in normal code.
     *
     * Time: O(1). Three XOR operations.
     * Extra space: O(1). No temporary swap variable.
     */
}
