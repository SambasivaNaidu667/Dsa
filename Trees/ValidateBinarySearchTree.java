package Trees;

/**
 * Problem: Determine whether a binary tree satisfies the strict BST property.
 *
 * Each node must be strictly between the bounds inherited from its ancestors.
 * Long bounds allow valid integer values at both Integer.MIN_VALUE and
 * Integer.MAX_VALUE.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack, where h is the tree height.
 */
public class ValidateBinarySearchTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isValidBST(TreeNode node, long lower, long upper) {
        if (node == null) {
            return true;
        }
        if (node.value <= lower || node.value >= upper) {
            return false;
        }
        return isValidBST(node.left, lower, node.value)
                && isValidBST(node.right, node.value, upper);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        System.out.println(isValidBST(root)); // true

        root.right.left = new TreeNode(1);
        System.out.println(isValidBST(root)); // false
    }
}
