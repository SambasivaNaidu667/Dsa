import java.util.PriorityQueue;

/**
 * Problem:
 * Connect all ropes by repeatedly joining the two shortest ropes. The cost
 * of each join is the sum of their lengths. Return the minimum total cost.
 *
 * Example:
 * lengths = [4,3,2,6] -> 29
 *
 * Solution:
 * Use a min-heap to repeatedly remove the two shortest ropes, add their
 * combined length to the cost, and put the combined rope back.
 *
 * Complexity for n ropes:
 * Time: O(n log n).
 * Space: O(n).
 */
public class ConnectRopesMinimumCost {
    public static long minimumCost(long[] lengths) {
        if (lengths == null) {
            throw new IllegalArgumentException("Rope lengths must not be null.");
        }

        PriorityQueue<Long> shortestFirst = new PriorityQueue<>();
        for (long length : lengths) {
            if (length < 0) {
                throw new IllegalArgumentException("Rope lengths must not be negative.");
            }
            shortestFirst.offer(length);
        }

        long totalCost = 0;
        while (shortestFirst.size() > 1) {
            long combinedLength = Math.addExact(
                    shortestFirst.poll(), shortestFirst.poll());
            totalCost = Math.addExact(totalCost, combinedLength);
            shortestFirst.offer(combinedLength);
        }
        return totalCost;
    }

    public static void main(String[] args) {
        long[] lengths = {4, 3, 2, 6};
        System.out.println(minimumCost(lengths));
    }
}
