import java.util.Objects;

/**
 * Problem: Return whether a non-null integer array is sorted in non-decreasing
 * order. Equal adjacent values are allowed. Empty and single-element arrays
 * are sorted. Do not modify the array.
 * Time: O(n). Extra space: O(n) for the call stack.
 */
public class Case08_ArrayInSortedOrder {
    public static boolean isArrayInSortedOrder(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers must not be null");
        boolean isSorted = isSortedFromIndex(numbers, 0);
        return isSorted;
    }

    private static boolean isSortedFromIndex(int[] numbers, int index) {
        if (index >= numbers.length - 1) {
            return true;
        }
        if (numbers[index] > numbers[index + 1]) {
            return false;
        }

        boolean remainingIsSorted = isSortedFromIndex(numbers, index + 1);
        return remainingIsSorted;
    }

    public static void main(String[] args) {
        System.out.println(isArrayInSortedOrder(new int[] {1, 2, 2, 4}));
        System.out.println(isArrayInSortedOrder(new int[] {1, 3, 2, 4}));
    }
}
