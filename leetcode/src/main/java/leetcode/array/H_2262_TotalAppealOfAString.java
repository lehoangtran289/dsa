package leetcode.array;

import java.util.Arrays;

public class H_2262_TotalAppealOfAString {

    /**
     * Observation: Appeal sum of all substrings ending at i = Appeal sum at (i-1)
     *      + (i + 1) if s[i] has not been seen before
     *   OR + (i - lastSeen[s[i]])
     *   -> Maintain a running sum
     *   => Result = sum of appeal sum of substrings ending at each position.
     * ---
     * TC: O(N)
     * SC: O(1)
     */
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        long result = 0;
        long currAppealSum = 0;

        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < n; ++i) {
            int charIdx = s.charAt(i) - 'a';

            if (lastSeen[charIdx] == -1) {
                currAppealSum += i + 1;
            } else {
                currAppealSum += i - lastSeen[charIdx];
            }

            result += currAppealSum;
            lastSeen[charIdx] = i;
        }

        return result;
    }
}
