package Trees;

/**
 * Problem: Return the maximum number of nodes on a root-to-leaf path.
 *
 * A null tree has depth 0. For every other tree, the depth is one plus the
 * larger depth of its left and right subtrees.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack, where h is the tree height.
 */
public class MaximumDepthOfBinaryTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(maxDepth(root)); // 3
    }
}
