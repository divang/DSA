import java.util.HashMap;
import java.util.Map;

/**
 * Least Recently Used (LRU) Cache (LeetCode 146).
 *
 * A hash map finds the node for a key without scanning the list. The doubly
 * linked list keeps the nodes ordered by use, most recent first. A successful
 * get or an update moves the node to the front. When the cache is full, a
 * new key evicts the last real node.
 *
 * get and put: O(1) average time. Space: O(capacity).
 */
public class Case09_DoublyLinkedListPattern_LRUCache {
    private static class Node {
        private final int key;
        private int value;
        private Node prev;
        private Node next;

        private Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public Case09_DoublyLinkedListPattern_LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        // Dummy endpoints give every real node two neighbors.
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = nodes.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }

        if (nodes.size() == capacity) {
            Node leastRecent = tail.prev;
            unlink(leastRecent);
            nodes.remove(leastRecent.key);
        }
        Node added = new Node(key, value);
        addToFront(added);
        nodes.put(key, added);
    }

    private void moveToFront(Node node) {
        unlink(node);
        addToFront(node);
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFront(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        Case09_DoublyLinkedListPattern_LRUCache cache = new Case09_DoublyLinkedListPattern_LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println(cache.get(1)); // 10
        cache.put(3, 30);
        System.out.println(cache.get(2)); // -1
        cache.put(1, 15);
        cache.put(4, 40);
        System.out.println(cache.get(3)); // -1
        System.out.println(cache.get(1)); // 15
    }

    /*
     * Dry run: capacity = 2. List order below is most recent to least recent.
     * put(1, 10): [1]
     * put(2, 20): [2, 1]
     * get(1):     [1, 2]  (returns 10 and moves key 1 to the front)
     * put(3, 30): [3, 1]  (evicts key 2 from both the list and the map)
     * get(2):     [3, 1]  (returns -1; order does not change)
     * put(1, 15): [1, 3]  (updates key 1 and makes it most recent)
     * put(4, 40): [4, 1]  (evicts key 3)
     */
}
