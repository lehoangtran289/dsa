package leetcode.math;

public class M_3732_MaximumProductOfThreeElementsAfterOneReplacement {

    /**
     * Idea: assume a >= b >= c, having that: a * b * c <= |a * b * c| <= |a * b| * 10^5
     * -> We find 2 max elements
     * ---
     * TC: O(N)
     * SC: O(1)
     */
    public long maxProduct(int[] nums) {
        int max1 = 0, max2 = 0;

        for (int num : nums) {
            num = Math.abs(num);
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return (long) max1 * max2 * 100_000;
    }
}
