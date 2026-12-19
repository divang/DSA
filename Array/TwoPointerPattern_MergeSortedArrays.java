import java.util.Arrays;

/**
 * Problem: Merge Two Sorted Arrays
 *
 * Given two integer arrays sorted in non-decreasing order, return a new array
 * containing all values in sorted order. The inputs may contain duplicates
 * and negative values. Neither input is modified.
 *
 * Core concept:
 * Keep one pointer for each array. The smaller pointed-to value is the next
 * value to place in the result.
 *
 * Algorithm steps:
 * 1. Compare the values at the two pointers.
 * 2. Add the smaller value to the result and advance its pointer.
 * 3. Once either array is exhausted, append the other array's remaining values.
 *
 * Time: O(n + m). Extra space: O(n + m) for the returned array.
 * On equal values, take from the first array first.
 */
public class TwoPointerPattern_MergeSortedArrays {
    public static int[] merge(int[] first, int[] second) {
        int[] merged = new int[first.length + second.length];
        int firstIndex = 0;
        int secondIndex = 0;
        int mergedIndex = 0;

        while (firstIndex < first.length && secondIndex < second.length) {
            if (first[firstIndex] <= second[secondIndex]) {
                merged[mergedIndex++] = first[firstIndex++];
            } else {
                merged[mergedIndex++] = second[secondIndex++];
            }
        }

        while (firstIndex < first.length) {
            merged[mergedIndex++] = first[firstIndex++];
        }
        while (secondIndex < second.length) {
            merged[mergedIndex++] = second[secondIndex++];
        }

        return merged;
    }

    public static void main(String[] args) {
        int[] first = {1, 3, 5, 7};
        int[] second = {2, 3, 6, 8};
        System.out.println(Arrays.toString(merge(first, second)));
    }
}

/*
 * Visual dry run:
 * First:  [1, 3, 5, 7]       Second: [2, 3, 6, 8]
 *          ^                           ^
 *        i = 0                       j = 0
 *
 * Compare the values at i and j; advance the pointer for the value added.
 * If values are equal, take from First first.
 *
 * First[i]  Second[j]  Take       Merged result
 *     1          2       1        [1]
 *     3          2       2        [1, 2]
 *     3          3       3 First  [1, 2, 3]
 *     5          3       3 Second [1, 2, 3, 3]
 *     5          6       5        [1, 2, 3, 3, 5]
 *     7          6       6        [1, 2, 3, 3, 5, 6]
 *     7          8       7        [1, 2, 3, 3, 5, 6, 7]
 *   end          8       8        [1, 2, 3, 3, 5, 6, 7, 8]
 *
 * First is exhausted, so append the remaining values from Second.
 */
