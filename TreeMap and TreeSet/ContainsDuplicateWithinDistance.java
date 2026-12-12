import java.util.TreeSet;

/**
 * Problem:
 * Given an integer array and two indices k and t, determine whether there
 * are two distinct positions i and j such that |i - j| <= k and
 * |nums[i] - nums[j]| <= t.
 *
 * Example:
 * Input: nums = [1, 2, 3, 1], k = 3, t = 0
 * Output: true
 *
 * Solution:
 * Keep a sliding window of at most k values in a TreeSet. Before adding
 * nums[i], find the greatest value less than or equal to nums[i], and the
 * least value greater than or equal to nums[i]. If either differs by at
 * most t, a qualifying pair exists.
 *
 * Complexity for n values:
 * Time: O(n log k)
 * Space: O(k)
 */
public class ContainsDuplicateWithinDistance {
    public static boolean containsNearbyAlmostDuplicate(
            int[] nums, int k, int t) {
        if (nums == null || nums.length < 2 || k <= 0 || t < 0) {
            return false;
        }

        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            Long lower = window.floor((long) nums[i]);
            if (lower != null && (long) nums[i] - lower <= t) {
                return true;
            }

            Long upper = window.ceiling((long) nums[i]);
            if (upper != null && upper - (long) nums[i] <= t) {
                return true;
            }

            window.add((long) nums[i]);
            if (i >= k) {
                window.remove((long) nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        System.out.println("Contains nearby almost duplicate: "
                + containsNearbyAlmostDuplicate(nums, 3, 0));
    }
}
