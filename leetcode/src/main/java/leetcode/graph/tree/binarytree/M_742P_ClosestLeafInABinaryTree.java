package leetcode.graph.tree.binarytree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class M_742P_ClosestLeafInABinaryTree {

    /**
     * Idea: find closest leaf node -> BFS from target node
     * => Build graph, detect target node, then use BFS to find closest leaf node
     * ---
     * TC: O(2N), build graph O(N) + traverse from target O(N)
     * SC: O(N)
     */
    public static int findClosestLeaf2(TreeNode root, int k) {
        // target node with val = k
        TreeNode startNode = null;

        // Build graph using BFS
        Map<TreeNode, List<TreeNode>> graph = new HashMap<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            graph.putIfAbsent(cur, new ArrayList<>());

            // detect target node
            if (cur.val == k) startNode = cur;

            if (cur.left != null) {
                graph.putIfAbsent(cur.left, new ArrayList<>());
                graph.get(cur).add(cur.left);
                graph.get(cur.left).add(cur);
                queue.add(cur.left);
            }

            if (cur.right != null) {
                graph.putIfAbsent(cur.right, new ArrayList<>());
                graph.get(cur).add(cur.right);
                graph.get(cur.right).add(cur);
                queue.add(cur.right);
            }
        }

        // BFS to find closest leaf
        queue = new ArrayDeque<>();
        Set<TreeNode> visited = new HashSet<>();
        queue.add(startNode);
        visited.add(startNode);

        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            if (cur.left == null && cur.right == null) return cur.val;

            for (TreeNode neighbor : graph.get(cur)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return -1;
    }

    // -------------------------------------------------

    /**
     * Intuition idea: bruteforce, get all leaf nodes and calculate distance to target.
     * ---
     * TC: O(N^2)
     * SC: O(N)
     */
    public int findClosestLeaf(TreeNode root, int k) {
        // get all leafNodes
        List<Integer> leafNodes = new ArrayList<>();
        getLeafNodes(root, leafNodes);

        // for each leafNode, calculate distance to k
        int minDist = 1 << 30;
        int res = root.val;

        for (int leaf : leafNodes) {
            TreeNode lca = LCA(root, k, leaf);
            int dist = depth(lca, k) + depth(lca, leaf);

            if (dist < minDist) {
                minDist = dist;
                res = leaf;
            }
        }
        return res;
    }

    private TreeNode LCA(TreeNode root, int p, int q) {
        // base cases
        if (root == null) return null;
        if (root.val == p || root.val == q) return root;

        // dfs left and right subtrees
        TreeNode left = LCA(root.left, p, q);
        TreeNode right = LCA(root.right, p, q);

        // combine
        if (left != null && right != null) return root;
        return left == null ? right : left;
    }

    private int depth(TreeNode root, int target) {
        if (root == null) return -1;
        if (root.val == target) return 0;

        int left = depth(root.left, target);
        if (left != -1) return left + 1;

        int right = depth(root.right, target);
        if (right != -1) return right + 1;

        return -1;
    }

    private void getLeafNodes(TreeNode root, List<Integer> leafNodes) {
        if (root == null) return;

        if (root.left == null && root.right == null) {
            leafNodes.add(root.val);
            return;
        }

        getLeafNodes(root.left, leafNodes);
        getLeafNodes(root.right, leafNodes);
    }
}
