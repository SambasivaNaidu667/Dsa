package Trees;

/**
 * Problem: Delete a value from a binary search tree and return the new root.
 *
 * For a node with two children, replace its value with its inorder successor
 * and delete that successor from the right subtree.
 *
 * Time: O(h). Space: O(h) for recursion, where h is tree height.
 */
public class DeleteNodeBST {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.value) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.value) {
            root.right = deleteNode(root.right, key);
        } else if (root.left == null) {
            return root.right;
        } else if (root.right == null) {
            return root.left;
        } else {
            TreeNode successor = root.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            root.value = successor.value;
            root.right = deleteNode(root.right, successor.value);
        }
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root = deleteNode(root, 3);
        System.out.println(root.left == null);
    }
}
