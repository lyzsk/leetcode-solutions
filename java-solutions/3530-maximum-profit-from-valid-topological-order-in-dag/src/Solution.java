/**
 *
 * @author sichu huang
 * @since 2026/12/29
 */
public class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] f = new int[1 << n];
        java.util.Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < (1 << n); ++s) {
            if (f[s] == -1) {
                continue;
            }
            int pos = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; ++v) {
                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
                    continue;
                }
                int t = s | (1 << v);
                f[t] = Math.max(f[t], f[s] + pos * score[v]);
            }
        }
        return f[(1 << n) - 1];
    }
}
