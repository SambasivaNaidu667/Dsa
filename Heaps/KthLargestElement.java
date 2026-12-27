import java.util.PriorityQueue;

/**
 * Problem:
 * Find the kth largest value in an integer array.
 *
 * Example:
 * values = [3, 2, 1, 5, 6, 4], k = 2 -> 5
 *
 * Solution:
 * Keep a min-heap of the k largest values seen so far. Its root is the
 * kth largest value after all values have been processed.
 *
 * Complexity for n values:
 * Time: O(n log k).
 * Space: O(k).
 */
public class KthLargestElement {
    public static int findKthLargest(int[] values, int k) {
        if (values == null || k < 1 || k > values.length) {
            throw new IllegalArgumentException(
                    "k must be from 1 to the number of values.");
        }

        PriorityQueue<Integer> largest = new PriorityQueue<>();
        for (int value : values) {
            largest.offer(value);
            if (largest.size() > k) {
                largest.poll();
            }
        }
        return largest.peek();
    }

    public static void main(String[] args) {
        int[] values = {3, 2, 1, 5, 6, 4};
        System.out.println(findKthLargest(values, 2));
    }
}
