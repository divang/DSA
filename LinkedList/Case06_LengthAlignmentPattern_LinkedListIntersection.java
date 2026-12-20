/** Find the first shared node of two singly linked lists without cycles. */
public class Case06_LengthAlignmentPattern_LinkedListIntersection {
    // Time: O(m + n), Extra space: O(1).
    public static Node findIntersection(Node first, Node second) {
        int difference = length(first) - length(second);

        while (difference > 0) {
            first = first.next;
            difference--;
        }
        while (difference < 0) {
            second = second.next;
            difference++;
        }

        while (first != second) {
            first = first.next;
            second = second.next;
        }
        return first;
    }

    private static int length(Node head) {
        int length = 0;
        for (Node node = head; node != null; node = node.next) {
            length++;
        }
        return length;
    }

    public static void main(String[] args) {
        Node shared = Node.of(30, 40);
        Node first = Node.of(10, 20);
        first.next.next = shared;
        Node second = new Node(25);
        second.next = shared;

        System.out.println(findIntersection(first, second).value); // 30
        System.out.println(findIntersection(first, Node.of(30, 40))); // null
    }

    /*
     * Dry run: A = 10 -> 20 -> 30 -> 40, B = 25 -> 30 -> 40.
     * Both lists share the actual nodes 30 and 40, not just their values.
     * Lengths: 4 and 3. Advance A once: (20, 25).
     * Move both once: (30, 30). Same node reference, so return it.
     * If they never share a node, both pointers reach null together.
     */
}
