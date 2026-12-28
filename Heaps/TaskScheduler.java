import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Schedule unit-time tasks with a cooldown between executions of the same
 * task. Return the shortest possible elapsed time.
 *
 * Example:
 * tasks = ['A','A','A','B','B','B'], cooldown = 2 -> 8
 *
 * Solution:
 * A max-heap selects the available task with the most remaining copies. A
 * second priority queue tracks when cooling tasks become available again.
 *
 * Complexity for n tasks:
 * Time: O(n log n).
 * Space: O(n).
 */
public class TaskScheduler {
    private static final class CoolingTask {
        private final int remaining;
        private final long availableAt;

        private CoolingTask(int remaining, long availableAt) {
            this.remaining = remaining;
            this.availableAt = availableAt;
        }
    }

    public static long leastInterval(char[] tasks, int cooldown) {
        if (tasks == null) {
            throw new IllegalArgumentException("Tasks must not be null.");
        }
        if (cooldown < 0) {
            throw new IllegalArgumentException("Cooldown must not be negative.");
        }
        if (tasks.length == 0) {
            return 0;
        }

        int[] frequencies = new int[Character.MAX_VALUE + 1];
        for (char task : tasks) {
            frequencies[task]++;
        }

        PriorityQueue<Integer> mostRemainingFirst =
                new PriorityQueue<>(Comparator.reverseOrder());
        for (int frequency : frequencies) {
            if (frequency > 0) {
                mostRemainingFirst.offer(frequency);
            }
        }

        PriorityQueue<CoolingTask> cooling =
                new PriorityQueue<>(Comparator.comparingLong(task -> task.availableAt));
        long time = 0;
        while (!mostRemainingFirst.isEmpty() || !cooling.isEmpty()) {
            while (!cooling.isEmpty() && cooling.peek().availableAt <= time) {
                mostRemainingFirst.offer(cooling.poll().remaining);
            }

            if (mostRemainingFirst.isEmpty()) {
                time = cooling.peek().availableAt;
                continue;
            }

            int remaining = mostRemainingFirst.poll() - 1;
            if (remaining > 0) {
                cooling.offer(new CoolingTask(
                        remaining, time + (long) cooldown + 1));
            }
            time++;
        }
        return time;
    }

    public static void main(String[] args) {
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println(leastInterval(tasks, 2));
    }
}
