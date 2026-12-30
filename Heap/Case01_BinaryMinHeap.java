import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * A binary min-heap is a complete binary tree where every parent is less
 * than or equal to its children. The minimum is at the root, but the
 * rest of the heap is not necessarily sorted.
 *
 * Store the tree in level order without node pointers. At index i, the
 * children are at 2*i+1 and 2*i+2, and the parent (if any) is at (i-1)/2.
 *
 * Real-world use: A scheduler can take the job with the earliest deadline.
 *
 * Time: peek is O(1), removeMin is O(log n), and insert is amortized
 * O(log n) because ArrayList occasionally resizes. Storage is O(capacity).
 * peek and removeMin throw NoSuchElementException on an empty heap.
 */
public class Case01_BinaryMinHeap {
    private final ArrayList<Integer> elements = new ArrayList<>();

    public void insert(int value) {
        elements.add(value);
        siftUp(elements.size() - 1);
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The heap is empty.");
        }
        return elements.get(0);
    }

    public int removeMin() {
        int min = peek();
        int last = elements.remove(elements.size() - 1);
        if (!isEmpty()) {
            elements.set(0, last);
            siftDown(0);
        }
        return min;
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (elements.get(parent) <= elements.get(index)) {
                return;
            }
            swap(parent, index);
            index = parent;
        }
    }

    private void siftDown(int index) {
        int size = elements.size();
        while (index < size / 2) {
            int smallerChild = 2 * index + 1;
            int right = smallerChild + 1;
            if (right < size && elements.get(right) < elements.get(smallerChild)) {
                smallerChild = right;
            }
            if (elements.get(index) <= elements.get(smallerChild)) {
                return;
            }
            swap(index, smallerChild);
            index = smallerChild;
        }
    }

    private void swap(int first, int second) {
        int temp = elements.get(first);
        elements.set(first, elements.get(second));
        elements.set(second, temp);
    }

    public static void main(String[] args) {
        Case01_BinaryMinHeap heap = new Case01_BinaryMinHeap();
        int[] values = {7, 4, 6, 9, 8, 2, 10};
        for (int value : values) {
            heap.insert(value);
        }
        System.out.println("Heap after inserts: " + heap.elements);
        System.out.println("Minimum: " + heap.peek());
        System.out.println("Removed: " + heap.removeMin());
        System.out.println("Heap after removal: " + heap.elements);
    }
}

/*
 * Heap after inserting 7, 4, 6, 9, 8, 2, 10:
 *          2
 *        /   \
 *       7     4
 *      / \   / \
 *     9   8 6  10
 *
 * Insertion dry run: append 2 after inserting the first five values.
 * It swaps with parent 6, then with parent 4:
 *   [4, 7, 6, 9, 8, 2] -> [4, 7, 2, 9, 8, 6] -> [2, 7, 4, 9, 8, 6]
 * Then 10 is appended and stays below 4.
 *
 * Removal dry run: remove 2 and move the last value (10) to the root.
 * Swap 10 with its smaller child (4), then with its only child (6):
 *   [10, 7, 4, 9, 8, 6] -> [4, 7, 10, 9, 8, 6] -> [4, 7, 6, 9, 8, 10]
 */
