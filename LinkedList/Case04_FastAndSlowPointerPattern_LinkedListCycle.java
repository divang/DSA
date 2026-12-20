/**
 * Detect whether a singly linked list contains a cycle (LeetCode 141).
 * A cycle exists when following next can bring you back to the same node.
 */
public class Case04_FastAndSlowPointerPattern_LinkedListCycle {
    // Time: O(length), Extra space: O(1).
    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Node head = Node.of(10, 20, 30, 40);
        System.out.println(hasCycle(head)); // false

        Node second = head.next;
        Node last = second.next.next;
        last.next = second;
        System.out.println(hasCycle(head)); // true
    }

    /*
     * Dry run: 10 -> 20 -> 30 -> 40, with 40.next pointing back to 20.
     * (slow, fast) starts at (10, 10).
     * Step 1: (20, 30). Step 2: (30, 20). Step 3: (40, 40).
     * Once both are in the loop, fast gains one step per iteration until
     * they meet. Compare node references, not the values stored in them.
     */
}
