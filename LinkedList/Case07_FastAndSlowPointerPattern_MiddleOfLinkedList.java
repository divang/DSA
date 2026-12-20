/**
 * Find the middle of a singly linked list without a cycle.
 * Return the second middle for an even length, or null for an empty list.
 */
public class Case07_FastAndSlowPointerPattern_MiddleOfLinkedList {
    // Time: O(n), Extra space: O(1).
    public static Node middleNode(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        System.out.println(middleNode(Node.of(10, 20, 30, 40, 50)).value); // 30
        System.out.println(middleNode(Node.of(10, 20, 30, 40)).value);     // 30
        System.out.println(middleNode(null)); // null
    }

    /*
     * Dry run: 10 -> 20 -> 30 -> 40 -> 50 -> null.
     * (slow, fast): (10, 10) -> (20, 30) -> (30, 50).
     * Fast cannot take another two steps, so return slow at 30.
     * With only four nodes, fast reaches null on the second iteration,
     * and slow is at 30, the second middle.
     */
}
