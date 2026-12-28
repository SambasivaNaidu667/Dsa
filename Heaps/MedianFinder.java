import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/**
 * Problem:
 * Design a data structure that accepts integers from a stream and returns
 * the median of all values seen so far.
 *
 * Example:
 * add(1), add(2), findMedian() -> 1.5; add(3) -> 2.0
 *
 * Solution:
 * Keep the lower half in a max-heap and the upper half in a min-heap. Balance
 * them so the lower half has at most one extra value.
 *
 * Complexity per insertion: O(log n). Median lookup: O(1). Space: O(n).
 */
public class MedianFinder {
    private final PriorityQueue<Integer> lowerHalf =
            new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> upperHalf = new PriorityQueue<>();

    public void addNum(int value) {
        if (lowerHalf.isEmpty() || value <= lowerHalf.peek()) {
            lowerHalf.offer(value);
        } else {
            upperHalf.offer(value);
        }

        if (lowerHalf.size() > upperHalf.size() + 1) {
            upperHalf.offer(lowerHalf.poll());
        } else if (upperHalf.size() > lowerHalf.size()) {
            lowerHalf.offer(upperHalf.poll());
        }
    }

    public double findMedian() {
        if (lowerHalf.isEmpty()) {
            throw new NoSuchElementException("No values have been added.");
        }
        if (lowerHalf.size() > upperHalf.size()) {
            return lowerHalf.peek();
        }
        return ((long) lowerHalf.peek() + upperHalf.peek()) / 2.0;
    }

    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        finder.addNum(2);
        System.out.println(finder.findMedian());
        finder.addNum(3);
        System.out.println(finder.findMedian());
    }
}
