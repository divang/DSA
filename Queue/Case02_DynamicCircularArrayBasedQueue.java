import java.util.NoSuchElementException;

/**
 * Circular FIFO queue that doubles its capacity when full. It does not shrink.
 * Enqueue takes amortized O(1) time (O(n) when resizing). Other operations
 * take O(1) time. Storage is O(capacity).
 */
public class Case02_DynamicCircularArrayBasedQueue {
    private int[] elements;
    private int head;
    private int tail;
    private int size;

    public Case02_DynamicCircularArrayBasedQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        elements = new int[initialCapacity];
    }

    public void enqueue(int value) {
        if (size == elements.length) {
            grow();
        }
        elements[tail] = value;
        tail++;
        if (tail == elements.length) {
            tail = 0;
        }
        size++;
    }

    private void grow() {
        int newCapacity = (int) Math.min(2L * elements.length, Integer.MAX_VALUE);
        if (newCapacity == elements.length) {
            throw new IllegalStateException("The queue has reached its maximum capacity.");
        }

        int[] expanded = new int[newCapacity];
        // Copy from head to the old array's end, then copy the wrapped portion.
        int firstLength = elements.length - head;
        System.arraycopy(elements, head, expanded, 0, firstLength);
        System.arraycopy(elements, 0, expanded, firstLength, size - firstLength);
        elements = expanded;
        head = 0;
        tail = size;
    }

    public int dequeue() {
        int value = peek();
        head++;
        if (head == elements.length) {
            head = 0;
        }
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
        return elements[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        Case02_DynamicCircularArrayBasedQueue queue = new Case02_DynamicCircularArrayBasedQueue(2);
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10
        queue.enqueue(30);
        queue.enqueue(40); // grows while the queue is wrapped
        System.out.println(queue.dequeue()); // 20
        System.out.println(queue.dequeue()); // 30
        System.out.println(queue.dequeue()); // 40
    }
}

/*
 * Dry run: Before adding 40, the physical array is [30, 20] and head is 1.
 * Resize copies 20, then 30, and writes 40 after them in the new array.
 * The logical queue is [20, 30, 40], with head = 0 and tail = 3.
 */
