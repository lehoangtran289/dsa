package leetcode.graph.trie;

import java.util.Arrays;
import java.util.List;

public class _0_Trie {
    public static int[] sumPrefixScores(String[] words) {
        Trie trie = new Trie();
        for (String word : words) {
            trie.insert(word);
        }

        int[] scores = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int score = 0;
            for (int j = 0; j < word.length(); j++) {
                String prefix = word.substring(0, j + 1);
                if (trie.search(prefix)) {
                    score += j + 1;
                }
            }
            scores[i] = score;
        }
        return scores;
    }

    static void main() {
        System.out.println(Arrays.toString(sumPrefixScores(new String[]{"abc", "ab", "bc", "b"})));

        Trie trie = new Trie();
        for (String s : Arrays.asList("and", "ant", "do", "geek", "dad", "ball")) {
            trie.insert(s);
        }

        List<String> searchKeys = Arrays.asList("do", "gee", "bat");
        for (String s : searchKeys) {
            System.out.print("Key : " + s + " -> ");
            if (trie.search(s))
                System.out.println("Present");
            else
                System.out.println("Not Present");
        }

        trie.display(trie.root, new char[100], 0);
    }

    static class Node {
        Node[] links = new Node[26];
        boolean isLeaf;
    }

    static class Trie {
        private final Node root;

        Trie() {
            root = new Node();
        }

        void insert(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.links[idx] == null) {
                    curr.links[idx] = new Node();
                }
                curr = curr.links[idx];
            }
            curr.isLeaf = true;
        }

        public boolean search(String word) {
            Node result = findNode(word);
            return result != null && result.isLeaf;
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

        void display(Node node, char[] str, int level) {
            if (node.isLeaf) {
                str[level] = '\0';
                System.out.println(new String(str, 0, level));
            }
            for (int i = 0; i < 26; i++) {
                if (node.links[i] != null) {
                    str[level] = (char) (i + 'a');
                    display(node.links[i], str, level + 1);
                }
            }
        }
    }
}
