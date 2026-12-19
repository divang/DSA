import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/*
 * Core concept: Order tasks by dependencies, not by numeric value.
 * An edge from u to v means u must come before v.
 *
 * Algorithm steps (Kahn's algorithm):
 * 1. Count the incoming edges for each vertex (its in-degree).
 * 2. Queue every vertex with in-degree zero.
 * 3. Take a vertex from the queue and remove its outgoing edges. Queue any
 *    neighbor that now has in-degree zero.
 * 4. If any vertices remain unprocessed, a directed cycle prevents an ordering.
 *
 * Pros: O(V + E) time and O(V) extra space, excluding the input graph.
 * Cons: Only directed acyclic graphs have an ordering. Multiple orders can be valid.
 */
public class Case10_TopologicalSort {
    public static int[] sort(int[][] outgoing) {
        int[] inDegree = new int[outgoing.length];
        for (int[] neighbors : outgoing) {
            for (int neighbor : neighbors) {
                if (neighbor < 0 || neighbor >= outgoing.length) {
                    throw new IllegalArgumentException("Invalid vertex: " + neighbor);
                }
                inDegree[neighbor]++;
            }
        }

        Queue<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < inDegree.length; vertex++) {
            if (inDegree[vertex] == 0) {
                ready.add(vertex);
            }
        }

        int[] order = new int[outgoing.length];
        int size = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.remove();
            order[size++] = vertex;
            for (int neighbor : outgoing[vertex]) {
                if (--inDegree[neighbor] == 0) {
                    ready.add(neighbor);
                }
            }
        }
        if (size != order.length) {
            throw new IllegalArgumentException("A directed cycle prevents a topological ordering");
        }
        return order;
    }

    public static void main(String[] args) {
        int[][] outgoing = {{2}, {2}, {3}, {}};
        System.out.println(Arrays.toString(sort(outgoing)));
    }
}

/*
 * Visual dry run: 0 -> 2, 1 -> 2, and 2 -> 3.
 * In-degrees:     [0, 0, 2, 1]
 * Start:          ready = [0, 1]
 * Take 0:         ready = [1]     vertex 2 still has one prerequisite
 * Take 1:         ready = [2]     vertex 2 now has none
 * Take 2:         ready = [3]     vertex 3 now has none
 * Take 3:         ready = []      order = [0, 1, 2, 3]
 */
