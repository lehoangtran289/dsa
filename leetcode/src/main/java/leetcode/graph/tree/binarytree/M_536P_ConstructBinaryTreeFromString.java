package leetcode.graph.tree.binarytree;

public class M_536P_ConstructBinaryTreeFromString {
    static void main() {
        System.out.println(str2tree("-4(2(3)(1))(6(5)(7))"));
    }

    /**
     * Idea: Use global var 'pos' to track currently processing position, avoid another loop to find mid )(
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    private static int pos = 0;

    public static TreeNode str2tree(String s) {
        if (pos >= s.length()) return null;

        // build root node
        int sign = s.charAt(pos) == '-' ? -1 : 1;
        int rootVal = 0;

        while (pos < s.length()) {
            char c = s.charAt(pos);
            if (c == '(' || c == ')') break;
            if (c != '-') rootVal = rootVal * 10 + (c - '0');
            pos++;
        }
        TreeNode root = new TreeNode(rootVal * sign);

        // left subtree
        if (pos < s.length() && s.charAt(pos) == '(') {
            pos++; // skip (
            root.left = str2tree(s);
            pos++; // skip )
        }

        // right subtree
        if (pos < s.length() && s.charAt(pos) == '(') {
            pos++; // skip (
            root.right = str2tree(s);
            pos++; // skip )
        }

        return root;
    }

    // ---------------------------

    /**
     * Intuition: parse root value, then find mid )( to recursively parse left and right subtree
     * ---
     * TC: O(N^2)
     * SC: O(N)
     */
    public TreeNode str2tree2(String s) {
        return str2tree(s, 0, s.length() - 1);
    }

    private TreeNode str2tree(String s, int start, int end) {
        if (start > end) return null;

        // build root node
        boolean isNegative = s.charAt(start) == '-';
        int rootVal = 0;

        while (start <= end) {
            char c = s.charAt(start);
            if (c == '(' || c == ')') break;
            if (c != '-') rootVal = rootVal * 10 + (c - '0');
            start++;
        }

        rootVal = isNegative ? -rootVal : rootVal;
        TreeNode root = new TreeNode(rootVal);

        // find mid point
        int mid = start;
        int score = 0;
        while (mid <= end) {
            if (s.charAt(mid) == ')') score--;
            if (s.charAt(mid) == '(') score++;
            if (score == 0) break;
            mid++;
        }

        // recursively parse left and right subtree
        root.left = str2tree(s, start + 1, mid - 1); // mid - 1 = skip )
        root.right = str2tree(s, mid + 2, end - 1); // mid + 2 = skip )(
        return root;
    }
}
