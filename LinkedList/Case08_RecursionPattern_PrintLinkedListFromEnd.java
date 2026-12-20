import java.util.StringJoiner;

/** Print an acyclic singly linked list from tail to head without changing its links. */
public class Case08_RecursionPattern_PrintLinkedListFromEnd {
    // Time: O(n), Extra space: O(n) for recursion and output.
    public static void printFromEnd(Node head) {
        StringJoiner output = new StringJoiner(" -> ", "[", "]");
        appendFromEnd(head, output);
        System.out.println(output);
    }

    private static void appendFromEnd(Node node, StringJoiner output) {
        if (node == null) {
            return;
        }
        appendFromEnd(node.next, output);
        output.add(Integer.toString(node.value));
    }

    public static void main(String[] args) {
        Node head = Node.of(10, 20, 30);
        printFromEnd(head); // [30 -> 20 -> 10]
        printFromEnd(null); // []
    }

    /*
     * Dry run: 10 -> 20 -> 30 -> null.
     * Recurse from 10 to 20 to 30. At null, return without adding anything.
     * As the calls return, append 30, then 20, then 10.
     * The links stay unchanged. Very long lists can exhaust the call stack.
     */
}
