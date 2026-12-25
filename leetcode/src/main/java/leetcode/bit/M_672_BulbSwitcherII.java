package leetcode.bit;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class M_672_BulbSwitcherII {
    static void main() {
        System.out.println(flipLights(1000, 1000)); // 8
    }

    /**
     Observation:
     - The order of the presses does not matter
     - Pressing a button twice has the same effect as not pressing at all.
     - 4 buttons -> Use a mask 4 bits corresponding to which of the 4 operations is applied odd number of times.
     - The rest (presses - oddPresses) can come in pairs -> no effect
     ---
     TC: O(16 * n)
     SC: O(n)
     */
    public static int flipLights(int n, int presses) {
        Set<String> seenStates = new HashSet<>();

        for (int mask = 0; mask < (1 << 4); ++mask) {
            // check if we can press at least oddPresses times
            int oddPresses = Integer.bitCount(mask);
            if (oddPresses > presses) continue;

            // remaining presses must come in pairs -> even
            int remaining = presses - oddPresses;
            if ((remaining & 1) == 1) continue;

            // initial state
            boolean[] state = new boolean[n];

            // button 1
            if ((mask & 1) == 1) {
                for (int i = 0; i < n; ++i) {
                    state[i] = !state[i];
                }
            }

            // button 2
            if ((mask >> 1 & 1) == 1) {
                for (int i = 1; i < n; i += 2) {
                    state[i] = !state[i];
                }
            }

            // button 3
            if ((mask >> 2 & 1) == 1) {
                for (int i = 0; i < n; i += 2) {
                    state[i] = !state[i];
                }
            }

            // button 4
            if ((mask >> 3 & 1) == 1) {
                for (int i = 0; i < n; i += 3) {
                    state[i] = !state[i];
                }
            }

            // build state as string
            seenStates.add(Arrays.toString(state));
        }

        return seenStates.size();
    }
}
