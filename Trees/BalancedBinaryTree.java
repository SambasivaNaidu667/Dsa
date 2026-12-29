package Trees;

/**
 * Problem: Determine whether a binary tree is height-balanced.
 *
 * A tree is balanced when the heights of the two subtrees of every node
 * differ by at most one. Return a negative height as soon as imbalance is found.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack, where h is the tree height.
 */
public class BalancedBinaryTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static boolean isBalanced(TreeNode root) {
        return heightOrUnbalanced(root) >= 0;
    }

    private static int heightOrUnbalanced(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = heightOrUnbalanced(node.left);
        if (leftHeight < 0) {
            return -1;
        }
        int rightHeight = heightOrUnbalanced(node.right);
        if (rightHeight < 0 || Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        System.out.println(isBalanced(root));
    }
}
