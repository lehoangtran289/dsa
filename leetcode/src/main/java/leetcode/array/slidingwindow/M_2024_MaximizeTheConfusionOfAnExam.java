package leetcode.array.slidingwindow;

public class M_2024_MaximizeTheConfusionOfAnExam {
    static void main() {
        System.out.println(maxConsecutiveAnswers("TTFF", 2)); // 4
    }

    /**
     * Intuition: sliding window, 2 cases: max consecutive answer is either T or F
     * Maintain a var of number of F & T in the current window, make sure min(countT, countF) < k
     * We can do this because the number of F in a window is monotonically increasing.
     * ---
     * TC: O(N)
     * SC: O(1)
     */
    public static int maxConsecutiveAnswers(String answerKey, int k) {
        int countT = 0, countF = 0;
        int res = 0;
        int l = 0;

        for (int r = 0; r < answerKey.length(); ++r) {
            if (answerKey.charAt(r) == 'T') {
                countT++;
            } else {
                countF++;
            }

            while (l <= r && Math.min(countT, countF) > k) {
                if (answerKey.charAt(l) == 'T') {
                    countT--;
                } else {
                    countF--;
                }
                l++;
            }

            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
