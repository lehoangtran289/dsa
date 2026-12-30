package leetcode.bit;

import java.util.Arrays;

public class H_3530_MaximumProfitFromValidTopologicalOrderInDAG {

    /**
     Idea: Bitmask DP, mask = current state where 1 means processed nodes, 0 means to-be-processed nodes
     We try every possible next state, record processed state using bitmask
     - a node can only be processed when: its predecessor node(s) are all processed

     dp[mask] = max profit achievable after processing exactly the nodes represented by mask
     dp[nextMask] = max(dp[nextMask], dp[curMask] + score[i] * multiplier)
     multiplier simply = # set bits in mask

     ---
     TC: O(N * 2^N)
     SC: O(2^N)
     */
    public int maxProfit(int n, int[][] edges, int[] score) {
        // build predecessor array, where pre[v] contains u where exists u -> v
        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= 1 << edge[0];
        }

        // init dp states
        int stateCount = 1 << n;
        int[] dp = new int[stateCount];

        Arrays.fill(dp, -1); // -1 = unreachable states
        dp[0] = 0;

        // The incremental loop over mask works because
        // every transition adds exactly one vertex to the current subset,
        // which always produces a numerically larger mask.
        for (int mask = 0; mask < stateCount; ++mask) {
            if (dp[mask] == -1) continue;

            int multiplier = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; ++v) {
                int bit = 1 << v;

                if ((mask & bit) != 0) continue; // v already processed

                if ((mask & pre[v]) != pre[v]) continue; // pre[v] not processed

                int nextMask = mask | bit;
                dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[v] * multiplier);
            }
        }

        return dp[stateCount - 1];
    }
}
