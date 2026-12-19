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
     * Lowest Common Ancestor. Idea: At a root, there are 3 cases:
     * - p in left subtree & q in right subtree
     * - p & q in same subtree
     * - p & q not in current root's tree
     */
    private TreeNode LCA(TreeNode root, int p, int q) {
        // base cases
        if (root == null) return null;
        if (root.val == p || root.val == q) return root;

        // dfs
        TreeNode left = LCA(root.left, p, q);
        TreeNode right = LCA(root.right, p, q);

        if (left != null && right != null) return root;
        return left == null ? right : left;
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

    private int depth(TreeNode root, int target) {
        if (root == null) return -1;
        if (root.val == target) return 0;

        // if target in left subtree
        int left = depth(root.left, target);
        if (left != -1) return left + 1;

        // target in right subtree
        int right = depth(root.right, target);
        if (right != -1) return right + 1;

        return depth(root.right, target) + 1;
    }
}
