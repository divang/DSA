import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Singly linked list: each node stores a value and a link to the next node.
 * head and tail refer to the first and last nodes; both are null when empty.
 *
 * Indices are zero-based. Insertion accepts 0 through size. Removal accepts
 * 0 through size - 1. Removing from an empty end throws NoSuchElementException.
 *
 * Adding at either end and removing the first node take O(1) time.
 * Removing the last node takes O(n): we must find the node before tail.
 * Indexed operations and search take O(n) worst-case time.
 * Traversal takes O(n) time and returns an array of O(n) size.
 */
public class Case01_SinglyLinkedList {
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

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public void addAt(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        if (index == 0) {
            addFirst(value);
        } else if (index == size) {
            addLast(value);
        } else {
            Node previous = nodeAt(index - 1);
            Node node = new Node(value);
            node.next = previous.next;
            previous.next = node;
            size++;
        }
    }

    public int removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("The list is empty.");
        }
        int value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    public int removeLast() {
        if (tail == null) {
            throw new NoSuchElementException("The list is empty.");
        }
        return removeAt(size - 1);
    }

    public int removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        if (index == 0) {
            return removeFirst();
        }

        Node previous = nodeAt(index - 1);
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) {
            tail = previous;
        }
        size--;
        return removed.value;
    }

    public int indexOf(int value) {
        int index = 0;
        for (Node current = head; current != null; current = current.next) {
            if (current.value == value) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public int size() {
        return size;
    }

    public int[] toArray() {
        int[] values = new int[size];
        int index = 0;
        for (Node current = head; current != null; current = current.next) {
            values[index++] = current.value;
        }
        return values;
    }

    private Node nodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    public static void main(String[] args) {
        Case01_SinglyLinkedList list = new Case01_SinglyLinkedList();
        list.addLast(20);
        list.addLast(40);
        list.addFirst(10);
        list.addAt(2, 30);
        System.out.println("Forward: " + Arrays.toString(list.toArray()));
        System.out.println("Index of 30: " + list.indexOf(30));

        System.out.println("Removed at index 1: " + list.removeAt(1));
        System.out.println("Removed first: " + list.removeFirst());
        System.out.println("Removed last: " + list.removeLast());
        System.out.println("Remaining: " + Arrays.toString(list.toArray()));
    }

    /*
     * Dry run: insert 30 at index 2.
     * Before: 10 -> 20 -> 40 -> null
     * Set 30.next to 40 first, then set 20.next to 30.
     * After:  10 -> 20 -> 30 -> 40 -> null
     *
     * Remove at index 1: make 10.next skip 20 and point to 30.
     * To remove 40 from 30 -> 40, find 30 from head, set 30.next to null,
     * and make 30 the new tail.
     */
}
