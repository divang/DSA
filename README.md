# DSA

DSA Hands-On

## Complexity examples in Java

These beginner-friendly programs demonstrate common time and auxiliary-space
complexities. Each source file has a `main` method with a small runnable example.

```sh
javac TimeComplexityExamples.java SpaceComplexityExamples.java
java TimeComplexityExamples
java SpaceComplexityExamples
```

### Time complexity

| Complexity | Example in `TimeComplexityExamples.java` |
| --- | --- |
| O(1) | Direct array access and stack push/pop |
| O(log N) | Binary search |
| O(N) | Two Sum with a hash map (expected time) |
| O(N log N) | Merge sort |
| O(N²) | Counting every pair |
| O(2^N) | Counting subsets by making two choices per item |
| O(N!) | Counting permutations with in-place backtracking |

### Auxiliary space

Auxiliary space is extra memory used by an algorithm, excluding its input.
`SpaceComplexityExamples.java` demonstrates O(1) in-place reversal and iterative
binary search, O(log N) recursive binary-search stack space, O(N) hash set and
graph traversal space, and O(N * M) longest-common-subsequence table space.
It also shows the O(V²) space required by an adjacency matrix.
