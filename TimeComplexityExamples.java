import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

/**
 * Small, runnable examples of common time complexities.
 *
 * Compile and run:
 *   javac TimeComplexityExamples.java
 *   java TimeComplexityExamples
 */
public class TimeComplexityExamples {
    public static void main(String[] args) {
        int[] values = {4, 1, 7, 3};

        System.out.println("O(1), array access: " + constantTimeAccess(values, 2));
        System.out.println("O(log N), binary search index: "
                + binarySearch(new int[] {1, 3, 5, 7, 9}, 7));
        System.out.println("O(N), two-sum indices: "
                + java.util.Arrays.toString(twoSum(values, 8)));

        int[] sortable = {5, 2, 8, 1, 3};
        mergeSort(sortable);
        System.out.println("O(N log N), merge sort: "
                + java.util.Arrays.toString(sortable));
        System.out.println("O(N^2), number of pairs: " + countPairs(values));
        System.out.println("O(2^N), subsets of 4 items: " + countSubsets(4));
        System.out.println("O(N!), permutations of 4 items: "
                + countPermutations(new int[] {1, 2, 3, 4}, 0));
    }

    // O(1) time: the array index is accessed directly.
    public static int constantTimeAccess(int[] values, int index) {
        return values[index];
    }

    // O(1) time per operation: stack push and pop do not depend on stack size.
    public static int stackPushAndPop(int value) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(value);
        return stack.pop();
    }

    // O(log N) time: each comparison discards half of the remaining range.
    public static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sorted[middle] == target) {
                return middle;
            }
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    // O(N) expected time: each item is visited once; hash lookups are expected O(1).
    public static int[] twoSum(int[] values, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            int needed = target - values[i];
            if (indexByValue.containsKey(needed)) {
                return new int[] {indexByValue.get(needed), i};
            }
            indexByValue.put(values[i], i);
        }
        return new int[0];
    }

    // O(N log N) time: the array is split into log N levels of linear merges.
    public static void mergeSort(int[] values) {
        if (values.length < 2) {
            return;
        }
        mergeSort(values, new int[values.length], 0, values.length - 1);
    }

    private static void mergeSort(int[] values, int[] buffer, int low, int high) {
        if (low >= high) {
            return;
        }
        int middle = low + (high - low) / 2;
        mergeSort(values, buffer, low, middle);
        mergeSort(values, buffer, middle + 1, high);
        merge(values, buffer, low, middle, high);
    }

    private static void merge(int[] values, int[] buffer, int low, int middle, int high) {
        int left = low;
        int right = middle + 1;
        int next = low;

        while (left <= middle && right <= high) {
            buffer[next++] = values[left] <= values[right]
                    ? values[left++] : values[right++];
        }
        while (left <= middle) {
            buffer[next++] = values[left++];
        }
        while (right <= high) {
            buffer[next++] = values[right++];
        }
        System.arraycopy(buffer, low, values, low, high - low + 1);
    }

    // O(N^2) time: every unordered pair is examined once.
    public static long countPairs(int[] values) {
        long pairs = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                pairs++;
            }
        }
        return pairs;
    }

    // O(2^N) time: every item has two choices, include it or leave it out.
    public static long countSubsets(int itemCount) {
        if (itemCount < 0) {
            throw new IllegalArgumentException("itemCount must not be negative");
        }
        return countSubsetsFrom(0, itemCount);
    }

    private static long countSubsetsFrom(int index, int itemCount) {
        if (index == itemCount) {
            return 1;
        }
        return countSubsetsFrom(index + 1, itemCount)
                + countSubsetsFrom(index + 1, itemCount);
    }

    // O(N!) time: try each remaining value in each position.
    // O(N) auxiliary space is used by the recursion stack; swaps are in-place.
    public static long countPermutations(int[] values, int start) {
        if (start == values.length) {
            return 1;
        }
        long permutations = 0;
        for (int i = start; i < values.length; i++) {
            swap(values, start, i);
            permutations += countPermutations(values, start + 1);
            swap(values, start, i);
        }
        return permutations;
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }
}
