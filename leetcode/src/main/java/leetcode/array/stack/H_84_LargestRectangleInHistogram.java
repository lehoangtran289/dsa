package leetcode.array.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class H_84_LargestRectangleInHistogram {
    static void main() {
        System.out.println(largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3})); // 10
    }

    /**
     * Idea: For each heights[i], find largest rectangle width at this index, then compare all rectangle together.
     * -> Find next smaller element on left & right, as left[i] & right[i] ~ every element in between has height = heights[i]
     * -> Use monotonic stack to find next/previous smaller element.
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;

        int[] leftSmallerIds = new int[n];
        int[] rightSmallerIds = new int[n];
        Arrays.fill(leftSmallerIds, -1);
        Arrays.fill(rightSmallerIds, n);

        Deque<Integer> stack = new ArrayDeque<>();

        // build next smaller element
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                rightSmallerIds[stack.pop()] = i;
            }
            stack.push(i);
        }

        stack.clear();

        // build previous smaller element
        for (int i = n - 1; i >= 0; --i) {
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                leftSmallerIds[stack.pop()] = i;
            }
            stack.push(i);
        }

        // build rectangle at each index and find result
        int res = 0;
        for (int i = 0; i < n; ++i) {
            int rectangle = (rightSmallerIds[i] - leftSmallerIds[i] - 1) * heights[i];
            res = Math.max(res, rectangle);
        }
        return res;
    }
}
