package leetcode.array.twopointers;

public class M_161P_OneEditDistance {

    /**
     * ---
     * Solution 1: Brute force. For each position, try 1 of 3 operation and compare s & t
     * -> TC: O(N^2), traverse + compare
     * ---
     * Solution 2: 2 pointers & keep a variable to check if an edit has been made
     * If sLength < tLength -> can only insert 1 char to s
     * If sLength > tLength -> can only delete 1 char from s
     * If sLength == tLength -> can only replace 1 char from s
     * ---
     * TC: O(N)
     * SC: O(1)
     */
    public boolean isOneEditDistance(String s, String t) {
        if (Math.abs(s.length() - t.length()) > 1) return false;

        int p1 = 0, p2 = 0;
        boolean isEdit = false;

        while (p1 < s.length() && p2 < t.length()) {
            if (s.charAt(p1) == t.charAt(p2)) {
                p1++;
                p2++;
                continue;
            }

            // chars mismatch -> make edit
            if (isEdit) return false;
            isEdit = true;

            if (s.length() >= t.length()) p1++;
            if (s.length() <= t.length()) p2++;
        }

        // if both lengths are equal, we check if exactly 1 edit has been made
        if (s.length() == t.length()) return isEdit;

        // else it doesn't matter if 0 or 1 edit has been made
        // e.g., "ab" and "abc" -> 0 edit after the loop, vs "ab" and "b" -> 1 edit after the loop
        return true;
    }
}
