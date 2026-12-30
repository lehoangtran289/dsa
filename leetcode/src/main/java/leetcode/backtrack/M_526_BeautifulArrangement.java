package leetcode.backtrack;

public class M_526_BeautifulArrangement {

    private int res;
    private int n;

    /**
     * Permutation using bitmask, instead of visited[] boolean array
     */
    public int countArrangement(int n) {
        this.n = n;
        backtrack(1, 0);
        return res;
    }

    private void backtrack(int pos, int mask) {
        // permutation completes
        if (mask == (1 << n) - 1) {
            res++;
            return;
        }

        for (int i = 0; i < n; ++i) {
            if ((mask >> i & 1) == 1) continue;

            int num = i + 1;
            if (pos % num != 0 && num % pos != 0) continue;

            backtrack(pos + 1, mask | 1 << i);
        }
    }
}
