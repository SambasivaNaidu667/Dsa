import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Given k sorted integer lists, find the smallest inclusive range containing
 * at least one value from every list. Ties are resolved by the smaller start.
 *
 * Example:
 * [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]] -> [20,24]
 *
 * Solution:
 * Keep one current value from each list in a min-heap and track the largest
 * current value. Advancing the list with the smallest current value explores
 * the next candidate range.
 *
 * Complexity for N total values across k lists:
 * Time: O(N log k).
 * Space: O(k).
 */
public class SmallestRangeKLists {
    private static final class Entry {
        private final int value;
        private final int listIndex;
        private final int elementIndex;

        private Entry(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static int[] smallestRange(int[][] lists) {
        if (lists == null || lists.length == 0) {
            throw new IllegalArgumentException("At least one sorted list is required.");
        }

        PriorityQueue<Entry> smallestFirst = new PriorityQueue<>(
                Comparator.comparingInt((Entry entry) -> entry.value)
                        .thenComparingInt(entry -> entry.listIndex));
        int currentMaximum = Integer.MIN_VALUE;
        for (int list = 0; list < lists.length; list++) {
            if (lists[list] == null || lists[list].length == 0) {
                throw new IllegalArgumentException("Each list must be non-empty.");
            }
            for (int i = 1; i < lists[list].length; i++) {
                if (lists[list][i] < lists[list][i - 1]) {
                    throw new IllegalArgumentException("Each input list must be sorted.");
                }
            }
            int first = lists[list][0];
            smallestFirst.offer(new Entry(first, list, 0));
            currentMaximum = Math.max(currentMaximum, first);
        }

        int bestStart = smallestFirst.peek().value;
        int bestEnd = currentMaximum;
        while (smallestFirst.size() == lists.length) {
            Entry minimum = smallestFirst.poll();
            long width = (long) currentMaximum - minimum.value;
            long bestWidth = (long) bestEnd - bestStart;
            if (width < bestWidth
                    || (width == bestWidth && minimum.value < bestStart)) {
                bestStart = minimum.value;
                bestEnd = currentMaximum;
            }

            int nextIndex = minimum.elementIndex + 1;
            if (nextIndex == lists[minimum.listIndex].length) {
                break;
            }
            int nextValue = lists[minimum.listIndex][nextIndex];
            currentMaximum = Math.max(currentMaximum, nextValue);
            smallestFirst.offer(new Entry(
                    nextValue, minimum.listIndex, nextIndex));
        }
        return new int[]{bestStart, bestEnd};
    }

    public static void main(String[] args) {
        int[][] lists = {
                {4, 10, 15, 24, 26},
                {0, 9, 12, 20},
                {5, 18, 22, 30}
        };
        int[] range = smallestRange(lists);
        System.out.println("[" + range[0] + ", " + range[1] + "]");
    }
}
