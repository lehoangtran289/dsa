package leetcode.array.prefixSum;

public class M_2256_MinimumAverageDifference {
    static void main() {
        System.out.println(minimumAverageDifference(new int[]{2, 5, 3, 9, 5, 3})); // 3
    }

    /**
     Average diff at i = abs of (average[0, i] - average [i + 1, n - 1])
     Maintain prefix sum array and then simulate the problem
     ---
     TC: O(N)
     SC: O(N)
     */
    public static int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n + 1];

        // build prefix sum array
        for (int i = 1; i <= n; ++i) {
            prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
        }

        // calculate average min diff
        long minDiff = 1 << 30;
        int minIndex = -1;

        for (int i = 0; i < n; ++i) {
            long leftSum = prefixSum[i + 1];
            long leftAverage = leftSum / (i + 1);

            long rightSum = prefixSum[n] - prefixSum[i + 1];
            long rightAverage = i == n - 1 ? 0 : rightSum / (n - i - 1);

            long averageDiff = Math.abs(leftAverage - rightAverage);

            if (averageDiff < minDiff) {
                minDiff = averageDiff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
