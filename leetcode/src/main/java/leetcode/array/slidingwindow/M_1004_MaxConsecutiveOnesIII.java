package leetcode.array.slidingwindow;

public class M_1004_MaxConsecutiveOnesIII {
    static void main() {

    }

    /**
     * Observation: If window [i, j] is valid, any sub-window inside it is also valid, [i:j+1] is not guaranteed to be valid.
     * -> For each right index j, we find first left index i that [i:j] valid.
     * -> i and j only move to the right => Sliding window
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public static int longestOnes(int[] nums, int k) {
        int res = 0;
        int zeroCount = 0;
        int l = 0;

        for (int r = 0; r < nums.length; ++r) {
            if (nums[r] == 0) zeroCount++;

            while (l <= r && zeroCount > k) {
                if (nums[l] == 0) zeroCount--;
                l++;
            }

            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
