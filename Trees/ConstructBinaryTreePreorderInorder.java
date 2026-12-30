package Trees;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Reconstruct a binary tree from its preorder and inorder traversals.
 * The tree values must be unique.
 *
 * The next preorder value is each subtree root. Its inorder position divides
 * the remaining values into the left and right subtrees.
 *
 * Time: O(n). Space: O(n), including the index map and recursion stack.
 */
public class ConstructBinaryTreePreorderInorder {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    private int preorderIndex;
    private Map<Integer, Integer> inorderPositions;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null
                || preorder.length != inorder.length) {
            throw new IllegalArgumentException(
                    "Traversals must be non-null and have equal lengths.");
        }

        inorderPositions = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            if (inorderPositions.put(inorder[i], i) != null) {
                throw new IllegalArgumentException("Tree values must be unique.");
            }
        }
        for (int value : preorder) {
            if (!inorderPositions.containsKey(value)) {
                throw new IllegalArgumentException(
                        "Traversals must contain the same values.");
            }
        }

        preorderIndex = 0;
        TreeNode root = build(preorder, 0, inorder.length - 1);
        if (preorderIndex != preorder.length) {
            throw new IllegalArgumentException("Traversals are inconsistent.");
        }
        return root;
    }

    private TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }
        if (preorderIndex >= preorder.length) {
            throw new IllegalArgumentException("Traversals are inconsistent.");
        }

        int value = preorder[preorderIndex++];
        Integer split = inorderPositions.get(value);
        if (split == null || split < left || split > right) {
            throw new IllegalArgumentException("Traversals are inconsistent.");
        }

        TreeNode root = new TreeNode(value);
        root.left = build(preorder, left, split - 1);
        root.right = build(preorder, split + 1, right);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new ConstructBinaryTreePreorderInorder()
                .buildTree(new int[]{3, 9, 20, 15, 7},
                        new int[]{9, 3, 15, 20, 7});
        System.out.println(root.value);
    }
}
