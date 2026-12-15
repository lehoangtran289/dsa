package leetcode.array.array2d;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class M_1992_FindAllGroupsOfFarmland {
    static void main() {
        System.out.println(Arrays.deepToString(findFarmland(new int[][]{{0}}))); // 0
    }

    /**
     * Intuition approach: only check rectangular when encounter top left element
     * Skip non-top-left element
     * ---
     * TC: O(rows * cols)
     * SC: O(rows * cols) for result
     */
    public static int[][] findFarmland(int[][] land) {
        int rows = land.length, cols = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int i = 0; i < rows; ++i) {
            for (int j = 0; j < cols; ++j) {
                if (land[i][j] == 0) continue;

                // skip non-top-left element
                if (i > 0 && land[i - 1][j] == 1) continue;
                if (j > 0 && land[i][j - 1] == 1) continue;

                // find boundary of the rectangular
                int r = i, c = j;
                while (r < rows && land[r][c] == 1) r++;
                r--;
                while (c < cols && land[r][c] == 1) c++;
                c--;

                groups.add(new int[]{i, j, r, c});
            }
        }

        // build result
        int[][] result = new int[groups.size()][4];
        for (int i = 0; i < result.length; ++i) {
            result[i] = groups.get(i);
        }
        return result;
    }
}
