package Trees;

/**
 * Problem: Determine whether a root-to-leaf path sums to the target.
 *
 * Subtract each visited value from the target. A match counts only when the
 * remaining sum is zero at a leaf; reaching a null child is not a path.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack, where h is the tree height.
 */
public class PathSum {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static boolean hasPathSum(TreeNode root, long targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return targetSum == root.value;
        }
        long remaining = targetSum - root.value;
        return hasPathSum(root.left, remaining)
                || hasPathSum(root.right, remaining);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);

        System.out.println(hasPathSum(root, 22)); // true
        System.out.println(hasPathSum(root, 26)); // true
        System.out.println(hasPathSum(root, 5)); // false: root is not a leaf
    }
}
