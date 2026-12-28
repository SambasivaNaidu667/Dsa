import java.math.BigInteger;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Return the k points closest to the origin. Equal distances keep their
 * original input order.
 *
 * Example:
 * points = [[1,3],[-2,2]], k = 1 -> [[-2,2]]
 *
 * Solution:
 * Keep the k best points in a max-heap. Exact BigInteger squared distances
 * avoid overflow for coordinates near the integer limits.
 *
 * Complexity for n points:
 * Time: O(n log k), plus O(k log k) to order the result.
 * Space: O(k).
 */
public class KClosestPointsToOrigin {
    private static final class PointEntry {
        private final int[] point;
        private final int inputIndex;
        private final BigInteger squaredDistance;

        private PointEntry(int[] point, int inputIndex) {
            this.point = point;
            this.inputIndex = inputIndex;
            BigInteger x = BigInteger.valueOf(point[0]);
            BigInteger y = BigInteger.valueOf(point[1]);
            squaredDistance = x.multiply(x).add(y.multiply(y));
        }
    }

    public static int[][] kClosest(int[][] points, int k) {
        if (points == null) {
            throw new IllegalArgumentException("Points must not be null.");
        }
        if (k < 0 || k > points.length) {
            throw new IllegalArgumentException("k must be from 0 to the number of points.");
        }

        Comparator<PointEntry> bestFirst = Comparator
                .comparing((PointEntry entry) -> entry.squaredDistance)
                .thenComparingInt(entry -> entry.inputIndex);
        PriorityQueue<PointEntry> bestPoints =
                new PriorityQueue<>(bestFirst.reversed());

        for (int i = 0; i < points.length; i++) {
            if (points[i] == null || points[i].length != 2) {
                throw new IllegalArgumentException("Each point must have two coordinates.");
            }
            bestPoints.offer(new PointEntry(points[i], i));
            if (bestPoints.size() > k) {
                bestPoints.poll();
            }
        }

        PointEntry[] ordered = new PointEntry[k];
        for (int i = k - 1; i >= 0; i--) {
            ordered[i] = bestPoints.poll();
        }
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = ordered[i].point.clone();
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] points = {{1, 3}, {-2, 2}};
        int[][] result = kClosest(points, 1);
        System.out.println("[" + result[0][0] + ", " + result[0][1] + "]");
    }
}
