import java.util.HashMap;
import java.util.Map;

/**
 * Pattern: Prefix Bucketing + Bitmap
 *
 * How to store 40 Core Mobile numbers in memory in efficient way. 
 * Get and Put methods have time complexity as O(1)
 * Real world usecase- DND mubers (Do Not Distrub)
 * 
 * Hints:
 * Store the presence of ten-digit numbers using one bitmap per four-digit prefix.
 * The remaining six digits identify a bit within that prefix's bitmap.
 * Keep numbers as strings so leading zeros are preserved.
 * This is a teaching model, not validation of real mobile-number formats.
 */
public class BitmapPattern_MobileNumberStorage {
    private static final int BITMAP_BYTES = 1_000_000 / 8; // storing mobile number at bit wise
    //Hashing Mobile number prefix, like - 1234
    private final Map<String, byte[]> buckets = new HashMap<>();

    // Expected time: O(1). A new prefix allocates a 125,000-byte bitmap.
    public void add(String number) {
        validate(number);
        String prefix = number.substring(0, 4); // Pick Hash
        int suffix = Integer.parseInt(number.substring(4)); 

        if (!buckets.containsKey(prefix)) {
            buckets.put(prefix, new byte[BITMAP_BYTES]); // Hash -> its bucket 
        }

        // "1234010101":
        // prefix="1234", (0 to 4 index prefix)
        // suffix=10101, (remaining last 6 digits) 
        // byteIndex=1262, (10101/8 = 1262) 
        // bitIndex=5 (10101 % 8 = 5) 
        // 1 << 5 = 00100000; OR sets bit 5 without clearing existing bits.
        
        // 1 << 1 =     10 
        // 1 << 2 =    100
        // 1 << 3 =   1000
        // 1 << 4 =  10000
        // 1 << 5 = 100000
        
        // Example byte: 00000010 | 00100000 = 00100010.
        byte[] bitmap = buckets.get(prefix);
        int byteIndex = suffix / 8;
        int bitIndex = suffix % 8;

        /*
         * Three existing numbers under prefix "1234", all in byte 1262:
         * Number       Suffix   Suffix / 8   Suffix % 8
         * 1234010096   10096    1262         0
         * 1234010098   10098    1262         2
         * 1234010100   10100    1262         4
         *
         * Add 1234010101: suffix=10101, byteIndex=1262, bitIndex=5.
         *
         * Bit position:       7 6 5 4 3 2 1 0
         * Existing byte:      0 0 0 1 0 1 0 1   (00010101)
         * New mask, 1 << 5:   0 0 1 0 0 0 0 0   (00100000)
         * Result after OR:    0 0 1 1 0 1 0 1   (00110101)
         *
         * Bits 0, 2, and 4 remain set; bit 5 now records the new number.
         */
        bitmap[byteIndex] |= (1 << bitIndex);
    }

    // Expected time: O(1). Does not allocate a bitmap for a missing prefix.
    public boolean contains(String number) {
        validate(number);
        String prefix = number.substring(0, 4);
        int suffix = Integer.parseInt(number.substring(4));

        byte[] bitmap = buckets.get(prefix);
        if (bitmap == null) {
            return false;
        }

        int byteIndex = suffix / 8;
        int bitIndex = suffix % 8;

        return (bitmap[byteIndex] & (1 << bitIndex)) != 0;
    }

