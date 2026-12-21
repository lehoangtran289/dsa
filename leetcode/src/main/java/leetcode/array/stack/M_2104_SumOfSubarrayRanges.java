package leetcode.array.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class M_2104_SumOfSubarrayRanges {
    static void main() {
        System.out.println(subArrayRanges(new int[]{1, 2, 3})); // 4
        System.out.println(subArrayRanges(new int[]{1, 3, 3})); // 4
    }

    /**
     * Idea: sum of all subarray ranges = sum of all largest - sum of all smallest element
     * For each element, find all number of subarrays that it is either smallest/largest
     * ---
     * e.g.,  smallest subarrays: all bigger/equals num to the left <- nums[i] -> all bigger/equals num to the right
     *   => sum = (i - l) * (r - i) * nums[i];
     *   => Use mono stack
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public static long subArrayRanges(int[] nums) {
        long largestSum = getSum(nums, true);
        long smallestSum = getSum(nums, false);
        return largestSum - smallestSum;
    }

    private static long getSum(int[] nums, boolean findMax) {
        int sign = findMax ? -1 : 1;
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);

        Deque<Integer> stack = new ArrayDeque<>();

        // find next greater-or-equal / smaller-or-equal
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && nums[i] * sign >= nums[stack.peek()] * sign) {
                right[stack.pop()] = i;
            }
            stack.push(i);
        }

        stack = new ArrayDeque<>();

        // find previous STRICTLY greater-or-equal / smaller-or-equal
        // To avoid double count subarray
        for (int i = n - 1; i >= 0; --i) {
            while (!stack.isEmpty() && nums[i] * sign > nums[stack.peek()] * sign) {
                left[stack.pop()] = i;
            }
            stack.push(i);
        }

        long res = 0;
        for (int i = 0; i < n; ++i) {
            res += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return res;
    }

}
