import java.util.NoSuchElementException;

/**
 * Stack backed by a singly linked list. The head is the top, so push and
 * pop do not require traversing the list.
 * All operations take O(1) time. Storage is O(n) for n values.
 */
public class Case03_LinkedListBasedStack {
    private static class Node {
        private final int value;
        private final Node next;

        private Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node top;
    private int size;

    public void push(int value) {
        top = new Node(value, top);
        size++;
    }

    public int pop() {
        int value = peek();
        top = top.next;
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The stack is empty.");
        }
        return top.value;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        Case03_LinkedListBasedStack stack = new Case03_LinkedListBasedStack();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());  // 20
        System.out.println(stack.peek()); // 10
        System.out.println(stack.pop());  // 10
        System.out.println(stack.isEmpty()); // true
    }
}
