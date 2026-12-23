import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Sort an integer stack so that popping returns values from
 * smallest to largest. Use only one temporary stack, with no arrays
 * or recursion. Leave the sorted values in the original stack.
 *
 * Algorithm:
 * 1. Pop a value from the original stack.
 * 2. Move any larger values from the top of the temporary stack back
 *    to the original. This makes room to insert the value in order.
 * 3. Push the value onto the temporary stack and repeat until the
 *    original is empty. The temporary stack now has the largest on top.
 * 4. Move everything back to the original to put the smallest on top.
 */
public class Case08_AuxiliaryStackPattern_SortStack {
    // Worst-case time: O(n^2). Extra space: O(n) for the temporary stack.
    public static void sortStack(Deque<Integer> stack) {
        Deque<Integer> temp = new ArrayDeque<>();

        while (!stack.isEmpty()) {
            int value = stack.pop();
            while (!temp.isEmpty() && temp.peek() > value) {
                stack.push(temp.pop());
            }
            temp.push(value);
        }

        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(2);
        stack.push(1);
        stack.push(3);
        sortStack(stack);
        System.out.println(stack); // [1, 2, 3]

        stack.clear();
        stack.push(2);
        stack.push(-1);
        stack.push(2);
        stack.push(0);
        sortStack(stack);
        System.out.println(stack); // [-1, 0, 2, 2]

        stack.clear();
        sortStack(stack);
        System.out.println(stack); // []
    }
}

/*
 * Dry run: Both stacks are shown top first.
 * Action                              Original     Temp
 * Start                               [3, 1, 2]    []
 * Pop 3 and push it onto temp         [1, 2]       [3]
 * Pop 1, move 3 back, then push 1     [3, 2]       [1]
 * Pop 3 and push it onto temp         [2]          [3, 1]
 * Pop 2, move 3 back, then push 2     [3]          [2, 1]
 * Pop 3 and push it onto temp         []           [3, 2, 1]
 * Move 3, 2, and 1 back in order      [1, 2, 3]    []
 */
