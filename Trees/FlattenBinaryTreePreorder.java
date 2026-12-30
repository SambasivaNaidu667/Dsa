package Trees;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Flatten a binary tree in place into a right-skewed list following
 * preorder traversal. Every left child in the result must be null.
 *
 * A stack processes nodes in preorder; push right before left so left is
 * visited first, then link each node to its successor.
 *
 * Time: O(n). Space: O(h), where h is tree height.
 */
public class FlattenBinaryTreePreorder {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static void flatten(TreeNode root) {
        if (root == null) {
            return;
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        TreeNode previous = null;
        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            if (previous != null) {
                previous.left = null;
                previous.right = current;
            }
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
            previous = current;
        }
        previous.left = null;
        previous.right = null;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(3);
        flatten(root);
        System.out.println(root.right.value);
    }
}
