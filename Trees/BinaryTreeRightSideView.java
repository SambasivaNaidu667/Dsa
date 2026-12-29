package Trees;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Return the values visible when a binary tree is viewed from its
 * right side, ordered from top to bottom.
 *
 * Visit each level from right to left; the first node seen at a depth is the
 * visible node for that level.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack and result, where h is tree height.
 */
public class BinaryTreeRightSideView {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        collectRightFirst(root, 0, view);
        return view;
    }

    private static void collectRightFirst(
            TreeNode node, int depth, List<Integer> view) {
        if (node == null) {
            return;
        }
        if (depth == view.size()) {
            view.add(node.value);
        }
        collectRightFirst(node.right, depth + 1, view);
        collectRightFirst(node.left, depth + 1, view);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);
        System.out.println(rightSideView(root));
    }
}
