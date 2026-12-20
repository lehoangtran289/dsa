package leetcode.graph.bfs;

import leetcode.graph.tree.binarytree.TreeNode;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class M_2096P_StepByStepDirectionsFromABinaryTreeNodeToAnother {

    /**
     * Idea: Find LCA, start -> LCA = UUUU, dest -> LCA = traverse parents
     * -> Maintain a map of <node, parent> to find LCA and traverse
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public String getDirections2(TreeNode root, int startValue, int destValue) {
        // BFS to build parent map and find start + dest node
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        Queue<TreeNode> queue = new ArrayDeque<>();

        parentMap.put(root, null);
        queue.add(root);

        TreeNode startNode = null;
        TreeNode destNode = null;

        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();

            if (cur.val == startValue) startNode = cur;
            if (cur.val == destValue) destNode = cur;
            if (startNode != null && destNode != null) break;

            if (cur.left != null) {
                parentMap.put(cur.left, cur);
                queue.add(cur.left);
            }

            if (cur.right != null) {
                parentMap.put(cur.right, cur);
                queue.add(cur.right);
            }
        }

        // Find LCA
        Set<TreeNode> startParents = new HashSet<>();

        TreeNode curNode = startNode;
        while (curNode != null) {
            startParents.add(curNode);
            curNode = parentMap.get(curNode);
        }

        TreeNode lca = destNode;
        while (!startParents.contains(lca)) {
            lca = parentMap.get(lca);
        }

        // build result
        StringBuilder sb = new StringBuilder();

        curNode = startNode;
        while (curNode != lca) {
            sb.append('U');
            curNode = parentMap.get(curNode);
        }

        StringBuilder destToLcaSb = new StringBuilder();
        curNode = destNode;
        while (curNode != lca) {
            TreeNode parent = parentMap.get(curNode);
            destToLcaSb.append(parent.left == curNode ? 'L' : 'R');
            curNode = parent;
        }

        return sb.append(destToLcaSb.reverse()).toString();
    }

    // ---------------------------------------------------------------

    /**
     * Intuition: Build graph from binary tree, maintaining a map of < TreeNode, [Parent, Left, Right] >
     *     Do traditional BFS with path tracking
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public String getDirections(TreeNode root, int startValue, int destValue) {
        TreeNode startNode = null;

        // build graph using BFS
        Map<TreeNode, TreeNode[]> graph = new HashMap<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            graph.putIfAbsent(cur, new TreeNode[3]); // parent, left, right

            if (cur.val == startValue) startNode = cur;

            if (cur.left != null) {
                graph.putIfAbsent(cur.left, new TreeNode[3]);
                graph.get(cur)[1] = cur.left;
                graph.get(cur.left)[0] = cur;
                queue.add(cur.left);
            }

            if (cur.right != null) {
                graph.putIfAbsent(cur.right, new TreeNode[3]);
                graph.get(cur)[2] = cur.right;
                graph.get(cur.right)[0] = cur;
                queue.add(cur.right);
            }
        }

        // BFS
        int[] prev = new int[graph.size() + 1];
        char[] prevDir = new char[graph.size() + 1];

        boolean[] visited = new boolean[graph.size() + 1];

        queue.add(startNode);
        visited[startNode.val] = true;

        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            TreeNode[] neighbors = graph.get(cur);

            for (int i = 0; i < 3; ++i) {
                TreeNode neighbor = neighbors[i];
                if (neighbor == null || visited[neighbor.val]) continue;

                queue.add(neighbor);
                visited[neighbor.val] = true;
                prev[neighbor.val] = cur.val;
                prevDir[neighbor.val] = i == 0 ? 'U' : (i == 1 ? 'L' : 'R');
            }
        }

        // build result string path
        StringBuilder sb = new StringBuilder();
        int cur = destValue;
        while (cur != startValue) {
            sb.append(prevDir[cur]);
            cur = prev[cur];
        }

        return sb.reverse().toString();
    }
}
