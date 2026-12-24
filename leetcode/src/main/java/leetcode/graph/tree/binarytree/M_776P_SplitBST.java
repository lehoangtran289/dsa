package leetcode.graph.tree.binarytree;

public class M_776P_SplitBST {

    /**
     * Idea: At a specific root node:
     *      If root.val <= target, root & left subtree belongs to smaller tree, we split right subtree, attach the smaller part of the split right subtree as new right child to root.
     *      If root.val > target, root & right subtree belongs to bigger tree, we split left subtree,
     attach the bigger part of the split left subtree as new left child to root.
     *
     * res[0] = smaller subtree with root <= target
     * res[1] = bigger subtree with root > target
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public TreeNode[] splitBST(TreeNode root, int target) {
        return split(root, target);
    }

    private TreeNode[] split(TreeNode root, int target) {
        if (root == null) return new TreeNode[2];

        // root & left subtree belongs to smaller subtree
        if (root.val <= target) {
            TreeNode[] right = split(root.right, target);
            root.right = right[0]; // attach smaller subtree as root's right child
            return new TreeNode[]{root, right[1]};
        }

        // root & right subtree belongs to bigger subtree
        TreeNode[] left = split(root.left, target);
        root.left = left[1]; // attach bigger subtree as root's left child
        return new TreeNode[]{left[0], root};
    }
}
