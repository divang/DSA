import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Problem (LC 621): Find the fewest slots to run unit-length tasks labeled
 * A-Z, leaving at least cooldown slots between copies of the same task.
 *
 * Run the available task type with the largest remaining count first.
 * A FIFO queue holds cooling task types until their next eligible slot.
 *
 * Time: O(n log(d + 1)) for n tasks and d distinct types. Space: O(d).
 */
public class Case04_TaskScheduler {
    private static class CoolingTask {
        private final int remaining;
        private final long readyAt;

        private CoolingTask(int remaining, long readyAt) {
            this.remaining = remaining;
            this.readyAt = readyAt;
        }
    }

    public static int leastInterval(char[] tasks, int cooldown) {
        Objects.requireNonNull(tasks, "tasks");
        if (cooldown < 0) {
            throw new IllegalArgumentException("Cooldown cannot be negative.");
        }

        int[] counts = new int[26];
        for (char task : tasks) {
            if (task < 'A' || task > 'Z') {
                throw new IllegalArgumentException("Tasks must be labeled A-Z.");
            }
            counts[task - 'A']++;
        }

        PriorityQueue<Integer> available = new PriorityQueue<>(Comparator.reverseOrder());
        for (int count : counts) {
            if (count > 0) {
                available.add(count);
            }
        }

        Queue<CoolingTask> cooling = new ArrayDeque<>();
        long time = 0;
        while (!available.isEmpty() || !cooling.isEmpty()) {
            if (available.isEmpty()) {
                time = Math.max(time, cooling.element().readyAt);
            }
            while (!cooling.isEmpty() && cooling.element().readyAt <= time) {
                available.add(cooling.remove().remaining);
            }

            int remaining = available.remove() - 1;
            if (remaining > 0) {
                cooling.add(new CoolingTask(remaining, time + cooldown + 1));
            }
            time++;
        }
        return Math.toIntExact(time);
    }

    public static void main(String[] args) {
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println("Minimum intervals: " + leastInterval(tasks, 2));
    }
}

/*
 * Dry run (cooldown = 2):
 * - Run A at slot 0 and B at slot 1. They next become eligible at 3 and 4.
 * - At slot 2 both are cooling, so jump to 3. Run A at 3 and B at 4.
 * - Jump over idle slot 5. Run the final A at 6 and B at 7.
 * - Schedule: A B idle A B idle A B. Total: 8 slots.
 */
