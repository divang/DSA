import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Implement a stack that also returns its current minimum.
 * Push takes amortized O(1) time; pop, peek and getMin take O(1).
 * Storage is O(n).
 */
public class Case05_AuxiliaryStackPattern_MinStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> minima = new ArrayDeque<>();

    public void push(int value) {
        values.push(value);
        if (minima.isEmpty() || value <= minima.element()) {
            minima.push(value);
        }
    }

    public int pop() {
        int value = values.pop();
        if (value == minima.element()) {
            minima.pop();
        }
        return value;
    }

    public int peek() {
        return values.element();
    }

    public int getMin() {
        return minima.element();
    }

    public static void main(String[] args) {
        Case05_AuxiliaryStackPattern_MinStack stack = new Case05_AuxiliaryStackPattern_MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(2);
        stack.push(6);
        System.out.println(stack.getMin()); // 2
        stack.pop(); // removes 6; minimum stays 2
        stack.pop(); // removes one 2; another 2 is still present
        System.out.println(stack.getMin()); // 2
        stack.pop(); // removes 8; minimum stays 2
        stack.pop(); // removes the other 2
        System.out.println(stack.getMin()); // 5
    }
}

/*
 * Dry run:
 * Operation   Values stack (top first)   Minima stack (top first)   Result
 * push(5)     [5]                        [5]
 * push(2)     [2, 5]                     [2, 5]
 * push(8)     [8, 2, 5]                  [2, 5]
 * push(2)     [2, 8, 2, 5]               [2, 2, 5]
 * push(6)     [6, 2, 8, 2, 5]            [2, 2, 5]
 * getMin()    [6, 2, 8, 2, 5]            [2, 2, 5]                 2
 * pop()       [2, 8, 2, 5]               [2, 2, 5]                 removes 6
 * pop()       [8, 2, 5]                  [2, 5]                    removes one 2
 * getMin()    [8, 2, 5]                  [2, 5]                    2
 * pop()       [2, 5]                     [2, 5]                    removes 8
 * pop()       [5]                        [5]                       removes last 2
 * getMin()    [5]                        [5]                       5
 */
