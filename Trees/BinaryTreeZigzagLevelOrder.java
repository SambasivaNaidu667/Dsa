package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Problem: Return the values of each binary-tree level, alternating between
 * left-to-right and right-to-left order.
 *
 * A deque supports adding and removing from opposite ends as traversal
 * direction alternates.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(w), where w is the maximum tree width.
 */
public class BinaryTreeZigzagLevelOrder {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.add(root);
        boolean leftToRight = true;
        while (!deque.isEmpty()) {
            int levelSize = deque.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                if (leftToRight) {
                    TreeNode node = deque.removeFirst();
                    level.add(node.value);
                    if (node.left != null) {
                        deque.addLast(node.left);
                    }
                    if (node.right != null) {
                        deque.addLast(node.right);
                    }
                } else {
                    TreeNode node = deque.removeLast();
                    level.add(node.value);
                    if (node.right != null) {
                        deque.addFirst(node.right);
                    }
                    if (node.left != null) {
                        deque.addFirst(node.left);
                    }
                }
            }
            levels.add(level);
            leftToRight = !leftToRight;
        }
        return levels;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(zigzagLevelOrder(root));
    }
}
