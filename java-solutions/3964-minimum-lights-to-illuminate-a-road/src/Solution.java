/**
 *
 * @author sichu huang
 * @since 2026/12/28
 */
public class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)] += 1;
                diff[Math.min(n, i + v + 1)] -= 1;
            }
        }
        diff[n] += 1;

        int isLit = 0, len = 0;
        int res = 0;
        for (int i = 0; i <= n; i++) {
            isLit += diff[i];

            if (isLit > 0) {
                res += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return res;
    }
}
