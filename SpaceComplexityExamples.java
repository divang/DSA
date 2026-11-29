import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * Runnable examples focused on auxiliary space (extra memory, excluding input).
 *
 * Compile and run:
 *   javac SpaceComplexityExamples.java
 *   java SpaceComplexityExamples
 */
public class SpaceComplexityExamples {
    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4};
        reverseInPlace(values);
        System.out.println("O(1), in-place reverse: " + Arrays.toString(values));
        System.out.println("O(log N), recursive binary search index: "
                + recursiveBinarySearch(new int[] {1, 3, 5, 7, 9}, 7));

        System.out.println("O(N), two-sum exists: "
                + twoSumExists(new int[] {2, 7, 11, 15}, 9));

        List<List<Integer>> graph = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(0, 3),
                Arrays.asList(0),
                Arrays.asList(1));
        System.out.println("O(V), DFS visited count: " + depthFirstCount(graph, 0));
        System.out.println("O(V), BFS visited count: " + breadthFirstCount(graph, 0));

        System.out.println("O(N * M), LCS length: "
                + longestCommonSubsequence("abcde", "ace"));
        System.out.println("O(V^2), adjacency matrix rows: "
                + createAdjacencyMatrix(3, new int[][] {{0, 1}, {1, 2}}).length);
    }

    // O(1) auxiliary space: only a temporary value and two indices are used.
    public static void reverseInPlace(int[] values) {
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            int temporary = values[left];
            values[left++] = values[right];
            values[right--] = temporary;
        }
    }

    // O(1) auxiliary space: iterative binary search uses a fixed number of variables.
    public static int iterativeBinarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sorted[middle] == target) {
                return middle;
            }
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    // O(log N) auxiliary space: each recursive call adds one stack frame.
    public static int recursiveBinarySearch(int[] sorted, int target) {
        return recursiveBinarySearch(sorted, target, 0, sorted.length - 1);
    }

    private static int recursiveBinarySearch(int[] sorted, int target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int middle = low + (high - low) / 2;
        if (sorted[middle] == target) {
            return middle;
        }
        if (sorted[middle] < target) {
            return recursiveBinarySearch(sorted, target, middle + 1, high);
        }
        return recursiveBinarySearch(sorted, target, low, middle - 1);
    }

    // O(N) auxiliary space: the set can contain one entry for each input value.
    public static boolean twoSumExists(int[] values, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int value : values) {
            if (seen.contains(target - value)) {
                return true;
            }
            seen.add(value);
        }
        return false;
    }

    // O(V) auxiliary space: visited flags and the recursive DFS stack.
    public static int depthFirstCount(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        return depthFirstCount(graph, start, visited);
    }

    private static int depthFirstCount(
            List<List<Integer>> graph, int vertex, boolean[] visited) {
        visited[vertex] = true;
        int count = 1;
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                count += depthFirstCount(graph, neighbor, visited);
            }
        }
        return count;
    }

    // O(V) auxiliary space in the worst case: visited flags and the BFS queue.
    public static int breadthFirstCount(List<List<Integer>> graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.add(start);
        int count = 0;

        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            count++;
            for (int neighbor : graph.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        return count;
    }

    // O(N * M) auxiliary space: the table has (N + 1) * (M + 1) cells.
    public static int longestCommonSubsequence(String first, String second) {
        int[][] dp = new int[first.length() + 1][second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[first.length()][second.length()];
    }

    // O(V^2) auxiliary space: a dense matrix stores a cell for every vertex pair.
    public static int[][] createAdjacencyMatrix(int vertices, int[][] edges) {
        int[][] matrix = new int[vertices][vertices];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = 1;
            matrix[edge[1]][edge[0]] = 1;
        }
        return matrix;
    }
}
