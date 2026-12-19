import java.util.Arrays;

/*
 * Core concept: Use insertion sort on values a gap apart so large moves can
 * happen early, then finish with ordinary insertion sort (gap 1).
 *
 * Algorithm steps:
 * 1. Start with a gap of half the array length.
 * 2. Insert each value into its gap-spaced group, shifting larger values right.
 * 3. Halve the gap and repeat until the gap-1 pass is complete.
 *
 * Pros: Sorts in place with O(1) extra space; large gaps move misplaced values early.
 * Cons: Not stable; time depends on the gaps. Halving gaps can take O(n^2) time.
 */
public class Case08_ShellSort {
    public static void sort(int[] nums) {
        for (int gap = nums.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < nums.length; i++) {
                int current = nums[i];
                int position = i;
                while (position >= gap && nums[position - gap] > current) {
                    nums[position] = nums[position - gap];
                    position -= gap;
                }
                nums[position] = current;
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 2, 4};
        sort(nums);
        System.out.println(Arrays.toString(nums));
    }
}

/*
 * Visual dry run: start [5, 3, 8, 2, 4].
 * Gap 2: indices 0, 2, 4 form [5, 8, 4] -> [4, 5, 8].
 *        indices 1, 3 form    [3, 2]    -> [2, 3].
 *        Keep each group in its own slots: [4, 2, 5, 3, 8].
 * Gap 1: use ordinary insertion sort.
 *        Move 2 before 4:     [2, 4, 5, 3, 8]
 *        Move 3 before 4, 5:  [2, 3, 4, 5, 8]
 */
