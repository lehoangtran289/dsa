package leetcode.graph.trie;

public class M_208_ImplementTriePrefixTree {

    private final Node root;

    public M_208_ImplementTriePrefixTree() {
        this.root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.links[idx] == null) {
                curr.links[idx] = new Node();
            }
            curr = curr.links[idx];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        Node result = findNode(word);
        return result != null && result.isWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private Node findNode(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.links[idx] == null) return null;
            curr = curr.links[idx];
        }
        return curr;
    }

    static class Node {
        Node[] links = new Node[26];
        boolean isWord;
    }
}
