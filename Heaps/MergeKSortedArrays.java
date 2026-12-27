import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Problem:
 * Merge k sorted integer arrays into one sorted array.
 *
 * Example:
 * [[1,4,7],[2,5],[3,6]] -> [1,2,3,4,5,6,7]
 *
 * Solution:
 * Put the first value from each non-empty array in a min-heap. Repeatedly
 * remove the smallest value and add the next value from the same array.
 *
 * Complexity for N total values across k arrays:
 * Time: O(N log k).
 * Space: O(N) for the result and O(k) for the heap.
 */
public class MergeKSortedArrays {
    private static final class Entry {
        private final int value;
        private final int arrayIndex;
        private final int elementIndex;

        private Entry(int value, int arrayIndex, int elementIndex) {
            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static int[] merge(int[][] arrays) {
        if (arrays == null) {
            throw new IllegalArgumentException("Arrays must not be null.");
        }

        PriorityQueue<Entry> smallest = new PriorityQueue<>(
                Comparator.comparingInt((Entry entry) -> entry.value)
                        .thenComparingInt(entry -> entry.arrayIndex));
        int totalValues = 0;
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i] == null) {
                throw new IllegalArgumentException("An input array must not be null.");
            }
            totalValues += arrays[i].length;
            if (arrays[i].length > 0) {
                smallest.offer(new Entry(arrays[i][0], i, 0));
            }
        }

        List<Integer> merged = new ArrayList<>(totalValues);
        while (!smallest.isEmpty()) {
            Entry entry = smallest.poll();
            merged.add(entry.value);

            int nextIndex = entry.elementIndex + 1;
            if (nextIndex < arrays[entry.arrayIndex].length) {
                smallest.offer(new Entry(
                        arrays[entry.arrayIndex][nextIndex],
                        entry.arrayIndex,
                        nextIndex));
            }
        }

        int[] result = new int[merged.size()];
        for (int i = 0; i < merged.size(); i++) {
            result[i] = merged.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {{1, 4, 7}, {2, 5}, {3, 6}};
        int[] merged = merge(arrays);
        for (int value : merged) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
