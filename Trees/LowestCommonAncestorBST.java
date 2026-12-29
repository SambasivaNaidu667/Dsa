package Trees;

/**
 * Problem: Find the lowest common ancestor of two values in a binary search
 * tree. Return null if either value is absent.
 *
 * Search for both values first, then use BST ordering to find their split
 * point, which is their lowest common ancestor.
 *
 * Time: O(h), where h is the tree height.
 * Space: O(1).
 */
public class LowestCommonAncestorBST {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static TreeNode lowestCommonAncestor(
            TreeNode root, int firstValue, int secondValue) {
        if (!contains(root, firstValue) || !contains(root, secondValue)) {
            return null;
        }

        int lower = Math.min(firstValue, secondValue);
        int upper = Math.max(firstValue, secondValue);
        TreeNode current = root;
        while (current != null) {
            if (upper < current.value) {
                current = current.left;
            } else if (lower > current.value) {
                current = current.right;
            } else {
                return current;
            }
        }
        return null;
    }

    private static boolean contains(TreeNode root, int value) {
        TreeNode current = root;
        while (current != null) {
            if (value == current.value) {
                return true;
            }
            current = value < current.value ? current.left : current.right;
        }
        return false;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        System.out.println(lowestCommonAncestor(root, 0, 4).value);
    }
}
