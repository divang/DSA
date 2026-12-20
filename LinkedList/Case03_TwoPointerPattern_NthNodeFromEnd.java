/**
 * Find the nth node from the end of a list without a cycle.
 * n = 1 means the last node. An n outside the list's length is invalid.
 */
public class Case03_TwoPointerPattern_NthNodeFromEnd {
    // Time: O(length), Extra space: O(1).
    public static Node nthFromEnd(Node head, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive.");
        }

        Node fast = head;
        for (int i = 0; i < n; i++) {
            if (fast == null) {
                throw new IllegalArgumentException("n exceeds the list length.");
            }
            fast = fast.next;
        }

        Node slow = head;
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        Node head = Node.of(10, 20, 30, 40, 50);
        System.out.println(nthFromEnd(head, 2).value); // 40
    }

    /*
     * Dry run: 10 -> 20 -> 30 -> 40 -> 50 -> null, n = 2.
     * Give fast a two-step lead: (slow, fast) = (10, 30).
     * Move both: (20, 40) -> (30, 50) -> (40, null).
     * At null, slow is two steps from null, so it is the second node from the end.
     */
}
