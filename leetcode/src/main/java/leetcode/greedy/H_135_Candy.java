package leetcode.greedy;

import java.util.Arrays;

public class H_135_Candy {

    /**
     * Idea: greedily assign candy, init with 1 for all children
     * Traverse 1 -> n: arr[i - 1] < arr[i] -> arr[i] = arr[i - 1] + 1
     * Traverse n-2 -> 0:  arr[i] > arr[i + 1] -> arr[i] = max(arr[i], arr[i + 1] + 1);
     * This could cover the case with consecutive equal ratings.
     * ---
     * TC: O(N)
     * SC: O(N)
     */
    public int candy(int[] ratings) {
        int n = ratings.length;

        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        for (int i = 1; i < n; ++i) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; --i) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        // calculate result
        int res = 0;
        for (int candy : candies) res += candy;
        return res;
    }
}
