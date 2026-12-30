package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Problem: Return all node values exactly distance k from a target node in a
 * binary tree. The target is identified by object identity.
 *
 * Record parent links, then breadth-first search through parent and child
 * neighbors until distance k.
 *
 * Time: O(n). Space: O(n).
 */
public class NodesAtDistanceK {
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    private static final class Visit {
        private final TreeNode node;
        private final int distance;

        private Visit(TreeNode node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    public static List<Integer> distanceK(
            TreeNode root, TreeNode target, int k) {
        List<Integer> result = new ArrayList<>();
        if (root == null || target == null || k < 0) {
            return result;
        }

        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Deque<TreeNode> nodes = new ArrayDeque<>();
        nodes.push(root);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            if (node.left != null) {
                parent.put(node.left, node);
                nodes.push(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                nodes.push(node.right);
            }
        }
        if (target != root && !parent.containsKey(target)) {
            return result;
        }

        Set<TreeNode> visited = new HashSet<>();
        Deque<Visit> queue = new ArrayDeque<>();
        queue.offer(new Visit(target, 0));
        visited.add(target);
        while (!queue.isEmpty()) {
            Visit visit = queue.poll();
            if (visit.distance == k) {
                result.add(visit.node.value);
                continue;
            }

            addNeighbor(visit.node.left, visit.distance + 1, visited, queue);
            addNeighbor(visit.node.right, visit.distance + 1, visited, queue);
            addNeighbor(parent.get(visit.node), visit.distance + 1, visited, queue);
        }
        return result;
    }

    private static void addNeighbor(
            TreeNode node, int distance, Set<TreeNode> visited, Deque<Visit> queue) {
        if (node != null && visited.add(node)) {
            queue.offer(new Visit(node, distance));
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        System.out.println(distanceK(root, root.left, 2));
    }
}
