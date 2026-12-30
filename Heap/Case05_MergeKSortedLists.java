import java.util.Comparator;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.StringJoiner;

/**
 * Problem (LC 23): Merge k sorted linked lists into one sorted list.
 *
 * Keep the first unmerged node of each non-empty list in a min-heap.
 * Remove the smallest node, append it to the result, and enqueue its successor.
 * The input lists must be disjoint and acyclic. Their nodes are reused.
 *
 * Time: O(k + n log(k + 1)) for n total nodes. Extra space: O(k).
 */
public class Case05_MergeKSortedLists {
    public static class ListNode {
        final int value;
        ListNode next;

        public ListNode(int value, ListNode next) {
            this.value = value;
            this.next = next;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        Objects.requireNonNull(lists, "lists");
        PriorityQueue<ListNode> heads = new PriorityQueue<>(Comparator.comparingInt(node -> node.value));
        for (ListNode head : lists) {
            if (head != null) {
                heads.add(head);
            }
        }

        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        while (!heads.isEmpty()) {
            ListNode node = heads.remove();
            if (node.next != null) {
                heads.add(node.next);
            }
            tail.next = node;
            tail = node;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode[] lists = {
            new ListNode(1, new ListNode(4, new ListNode(5, null))),
            new ListNode(1, new ListNode(3, new ListNode(4, null))),
            new ListNode(2, new ListNode(6, null))
        };
        StringJoiner merged = new StringJoiner(" -> ");
        for (ListNode node = mergeKLists(lists); node != null; node = node.next) {
            merged.add(Integer.toString(node.value));
        }
        System.out.println("Merged: " + merged);
    }
}

/*
 * Dry run:
 * - Start with heads {1, 1, 2}. Either 1 can come out first.
 * - Appending the two 1s puts their successors, 4 and 3, in the heap.
 * - Append 2 and enqueue 6. Append 3 and enqueue its successor, 4.
 * - Append the two 4s, one of which adds 5. Then append 5 and 6.
 * - Result: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6.
 */
