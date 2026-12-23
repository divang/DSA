import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Implement Queue using Stacks (LeetCode 232).
 * Use only stack operations to implement FIFO push, pop, peek, and empty.
 * Push, pop, and peek take amortized O(1) time; moving elements costs O(n)
 * when the outgoing stack is empty. Storage is O(n).
 */
public class Case04_TwoStackPattern_ImplementQueue {
    private final Deque<Integer> incoming = new ArrayDeque<>();
    private final Deque<Integer> outgoing = new ArrayDeque<>();

    public void push(int value) {
        incoming.push(value);
    }

    public int pop() {
        moveIfNeeded();
        return outgoing.pop();
    }

    public int peek() {
        moveIfNeeded();
        return outgoing.element();
    }

    public boolean empty() {
        return incoming.isEmpty() && outgoing.isEmpty();
    }

    private void moveIfNeeded() {
        if (outgoing.isEmpty()) {
            while (!incoming.isEmpty()) {
                outgoing.push(incoming.pop());
            }
        }
    }

    public static void main(String[] args) {
        Case04_TwoStackPattern_ImplementQueue queue = new Case04_TwoStackPattern_ImplementQueue();
        queue.push(1);
        queue.push(2);
        System.out.println(queue.pop()); // 1
        queue.push(3);
        System.out.println(queue.peek()); // 2
        System.out.println(queue.pop()); // 2
        System.out.println(queue.pop()); // 3
        System.out.println(queue.empty()); // true
    }
}

/*
 * Dry run: Push 1 and 2. The first pop reverses [2, 1] into [1, 2]
 * (top first) and returns 1. Pushing 3 does not displace 2, which is still
 * on the outgoing stack. Only after 2 is removed can 3 be moved across.
 */
