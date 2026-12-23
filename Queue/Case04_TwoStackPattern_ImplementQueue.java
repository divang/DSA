import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * Problem: Implement Queue using Stacks (LeetCode 232).
 * Use only stack operations to implement FIFO push, pop, peek, and empty.
 *
 * Algorithm:
 * 1. Keep two stacks: incoming for new items and outgoing for items ready
 *    to leave the queue.
 * 2. On push, put the new item on incoming.
 * 3. Before pop or peek, check outgoing. If it is empty, move all items
 *    from incoming to outgoing. This reverses their order so the oldest
 *    item is on top. If outgoing still has items, leave them in front.
 * 4. For pop, remove the top of outgoing. For peek, read it without removing it.
 * 5. The queue is empty only when both stacks are empty.
 *
 * Each item moves between stacks at most once, so push, pop, and peek
 * take amortized O(1) time, even though one transfer can take O(n).
 * Storage is O(n).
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
        if (outgoing.isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
        return outgoing.peek();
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
 * Dry run: Both stacks are shown top first.
 * Action                         Incoming    Outgoing    Returns
 * Start                          []          []          -
 * push(1)                        [1]         []          -
 * push(2)                        [2, 1]      []          -
 * pop(): move 2 to outgoing      [1]         [2]         -
 *        move 1 to outgoing      []          [1, 2]      -
 *        pop from outgoing       []          [2]         1
 * push(3)                        [3]         [2]         -
 * peek()                         [3]         [2]         2
 * pop()                          [3]         []          2
 * pop(): move 3 to outgoing      []          [3]         -
 *        pop from outgoing       []          []          3
 * empty()                        []          []          true
 *
 * Moving the items reverses their order, putting the oldest item on top.
 * Only move items when outgoing is empty; otherwise, newer items like 3
 * would be placed ahead of older items like 2.
 */
