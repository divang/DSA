import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/**
 * Problem (LC 295): Find the median after any number of insertions.
 *
 * Keep the lower half in a max-heap and the upper half in a min-heap.
 * The lower half has the same number of values as the upper half, or
 * one extra. The heap roots are the middle values.
 *
 * Time: O(log n) per insertion and O(1) per median query. Space: O(n).
 */
public class Case06_FindMedianFromDataStream {
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.element()) {
            lower.add(num);
        } else {
            upper.add(num);
        }

        if (lower.size() - upper.size() > 1) {
            upper.add(lower.remove());
        } else if (upper.size() > lower.size()) {
            lower.add(upper.remove());
        }
    }

    public double findMedian() {
        if (lower.isEmpty()) {
            throw new NoSuchElementException("The stream is empty.");
        }
        if (lower.size() == upper.size()) {
            return ((long) lower.element() + upper.element()) / 2.0;
        }
        return lower.element();
    }

    public static void main(String[] args) {
        Case06_FindMedianFromDataStream stream = new Case06_FindMedianFromDataStream();
        for (int value : new int[]{5, 2, 10, 4}) {
            stream.addNum(value);
            System.out.println("After adding " + value + ": median = " + stream.findMedian());
        }
    }
}

/*
 * Dry run (heap contents shown as sets of values):
 * Add   Lower    Upper    Median
 *  5    {5}      {}       5.0
 *  2    {2}      {5}      3.5   (move 5 from lower to upper)
 * 10    {2, 5}   {10}     5.0   (move 5 back to lower)
 *  4    {2, 4}   {5, 10}  4.5   (move 5 to upper again)
 */