    private static void validate(String number) {
        if (number == null || number.length() != 10) {
            throw new IllegalArgumentException("Number must contain exactly ten ASCII digits.");
        }

        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) < '0' || number.charAt(i) > '9') {
                throw new IllegalArgumentException("Number must contain exactly ten ASCII digits.");
            }
        }
    }

    public static void main(String[] args) {
        BitmapPattern_MobileNumberStorage storage = new BitmapPattern_MobileNumberStorage();
        storage.add("1234010101");

        System.out.println(storage.contains("1234010101"));
        System.out.println(storage.contains("1234010102"));
        System.out.println(storage.contains("5678010101"));
    }

    /*
     * Dry run: add "1234010101".
     * Prefix = "1234"; suffix = "010101", whose numeric value is 10101.
     *
     * Calculation              Result
     * byteIndex = 10101 / 8    1262
     * bitIndex = 10101 % 8     5
     * mask = 1 << 5           00100000
     *
     * bitmap[1262] before:    00000000
     * mask:                   00100000
     * OR to insert:           00100000
     * AND with the mask:      00100000 -> nonzero, so the number is present.
     *
     * A byte holds eight bits, numbered 0 through 7.
     * / 8 locates the byte; % 8 locates the bit within it.
     * Repeated insertion sets the same bit; it does not count duplicates.
     * Equal suffixes under different prefixes use different bitmaps.
     * Java bytes are signed, but these masks still work, including bit 7.
     *
     * Memory:
     * Six-digit suffixes range from 000000 to 999999: 1,000,000 possible values.
     * Each prefix needs 1,000,000 bits / 8 = 125,000 bytes, about 122 KiB.
     * P allocated prefixes use P * 125,000 bytes plus map/key overhead.
     * Sparse buckets may waste memory; dense buckets benefit most.
     *
     * Complexity:
     * With fixed ten-digit input and fixed-size buckets, operations take
     * expected O(1) time. Creating a bucket also initializes its whole array.
     * More generally, for a suffix universe of U values, new-bucket allocation
     * takes O(U / 8) time and space; bit updates and lookups take O(1).
     * This stores membership only, not full records or duplicate counts.
     *
     * Space comparison: 40 crore = 400,000,000 DISTINCT ten-digit numbers.
     * GB below means decimal GB (1,000,000,000 bytes), not GiB.
     * Assume all 10,000 four-digit prefixes have allocated bitmaps.
     *
     * Approach          Membership lookup       Estimated storage
     * Unsorted long[]   O(n), linear search     400,000,000 * 8 = 3.20 GB
     * Sorted long[]     O(log n), binary search Same 3.20 GB, excluding sorting workspace
     * HashSet<Long>     Expected O(1)           About 24.55 GB
     * Prefix + bitmap  Expected O(1)            10,000 * 125,000 = 1.25 GB
     *
     * Array access by a known index is O(1); finding a number is not.
     * HashSet is a standard baseline; unsorted linear search is brute force.
     *
     * HashSet<Long> estimate on a typical 64-bit JVM with compressed references:
     * Boxed Long objects: 400,000,000 * about 24 bytes = 9.60 GB.
     * Hash-table nodes:  400,000,000 * about 32 bytes = 12.80 GB.
     * Bucket array: about 536,870,912 references * 4 bytes = 2.15 GB,
     * assuming the usual 0.75 load factor and power-of-two capacity.
     * Total: about 24.55 GB.
     * This is an illustrative estimate, not measured heap usage.
     * JVM layout, alignment, configuration, and implementation affect the result.
     *
     * Bitmap savings against HashSet<Long>: about 23.30 GB, approximately 95%.
     * Against long[]: 3.20 - 1.25 = 1.95 GB, approximately 61%.
     * Prefix-grouped int[] suffixes need about 1.60 GB; bitmap savings are
     * about 0.35 GB, approximately 22%, against that more compact baseline.
     * Array figures exclude headers; bitmap figures exclude map/key overhead.
     * Actual bitmap storage is P * 125,000 bytes, where P is allocated prefixes.
     *
     * Density matters:
     * Numbers per prefix   long[] bytes   Bitmap bytes   Result
     * 1,000                8,000          125,000        Bitmap uses more
     * 100,000              800,000        125,000        About 84% saved
     * 1,000,000            8,000,000      125,000        About 98% saved
     * A bitmap allocates space for the possible range, not just inserted values.
     */
}
