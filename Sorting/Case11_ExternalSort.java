import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

/*
 * Core concept: Sort a file too large for memory by storing sorted chunks
 * (called runs) on disk. This example reads and writes one integer per line.
 *
 * Algorithm steps:
 * 1. Read at most chunkSize values, sort them in memory, and write a run.
 * 2. Merge runs in pairs, keeping only the next value from each run in memory.
 * 3. Repeat until one run remains, then copy it to the output file.
 *
 * Pros: Uses O(chunkSize) memory plus fixed-size I/O buffers.
 * Cons: Needs O(n) temporary disk space. Pairwise merging can require several
 * passes over the data; real systems often merge more than two runs at once.
 */
public class Case11_ExternalSort {
    public static void sort(Path input, Path output, int chunkSize) throws IOException {
        if (chunkSize <= 0) {
            throw new IllegalArgumentException("chunkSize must be positive");
        }

        Path directory = Files.createTempDirectory("external-sort-");
        try {
            long runCount = createRuns(input, directory, chunkSize);
            int pass = 0;
            while (runCount > 1) {
                long nextCount = 0;
                for (long run = 0; run < runCount; run += 2) {
                    Path left = runPath(directory, pass, run);
                    Path merged = runPath(directory, pass + 1, nextCount++);
                    if (run + 1 == runCount) {
                        Files.move(left, merged);
                    } else {
                        Path right = runPath(directory, pass, run + 1);
                        mergeRuns(left, right, merged);
                        Files.delete(left);
                        Files.delete(right);
                    }
                }
                runCount = nextCount;
                pass++;
            }
            Files.copy(runPath(directory, pass, 0), output, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            try (DirectoryStream<Path> runs = Files.newDirectoryStream(directory)) {
                for (Path run : runs) {
                    Files.delete(run);
                }
            }
            Files.delete(directory);
        }
    }

    private static long createRuns(Path input, Path directory, int chunkSize) throws IOException {
        int[] chunk = new int[chunkSize];
        long runCount = 0;
        int size = 0;
        try (BufferedReader reader = Files.newBufferedReader(input)) {
            Integer value;
            while ((value = readValue(reader)) != null) {
                chunk[size++] = value;
                if (size == chunk.length) {
                    writeRun(runPath(directory, 0, runCount++), chunk, size);
                    size = 0;
                }
            }
        }
        if (size > 0 || runCount == 0) {
            writeRun(runPath(directory, 0, runCount++), chunk, size);
        }
        return runCount;
    }

    private static Path runPath(Path directory, int pass, long run) {
        return directory.resolve(pass + "-" + run + ".txt");
    }

    private static void writeRun(Path output, int[] chunk, int size) throws IOException {
        Arrays.sort(chunk, 0, size);
        try (BufferedWriter writer = Files.newBufferedWriter(output)) {
            for (int i = 0; i < size; i++) {
                writeValue(writer, chunk[i]);
            }
        }
    }

    private static void mergeRuns(Path left, Path right, Path output) throws IOException {
        try (BufferedReader leftReader = Files.newBufferedReader(left);
             BufferedReader rightReader = Files.newBufferedReader(right);
             BufferedWriter writer = Files.newBufferedWriter(output)) {
            Integer a = readValue(leftReader);
            Integer b = readValue(rightReader);
            while (a != null || b != null) {
                if (b == null || (a != null && a <= b)) {
                    writeValue(writer, a);
                    a = readValue(leftReader);
                } else {
                    writeValue(writer, b);
                    b = readValue(rightReader);
                }
            }
        }
    }

    private static Integer readValue(BufferedReader reader) throws IOException {
        String line = reader.readLine();
        return line == null ? null : Integer.valueOf(line);
    }

    private static void writeValue(BufferedWriter writer, int value) throws IOException {
        writer.write(Integer.toString(value));
        writer.newLine();
    }

    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("external-sort-demo-");
        Path input = directory.resolve("input.txt");
        Path output = directory.resolve("output.txt");
        try {
            Files.write(input, Arrays.asList("5", "3", "8", "2", "4"));
            sort(input, output, 2);
            System.out.println(Files.readAllLines(output)); // Only the tiny demo reads the full result.
        } finally {
            Files.deleteIfExists(output);
            Files.deleteIfExists(input);
            Files.delete(directory);
        }
    }
}

/*
 * Visual dry run: input file [5, 3, 8, 2, 4], chunk size 2.
 *
 * Write sorted runs:    [5, 3] -> [3, 5]
 *                       [8, 2] -> [2, 8]
 *                       [4]    -> [4]
 * Merge pass 1:         [3, 5] + [2, 8] -> [2, 3, 5, 8]; carry [4] forward.
 * Merge pass 2:         [2, 3, 5, 8] + [4] -> [2, 3, 4, 5, 8].
 * Output file:         one value per line, in sorted order.
 */
