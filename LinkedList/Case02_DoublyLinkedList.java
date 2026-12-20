import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Doubly linked list: each node can point to both its next and previous node.
 * Follow next from head to go forward, or prev from tail to go backward.
 *
 * Indices are zero-based. Insertion accepts 0 through size. Removal accepts
 * 0 through size - 1. Removing from an empty end throws NoSuchElementException.
 *
 * Adding and removing at either end take O(1) time.
 * Indexed operations and search take O(n) worst-case time.
 * Either traversal takes O(n) time and returns an array of O(n) size.
 */
public class Case02_DoublyLinkedList {
    private static class Node {
        private final int value;
        private Node prev;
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
        if (head == null) {
            tail = node;
        } else {
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        node.prev = tail;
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
            Node next = nodeAt(index);
            Node previous = next.prev;
            Node node = new Node(value);
            node.prev = previous;
            node.next = next;
            previous.next = node;
            next.prev = node;
            size++;
        }
    }

    public int removeFirst() {
        return unlink(head);
    }

    public int removeLast() {
        return unlink(tail);
    }

    public int removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }
        return unlink(nodeAt(index));
    }

    private int unlink(Node node) {
        if (node == null) {
            throw new NoSuchElementException("The list is empty.");
        }
        if (node.prev == null) {
            head = node.next;
        } else {
            node.prev.next = node.next;
        }
        if (node.next == null) {
            tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
        size--;
        return node.value;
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

    public int[] toReverseArray() {
        int[] values = new int[size];
        int index = 0;
        for (Node current = tail; current != null; current = current.prev) {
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
        Case02_DoublyLinkedList list = new Case02_DoublyLinkedList();
        list.addLast(20);
        list.addLast(40);
        list.addFirst(10);
        list.addAt(2, 30);
        System.out.println("Forward: " + Arrays.toString(list.toArray()));
        System.out.println("Index of 30: " + list.indexOf(30));

        System.out.println("Removed at index 1: " + list.removeAt(1));
        System.out.println("Backward: " + Arrays.toString(list.toReverseArray()));
        System.out.println("Removed first: " + list.removeFirst());
        System.out.println("Removed last: " + list.removeLast());
        System.out.println("Remaining: " + Arrays.toString(list.toArray()));
    }

    /*
     * Dry run: insert 30 at index 2.
     * Before: 10 <-> 20 <-> 40
     * Set 30.prev to 20 and 30.next to 40.
     * Then set 20.next and 40.prev to 30.
     * After:  10 <-> 20 <-> 30 <-> 40
     *
     * Remove at index 1: set 10.next to 30 and 30.prev to 10.
     * To remove 40, tail.prev points straight to 30: no scan from head.
     */
}
