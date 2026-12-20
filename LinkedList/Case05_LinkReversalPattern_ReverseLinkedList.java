/** Reverse a singly linked list without a cycle in place (LeetCode 206). */
public class Case05_LinkReversalPattern_ReverseLinkedList {
    // Time: O(length), Extra space: O(1).
    public static Node reverseList(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    public static void main(String[] args) {
        Node head = Node.of(10, 20, 30);
        head = reverseList(head);
        for (Node node = head; node != null; node = node.next) {
            System.out.print(node.value + " -> ");
        }
        System.out.println("null"); // 30 -> 20 -> 10 -> null
    }

    /*
     * Dry run: 10 -> 20 -> 30 -> null.
     * Save next before changing current.next, so we don't lose the rest.
     * Step 1: 10 -> null;            current = 20.
     * Step 2: 20 -> 10 -> null;      current = 30.
     * Step 3: 30 -> 20 -> 10 -> null; current = null.
     * previous points to 30, the new head.
     */
}
