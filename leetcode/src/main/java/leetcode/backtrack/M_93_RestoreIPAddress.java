package leetcode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class M_93_RestoreIPAddress {

    private final List<String> result = new ArrayList<>();
    private String s;

    /**
     * TC: O(M^N * N), separate input string into N integers (4), each of at most M digits (3)
     */
    public List<String> restoreIpAddresses(String s) {
        if (s.length() < 4 || s.length() > 12) return new ArrayList<>();
        this.s = s;

        backtrack(0, new ArrayList<>());
        return result;
    }

    private void backtrack(int start, List<String> components) {
        // base cases
        if (start == s.length()) {
            if (components.size() == 4) result.add(String.join(".", components));
            return;
        }
        if (components.size() > 4) return;

        // try possible next components
        int num = 0;
        for (int i = start; i < Math.min(start + 3, s.length()); ++i) {
            num = num * 10 + (s.charAt(i) - '0');

            // pruning
            if (num > 255 || (s.charAt(start) == '0' && i != start)) break;

            // backtrack
            components.add(num + "");
            backtrack(i + 1, components);
            components.removeLast();
        }
    }
}
