package Trees;

/**
 * Problem: Determine whether a binary tree is a mirror of itself.
 *
 * Two subtrees mirror each other when their roots match and their outer and
 * inner child pairs are mirrors.
 *
 * Time: O(n), where n is the number of nodes.
 * Space: O(h) for the recursion stack.
 */
public class SymmetricTree {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static boolean isSymmetric(TreeNode root) {
        return root == null || areMirrors(root.left, root.right);
    }

    private static boolean areMirrors(TreeNode first, TreeNode second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.value == second.value
                && areMirrors(first.left, second.right)
                && areMirrors(first.right, second.left);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(2);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(3);
        System.out.println(isSymmetric(root));
    }
}
