import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Problem:
 * Choose at most k projects. Each project has a profit and minimum required
 * capital; completing a project adds its profit to available capital. Return
 * the greatest final capital achievable.
 *
 * Example:
 * projects = [[1,0],[2,1],[3,1]], k = 2, initialCapital = 0 -> 4
 *
 * Solution:
 * A min-heap orders projects by required capital. Move affordable projects
 * into a max-heap by profit and repeatedly choose the most profitable one.
 *
 * Complexity for n projects:
 * Time: O(n log n).
 * Space: O(n).
 */
public class MaximizeCapital {
    private static final class Project {
        private final int profit;
        private final int requiredCapital;

        private Project(int profit, int requiredCapital) {
            this.profit = profit;
            this.requiredCapital = requiredCapital;
        }
    }

    public static long maximize(
            int[][] projects, int maxProjects, long initialCapital) {
        if (projects == null) {
            throw new IllegalArgumentException("Projects must not be null.");
        }
        if (maxProjects < 0) {
            throw new IllegalArgumentException("Project limit must not be negative.");
        }

        PriorityQueue<Project> byCapital = new PriorityQueue<>(
                Comparator.comparingInt(project -> project.requiredCapital));
        for (int[] project : projects) {
            if (project == null || project.length != 2) {
                throw new IllegalArgumentException(
                        "Each project must contain profit and required capital.");
            }
            byCapital.offer(new Project(project[0], project[1]));
        }

        PriorityQueue<Integer> affordableProfits =
                new PriorityQueue<>(Comparator.reverseOrder());
        long capital = initialCapital;
        for (int selected = 0; selected < maxProjects; selected++) {
            while (!byCapital.isEmpty()
                    && byCapital.peek().requiredCapital <= capital) {
                affordableProfits.offer(byCapital.poll().profit);
            }
            if (affordableProfits.isEmpty() || affordableProfits.peek() <= 0) {
                break;
            }
            capital += affordableProfits.poll();
        }
        return capital;
    }

    public static void main(String[] args) {
        int[][] projects = {{1, 0}, {2, 1}, {3, 1}};
        System.out.println(maximize(projects, 2, 0));
    }
}
