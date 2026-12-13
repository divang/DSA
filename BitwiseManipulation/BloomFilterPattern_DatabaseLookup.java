import java.util.HashMap;
import java.util.Map;

/**
 * Use case: A Bloom filter in front of a database lookup by key.
 *
 * false -> definitely absent: skip the database.
 * true -> possibly present: query the database to find out.
 *
 * The expensive lookup could be a DB query, disk read or remote request.
 * Only skip it when knowing the key is absent makes that operation unnecessary.
 * This concept-only example uses non-negative IDs, one byte and one toy hash.
 */
public class BloomFilterPattern_DatabaseLookup {
    private byte bits = 0;

    public void add(int id) {
        int position = bitPosition(id);
        bits |= (1 << position);
    }

    public boolean mightContain(int id) {
        int position = bitPosition(id);
        return (bits & (1 << position)) != 0;
    }

    private int bitPosition(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID must be non-negative");
        }
        return id % 8;
    }

    public static class Database {
        private final Map<Integer, String> rows = new HashMap<>();
        private final BloomFilterPattern_DatabaseLookup filter =
                new BloomFilterPattern_DatabaseLookup();

        public void insert(int id, String value) {
            if (value == null) {
                throw new IllegalArgumentException("Value must not be null");
            }
            filter.add(id);
            rows.put(id, value);
        }

        public String find(int id) {
            if (!filter.mightContain(id)) {
                System.out.println(id + ": definitely absent; skipped DB");
                return null;
            }

            System.out.println(id + ": possibly present; querying DB");
            String value = rows.get(id);
            if (value == null) {
                System.out.println("Not found in DB: false positive");
            } else {
                System.out.println("Found in DB: " + value);
            }
            return value;
        }
    }

    public static void main(String[] args) {
        Database database = new Database();
        database.insert(8, "Alice");
        database.insert(10, "Bob");

        int[] lookups = {8, 9, 16};
        for (int id : lookups) {
            database.find(id);
        }
    }

    /*
     * Pattern: Several IDs share a small group of bits.
     * A byte has 8 bits, with positions 0 through 7.
     * One hash formula picks a position: id % 8.
     * This is a minimal, single-hash Bloom filter for learning, not production.
     *
     * Add: set the bit using OR. Lookup: check it using AND.
     * Zero means definitely absent; one means possibly present.
     * Java promotes byte to int for bit operations; |= stores the byte back.
     * Even when bit 7 makes the byte negative, the AND check still works.
     *
     * Dry run (actual positions used by this code):
     * Action       id % 8   Bits after   Outcome
     * Insert 8     0        00000001     Store Alice in DB
     * Insert 10    2        00000101     Store Bob in DB
     * Lookup 8     0        00000101     Bit set -> DB finds Alice
     * Lookup 9     1        00000101     Bit zero -> skip DB
     * Lookup 16    0        00000101     Bit set -> DB absent: false positive
     *
     * Eight bits do NOT limit us to eight inserts. Any number of IDs can be
     * added, but IDs share positions. Collisions can happen after one insert:
     * adding 8 makes an absent 16 pass because both map to bit 0.
     * If 16 is also inserted, finding it is a true positive, not a false positive.
     * Once all eight bits are set, every lookup passes and no DB reads are saved.
     *
     * database.insert(id, value) sets filter bits, then stores the row.
     * database.find(id) checks the filter before reading the stored rows.
     * Inserting an existing ID updates its value; setting bits again is harmless.
     * Null values are rejected so null from find always means "not found".
     * Add every existing ID before trusting negative results.
     * Keep new inserts synchronized with the filter before exposing them to reads.
     * Never clear individual bits on deletion: another ID may share those bits.
     * This example is single-threaded; more IDs mean more false positives.
     *
     * Time: O(1) per add/lookup: one hash and a bit operation.
     * Extra space: O(1): one byte of filter payload, plus object overhead.
     * The simulated database separately stores O(n) rows.
     */
}
