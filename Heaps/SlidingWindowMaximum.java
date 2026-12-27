import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Return the maximum value in every contiguous window of size k.
 *
 * Example:
 * values = [1,3,-1,-3,5,3,6,7], k = 3 -> [3,3,5,5,6,7]
 *
 * Solution:
 * Keep array values and their indices in a max-heap. Before recording each
 * window's maximum, discard expired entries from the heap root.
 *
 * Complexity for n values:
 * Time: O(n log n).
 * Space: O(n).
 */
public class SlidingWindowMaximum {
    private static final class Entry {
        private final int value;
        private final int index;

        private Entry(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }

    public static int[] maximums(int[] values, int windowSize) {
        if (values == null || windowSize < 1 || windowSize > values.length) {
            throw new IllegalArgumentException(
                    "Window size must be from 1 to the number of values.");
        }

        PriorityQueue<Entry> largestFirst = new PriorityQueue<>(
                Comparator.comparingInt((Entry entry) -> entry.value)
                        .thenComparingInt(entry -> entry.index)
                        .reversed());
        int[] result = new int[values.length - windowSize + 1];
        for (int i = 0; i < values.length; i++) {
            largestFirst.offer(new Entry(values[i], i));
            if (i >= windowSize - 1) {
                int firstIndexInWindow = i - windowSize + 1;
                while (largestFirst.peek().index < firstIndexInWindow) {
                    largestFirst.poll();
                }
                result[firstIndexInWindow] = largestFirst.peek().value;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        int[] result = maximums(values, 3);
        for (int value : result) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
