import java.util.NoSuchElementException;

/**
 * Singly linked FIFO queue: enqueue at the tail and dequeue at the head.
 * All operations take O(1) time. Storage is O(n) for n values.
 */
public class Case03_LinkedListBasedQueue {
    private static class Node {
        private final int value;
        private Node next;

        private Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void enqueue(int value) {
        Node added = new Node(value);
        if (isEmpty()) {
            head = added;
        } else {
            tail.next = added;
        }
        tail = added;
        size++;
    }

    public int dequeue() {
        int value = peek();
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        Case03_LinkedListBasedQueue queue = new Case03_LinkedListBasedQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10
        System.out.println(queue.dequeue()); // 20
        queue.enqueue(30);
        System.out.println(queue.peek()); // 30
        System.out.println(queue.size()); // 1
    }
}
