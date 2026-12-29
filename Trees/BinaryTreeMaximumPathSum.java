package Trees;

/**
 * Problem: Find the largest sum of any path in a binary tree. A path may
 * start and end at any nodes but must follow parent-child edges.
 *
 * At each node, combine its value with the positive gains from its children
 * for a path passing through that node; return the best one-sided gain upward.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack.
 */
public class BinaryTreeMaximumPathSum {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    private long maximum;

    public long maxPathSum(TreeNode root) {
        if (root == null) {
            throw new IllegalArgumentException("Tree must not be empty.");
        }
        maximum = Long.MIN_VALUE;
        maximumGain(root);
        return maximum;
    }

    private long maximumGain(TreeNode node) {
        if (node == null) {
            return 0;
        }

        long leftGain = Math.max(0, maximumGain(node.left));
        long rightGain = Math.max(0, maximumGain(node.right));
        maximum = Math.max(maximum, (long) node.value + leftGain + rightGain);
        return node.value + Math.max(leftGain, rightGain);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(new BinaryTreeMaximumPathSum().maxPathSum(root));
    }
}
