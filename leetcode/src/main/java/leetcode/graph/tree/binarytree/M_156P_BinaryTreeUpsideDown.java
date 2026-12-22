package leetcode.graph.tree.binarytree;

public class M_156P_BinaryTreeUpsideDown {

    /**
     * Recursively follows the leftmost path to find the new root. As recursion unwinds, process flipping
     * The parent's original links are then cleared to prevent cycles.
     * New root is bubbled up from left-most node to original root.
     * ---
     * Time: O(h), where h is the tree height; O(n) in the worst case.
     * Space: O(h) for the recursion stack; O(n) in the worst case.
     */
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        if (root == null || root.left == null) {
            return root;
        }

        // Process left subtree and get the new root
        TreeNode newRoot = upsideDownBinaryTree(root.left);

        // 1. Original root becomes the right child of its original left child
        // 2. Original right child becomes the left child of the original left child
        root.left.right = root;
        root.left.left = root.right;

        // 3. Clear the original root's children to avoid cycles
        root.left = null;
        root.right = null;

        // Return the new root (which bubbles up from the leftmost node)
        return newRoot;
    }
}
