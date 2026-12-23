import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Number of Recent Calls (LeetCode 933).
 * Each ping(t) adds a request at time t and counts requests in [t - 3000, t].
 * Timestamps are positive and strictly increasing.
 * Each ping takes amortized O(1) time. Storage is O(w), where w is the
 * maximum number of requests in a window.
 */
public class Case05_SlidingWindowQueuePattern_NumberOfRecentCalls {
    private final Deque<Integer> requests = new ArrayDeque<>();

    public int ping(int t) {
        requests.addLast(t);
        int earliest = t - 3000;
        while (requests.getFirst() < earliest) {
            requests.removeFirst();
        }
        return requests.size();
    }

    public static void main(String[] args) {
        Case05_SlidingWindowQueuePattern_NumberOfRecentCalls counter =
                new Case05_SlidingWindowQueuePattern_NumberOfRecentCalls();
        System.out.println(counter.ping(1));    // 1
        System.out.println(counter.ping(100));  // 2
        System.out.println(counter.ping(3001)); // 3
        System.out.println(counter.ping(3002)); // 3
    }
}

/*
 * Dry run: At time 3001, the lower bound is 1, so the request at 1 counts.
 * At time 3002, the lower bound is 2. Remove 1 from the front and count
 * the remaining requests [100, 3001, 3002].
 */
