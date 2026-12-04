import java.util.Iterator;
import java.util.TreeSet;

/**
 * Problem:
 * Find the k-th smallest distinct value in an integer array.
 *
 * Example: values = [7, 10, 4, 3, 20, 15, 3], k = 3 -> 7
 *
 * Complexity for n values and u distinct values:
 * Time: O(n log u + k).
 * Space: O(u).
 */
public class KthSmallestDistinct {
    public static int findKthSmallest(int[] values, int k) {
        TreeSet<Integer> sorted = new TreeSet<>();
        for (int value : values) {
            sorted.add(value);
        }

        if (k < 1 || k > sorted.size()) {
            throw new IllegalArgumentException("k must be from 1 to the number of distinct values.");
        }

        Iterator<Integer> iterator = sorted.iterator();
        for (int position = 1; iterator.hasNext(); position++) {
            int value = iterator.next();
            if (position == k) {
                return value;
            }
        }
        throw new IllegalStateException("Requested value was not found.");
    }

    public static void main(String[] args) {
        int[] values = {7, 10, 4, 3, 20, 15, 3};
        System.out.println(findKthSmallest(values, 3));
    }
}
