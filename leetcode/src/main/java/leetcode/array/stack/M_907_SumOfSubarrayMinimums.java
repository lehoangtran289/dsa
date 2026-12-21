package leetcode.array.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class M_907_SumOfSubarrayMinimums {

    /**
     * Sum of min in all subarrays
     * Idea: for each element, we need to find all subarrays that this element is min value.
     * e.g: left[i] = previous smaller-or-equal element <- arr[i] -> right[i] = next smaller element
     * -> number of subarrays with arr[i] is min element =  (i - left[i]) * (right[i] - i);
     * -> Use monotonic stack to find next/previous smaller element
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public int sumSubarrayMins(int[] arr) {
        final int MOD = (int) 1e9 + 7;
        int n = arr.length;

        int[] leftSmallerIds = new int[n];
        int[] rightSmallerIds = new int[n];
        Arrays.fill(leftSmallerIds, -1);
        Arrays.fill(rightSmallerIds, n);

        Deque<Integer> stack = new ArrayDeque<>();

        // build previous smaller element array
        for (int i = n - 1; i >= 0; --i) {
            while (!stack.isEmpty() && arr[i] <= arr[stack.peek()]) {
                leftSmallerIds[stack.pop()] = i;
            }
            stack.push(i);
        }

        // build next smaller element array
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && arr[i] < arr[stack.peek()]) {
                rightSmallerIds[stack.pop()] = i;
            }
            stack.push(i);
        }

        // calculate result
        long res = 0;
        for (int i = 0; i < n; ++i) {
            int subarrayCount = (i - leftSmallerIds[i]) * (rightSmallerIds[i] - i);
            res = (res + (long) subarrayCount * arr[i]) % MOD;
        }
        return (int) res;
    }
}
