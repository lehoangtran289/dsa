package leetcode.dp;

public class H_2088_CountFertilePyramidsInALand {

    /**
     * Idea: DP, dp[r][c] = max height of pyramid at a cell
     * dp[r][c] = 1 + min(dp[r + 1][c - 1], dp[r + 1][c + 1])
     * ---
     * TC: O(rows * cols)
     * SC: O(rows * cols)
     */
    public int countPyramids(int[][] grid) {
        int res = process(grid);
        flip(grid);
        return res + process(grid);
    }

    public int process(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int res = 0;
        int[][] dp = new int[rows][cols];

        for (int i = rows - 1; i >= 0; --i) {
            for (int j = 0; j < cols; ++j) {
                dp[i][j] = grid[i][j];

                // boundary check
                if (i >= rows - 1 || grid[i + 1][j] != 1 || j - 1 < 0 || j + 1 >= cols) {
                    continue;
                }

                // update pyramid max height
                if (grid[i][j] == 1) {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]);
                }

                // count pyramids
                if (dp[i][j] > 1) {
                    res += Math.max(0, dp[i][j] - 1);
                }
            }
        }

        return res;
    }

    private void flip(int[][] grid) {
        int p1 = 0, p2 = grid.length - 1;
        while (p1 < p2) {
            int[] temp = grid[p1];
            grid[p1] = grid[p2];
            grid[p2] = temp;
            p1++;
            p2--;
        }
    }
}
