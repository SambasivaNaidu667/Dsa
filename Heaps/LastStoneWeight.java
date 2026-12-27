import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Problem:
 * Repeatedly smash the two heaviest stones. Equal stones are both destroyed;
 * otherwise the difference returns to the collection. Return the final
 * remaining weight, or zero when no stone remains.
 *
 * Example:
 * stones = [2,7,4,1,8,1] -> 1
 *
 * Solution:
 * Store weights in a max-heap so the two heaviest stones can be removed
 * efficiently at every step.
 *
 * Complexity for n stones:
 * Time: O(n log n).
 * Space: O(n).
 */
public class LastStoneWeight {
    public static int lastStoneWeight(int[] stones) {
        if (stones == null) {
            throw new IllegalArgumentException("Stones must not be null.");
        }

        PriorityQueue<Integer> heaviestFirst =
                new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            if (stone < 0) {
                throw new IllegalArgumentException("Stone weights must not be negative.");
            }
            heaviestFirst.offer(stone);
        }

        while (heaviestFirst.size() > 1) {
            int heaviest = heaviestFirst.poll();
            int secondHeaviest = heaviestFirst.poll();
            if (heaviest != secondHeaviest) {
                heaviestFirst.offer(heaviest - secondHeaviest);
            }
        }
        return heaviestFirst.isEmpty() ? 0 : heaviestFirst.peek();
    }

    public static void main(String[] args) {
        int[] stones = {2, 7, 4, 1, 8, 1};
        System.out.println(lastStoneWeight(stones));
    }
}
