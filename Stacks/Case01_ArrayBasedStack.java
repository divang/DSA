import java.util.NoSuchElementException;

/**
 * Fixed-capacity stack backed by an array. The last value pushed is the
 * first one popped (LIFO). The top is at index size - 1.
 * All operations take O(1) time. Storage is O(capacity).
 */
public class Case01_ArrayBasedStack {
    private final int[] elements;
    private int size;

    public Case01_ArrayBasedStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        elements = new int[capacity];
    }

    public void push(int value) {
        if (size == elements.length) {
            throw new IllegalStateException("The stack is full.");
        }
        elements[size++] = value;
    }

    public int pop() {
        int value = peek();
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The stack is empty.");
        }
        return elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        Case01_ArrayBasedStack stack = new Case01_ArrayBasedStack(2);
        stack.push(10);
        stack.push(20);
        System.out.println(stack.peek()); // 20
        System.out.println(stack.pop());  // 20
        System.out.println(stack.pop());  // 10
        System.out.println(stack.isEmpty()); // true
    }
}
