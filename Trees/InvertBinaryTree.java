package Trees;

/**
 * Problem: Mirror a binary tree in place and return its root.
 *
 * Swap the children at each node, then invert both resulting subtrees.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack, where h is the tree height.
 */
public class InvertBinaryTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode originalLeft = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(originalLeft);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        invertTree(root);
        System.out.println(root.left.value + " " + root.right.value); // 7 2
    }
}
