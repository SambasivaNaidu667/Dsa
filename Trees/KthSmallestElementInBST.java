package Trees;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Return the kth smallest value in a binary search tree (1-indexed).
 *
 * Iterative inorder traversal visits BST values in ascending order, so the
 * kth value visited is the answer.
 *
 * Time: O(h + k), where h is the tree height.
 * Space: O(h) for the traversal stack.
 */
public class KthSmallestElementInBST {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static int kthSmallest(TreeNode root, int k) {
        if (k < 1) {
            throw new IllegalArgumentException("k must be positive.");
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        int visited = 0;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            current = stack.pop();
            if (++visited == k) {
                return current.value;
            }
            current = current.right;
        }

        throw new IllegalArgumentException("k exceeds the number of nodes.");
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);

        System.out.println(kthSmallest(root, 3)); // 3
    }
}
