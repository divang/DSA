/** A shared node for the standalone singly linked list exercises. */
public class Node {
    final int value;
    Node next;

    public Node(int value) {
        this.value = value;
    }

    static Node of(int... values) {
        Node head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            Node node = new Node(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }
}
