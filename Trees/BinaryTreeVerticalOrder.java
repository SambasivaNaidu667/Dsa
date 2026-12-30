package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;

/**
 * Problem: Group binary-tree values by vertical column, from left to right.
 * Within a column, return values in level-order, left to right.
 *
 * Breadth-first traversal with horizontal offsets preserves the required
 * order for nodes sharing a column.
 *
 * Time: O(n log c), where c is the number of columns.
 * Space: O(n).
 */
public class BinaryTreeVerticalOrder {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    private static final class ColumnNode {
        private final TreeNode node;
        private final int column;

        private ColumnNode(TreeNode node, int column) {
            this.node = node;
            this.column = column;
        }
    }

    public static List<List<Integer>> verticalOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Map<Integer, List<Integer>> columns = new TreeMap<>();
        Queue<ColumnNode> queue = new ArrayDeque<>();
        queue.offer(new ColumnNode(root, 0));
        while (!queue.isEmpty()) {
            ColumnNode entry = queue.poll();
            columns.computeIfAbsent(entry.column, unused -> new ArrayList<>())
                    .add(entry.node.value);
            if (entry.node.left != null) {
                queue.offer(new ColumnNode(entry.node.left, entry.column - 1));
            }
            if (entry.node.right != null) {
                queue.offer(new ColumnNode(entry.node.right, entry.column + 1));
            }
        }
        result.addAll(columns.values());
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(verticalOrder(root));
    }
}
