import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Array-backed stack that doubles its capacity when full. It does not shrink.
 * Push takes amortized O(1) time (O(n) when resizing). Other operations take
 * O(1) time. Storage is O(capacity).
 */
public class Case02_DynamicArrayBasedStack {
    private int[] elements;
    private int size;

    public Case02_DynamicArrayBasedStack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        elements = new int[initialCapacity];
    }

    public void push(int value) {
        if (size == elements.length) {
            int newCapacity = (int) Math.min(2L * elements.length, Integer.MAX_VALUE);
            if (newCapacity == size) {
                throw new IllegalStateException("The stack has reached its maximum capacity.");
            }
            elements = Arrays.copyOf(elements, newCapacity);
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
        Case02_DynamicArrayBasedStack stack = new Case02_DynamicArrayBasedStack(1);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack.pop()); // 30
        System.out.println(stack.pop()); // 20
        System.out.println(stack.peek()); // 10
        System.out.println(stack.size()); // 1
    }
}
