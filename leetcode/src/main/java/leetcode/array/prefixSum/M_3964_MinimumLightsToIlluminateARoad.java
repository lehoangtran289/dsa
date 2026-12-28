package leetcode.array.prefixSum;

public class M_3964_MinimumLightsToIlluminateARoad {
    static void main() {
        System.out.println(minLights(new int[]{0, 0, 0})); // 1
        System.out.println(minLights(new int[]{0, 0, 0, 0})); // 2
        System.out.println(minLights(new int[]{0, 0, 0, 2, 0})); // 1
    }

    /**
     lights[i] = v => cover the interval [i-v,i+v]
     => Merge original intervals and count the number of gap indices

     Use a difference array to track covered ranges -> any index with prefix sum = 0 is uncovered
     -> every 3 consecutive uncovered indices needs 1 additional bulb
     ---
     TC: O(N)
     SC: O(N)
     */
    public static int minLights(int[] lights) {
        int n = lights.length;
        int[] diffArray = new int[n + 1];

        // build difference array
        for (int i = 0; i < n; ++i) {
            if (lights[i] == 0) continue;

            int start = Math.max(0, i - lights[i]);
            int end = Math.min(n - 1, i + lights[i]);

            diffArray[start]++;
            diffArray[end + 1]--;
        }

        int res = 0;
        int uncovered = 0;
        int prefixSum = 0;

        for (int i = 0; i < n; ++i) {
            prefixSum += diffArray[i];

            if (prefixSum == 0) {
                uncovered++;
            }

            if (prefixSum != 0 && uncovered != 0) {
                res += (uncovered + 2) / 3;
                uncovered = 0;
            }
        }

        // cover remaining uncovered indices
        return res + (uncovered + 2) / 3;
    }
}
