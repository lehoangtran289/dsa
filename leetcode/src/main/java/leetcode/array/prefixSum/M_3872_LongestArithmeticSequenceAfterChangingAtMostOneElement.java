package leetcode.array.prefixSum;

public class M_3872_LongestArithmeticSequenceAfterChangingAtMostOneElement {

    /**
     * Arithmetic subarray = constant diff between consecutive elements
     * ---
     * Idea: prefix[i] = max length of valid subarray ending at i-th
     suffix[i] = max length of valid subarray starting at i-th
     [9, 7, 5, 10, 1]
     -> prefix[] = [1, 2, 3, 2, 2]
     suffix[] = [3, 2, 2, 2, 1]

     Try all index i-th, if (nums[i - 1] + nums[i + 1]) % 2 == 0, and sum / 2 = diff => merge
     ---
     TC: O(N)
     SC: O(N)
     */
    public static int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return 2;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // build prefix array
        prefix[0] = 1;
        prefix[1] = 2;
        for (int i = 2; i < n; ++i) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 2;
            }
        }

        // build suffix array
        suffix[n - 1] = 1;
        suffix[n - 2] = 2;
        for (int i = n - 3; i >= 0; --i) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 2;
            }
        }

        // traverse through each index & try to merge
        int res = 2;

        for (int i = 0; i < n; ++i) {
            int leftLength = i > 0 ? prefix[i - 1] : 0;
            int rightLength = i < n - 1 ? suffix[i + 1] : 0;

            // Case 1: Extend either side
            res = Math.max(res, Math.max(leftLength, rightLength) + 1);

            // Case 2: Merge both sides
            int gap = (i != n - 1 ? nums[i + 1] : 0) - (i != 0 ? nums[i - 1] : 0);
            if (gap % 2 != 0) continue; // diff must be int

            int diff = gap / 2;

            // keep 1 left element if leftDiff != diff
            if (i >= 2 && nums[i - 1] - nums[i - 2] != diff) {
                leftLength = 1;
            }

            // keep 1 right element if rightDiff != diff
            if (i <= n - 3 && nums[i + 2] - nums[i + 1] != diff) {
                rightLength = 1;
            }

            // merge
            res = Math.max(res, leftLength + rightLength + 1);
        }

        return res;
    }
}
