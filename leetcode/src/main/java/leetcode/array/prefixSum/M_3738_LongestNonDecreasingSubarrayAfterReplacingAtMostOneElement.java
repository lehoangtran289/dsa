package leetcode.array.prefixSum;

public class M_3738_LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement {
    static void main() {
        System.out.println(longestSubarray(new int[]{1, 2, 3, 1, 2})); // 4
    }

    /**
     Idea: prefix + suffix array
     pref[i] = max length of non-decreasing subarray ending at i-th
     suff[i] = max length of non-decreasing subarray starting at i-th
     -> For each index i, try to combine subarray ending at i - 1 and subarray starting at i + 1
     ---
     TC: O(N)
     SC: O(N)
     */
    public static int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // build prefix array
        prefix[0] = 1;
        for (int i = 1; i < n; ++i) {
            prefix[i] = nums[i] >= nums[i - 1] ? prefix[i - 1] + 1 : 1;
        }

        // build suffix array
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; --i) {
            suffix[i] = nums[i] <= nums[i + 1] ? suffix[i + 1] + 1 : 1;
        }

        // result = either 1 of 3 cases: join left, join right, join left + right
        int res = 0;

        for (int i = 0; i < n; ++i) {
            int left = i > 0 ? prefix[i - 1] + 1 : 1;
            int right = i < n - 1 ? suffix[i + 1] + 1 : 1;
            res = Math.max(res, Math.max(left, right));

            if (0 < i && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                res = Math.max(res, prefix[i - 1] + suffix[i + 1] + 1);
            }
        }
        return res;
    }
}
