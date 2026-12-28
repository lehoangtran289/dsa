package leetcode.graph.dijkstra;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class M_2473_MinimumCostToBuyApples {

    /**
     * Idea: multi-source dijkstra, since we want to find min cost from each of the original cities (nodes)
     * ---
     * TC: O((N + M) * logN), N = number of cities, M = number of roads
     * SC: O(N + M)
     */
    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        // build adjacent list graph -> O(N + M)
        List<int[]>[] graph = new List[n];

        for (int i = 0; i < n; ++i) {
            graph[i] = new ArrayList<>();
        }

        for (int[] road : roads) {
            int from = road[0] - 1;
            int to = road[1] - 1;
            int cost = road[2];

            graph[from].add(new int[]{to, cost});
            graph[to].add(new int[]{from, cost});
        }

        // init dijkstra states -> O(N)
        long[] res = new long[n];
        for (int i = 0; i < n; ++i) {
            res[i] = appleCost[i];
        }

        // minHeap to store [next city, curCost]
        PriorityQueue<long[]> minHeap = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        for (int i = 0; i < n; ++i) {
            minHeap.add(new long[]{i, res[i]});
        }

        while (!minHeap.isEmpty()) { // O((N + M) * logN), number of push pop
            long[] cur = minHeap.poll();
            int city = (int) cur[0];
            long cost = cur[1];

            if (cost > res[city]) continue;

            for (int[] neighbor : graph[city]) {
                int nextCity = neighbor[0];
                long nextCost = cost + (long) neighbor[1] * (k + 1); // account for returning cost

                if (nextCost < res[nextCity]) {
                    res[nextCity] = nextCost;
                    minHeap.add(new long[]{nextCity, nextCost});
                }
            }
        }

        return res;
    }
}
