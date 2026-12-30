package Trees;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Recover a BST in which exactly two node values were swapped. Return
 * false when the inorder traversal is already strictly increasing.
 *
 * Inorder traversal exposes the misplaced nodes as one or two descending
 * adjacent pairs; swap the first previous node and the last current node.
 *
 * Time: O(n). Space: O(h), where h is tree height.
 */
public class RecoverBinarySearchTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static boolean recoverTree(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        TreeNode previous = null;
        TreeNode first = null;
        TreeNode second = null;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            if (previous != null && previous.value > current.value) {
                if (first == null) {
                    first = previous;
                }
                second = current;
            }
            previous = current;
            current = current.right;
        }

        if (first == null) {
            return false;
        }
        int value = first.value;
        first.value = second.value;
        second.value = value;
        return true;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(2);
        System.out.println(recoverTree(root));
    }
}
