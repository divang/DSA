import java.util.NoSuchElementException;

/**
 * Fixed-capacity FIFO queue. The head is the next element to remove, and
 * the tail is the next slot to fill. Both wrap back to index 0.
 * All operations take O(1) time. Storage is O(capacity).
 */
public class Case01_CircularArrayBasedQueue {
    private final int[] elements;
    private int head;
    private int tail;
    private int size;

    public Case01_CircularArrayBasedQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        elements = new int[capacity];
    }

    public void enqueue(int value) {
        if (size == elements.length) {
            throw new IllegalStateException("The queue is full.");
        }
        elements[tail] = value;
        tail++;
        if (tail == elements.length) {
            tail = 0;
        }
        size++;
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
        Case01_CircularArrayBasedQueue queue = new Case01_CircularArrayBasedQueue(2);
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10
        queue.enqueue(30);
        System.out.println(queue.dequeue()); // 20
        System.out.println(queue.dequeue()); // 30
        System.out.println(queue.isEmpty()); // true
    }
}

/*
 * Dry run: After adding 10 and 20, tail wraps to index 0. Removing 10 frees
 * that slot for 30. The physical array is now [30, 20], but head is at
 * index 1, so the dequeue order is 20, then 30.
 */
