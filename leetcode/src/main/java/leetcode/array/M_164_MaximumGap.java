package leetcode.array;

public class M_164_MaximumGap {
    static void main() {
        System.out.println(maximumGap(new int[]{3, 6, 9, 1})); // 3
    }

    /**
     * Intuition solution: Only need to maintain unique numbers, duplicate numbers don't matter
     * Use a boolean[] seen array to store which number has been seen.
     * Traverse seen[] array to find maximum consecutive diff.
     * -> TC: O(max), SC: O(max), not possible since max num = 10^9
     * ---
     * Solution: bucket sort
     * We have n numbers, and we know max & min value, we can estimate minimum possible maximum gap, which happens when we distribute n numbers evenly in [min, max] range => the gap = (max - min) / (n - 1)
     * We create buckets whose width = min max gap value
     * Since diff of any 2 numbers within a bucket < that gap -> we only have to consider gap between buckets to find our answer (max gap)
     */
    public static int maximumGap(int[] nums) {
        if (nums.length < 2) return 0;

        // find max, min value of original arrays -> buckets boundary
        int min = 1 << 30, max = 0;
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        // calculate each bucket width and the number of total buckets
        int bucketWidth = Math.max(1, (max - min) / (nums.length - 1));
        int bucketCount = (max - min) / bucketWidth + 1;

        // init buckets array whose element store max, min values
        int[][] buckets = new int[bucketCount][2];
        for (int i = 0; i < buckets.length; ++i) {
            buckets[i][0] = 1 << 30;
            buckets[i][1] = -1 << 30;
        }

        // calculate each bucket's max & min values
        for (int num : nums) {
            int bucketIdx = (num - min) / bucketWidth;
            buckets[bucketIdx][0] = Math.min(buckets[bucketIdx][0], num);
            buckets[bucketIdx][1] = Math.max(buckets[bucketIdx][1], num);
        }

        // find gap between buckets
        int res = 0;
        int prev = buckets[0][1];

        for (int i = 1; i < buckets.length; ++i) {
            if (buckets[i][0] == 1 << 30) continue;

            res = Math.max(res, buckets[i][0] - prev);
            prev = buckets[i][1];
        }

        return res;
    }
}
