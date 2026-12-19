package leetcode.graph.tree.binarytree;

public class M_1740P_FindDistanceInABinaryTree {

    /**
     * Idea: dist(p, q) = dist(LCA, p) + dist(LCA, q)
     * ---
     * TC: O(N): LCA() ~ O(N) + depth() ~ O(N)
     * SC: O(N): stack for DFS & recursion
     */
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lca = LCA(root, p, q);
        return depth(lca, p, 0) + depth(lca, q, 0);
    }

    /**
     * Using DFS to find depth of a node. We can use BFS instead.
     */
    private int depth(TreeNode root, int target, int curDepth) {
        if (root == null) return -1;
        if (root.val == target) return curDepth;

        int leftDepth = depth(root.left, target, curDepth + 1);
        if (leftDepth != -1) return leftDepth;

        return depth(root.right, target, curDepth + 1);
    }

    private TreeNode LCA(TreeNode root, int p, int q) {
        if (root == null) return null;
        if (root.val == p || root.val == q) return root;

        TreeNode left = LCA(root.left, p, q);
        TreeNode right = LCA(root.right, p, q);

        if (left != null && right != null) return root;
        return left == null ? right : left;
    }
}
