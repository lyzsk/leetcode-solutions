import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author sichu huang
 * @since 2026/11/28
 */
public class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        Arrays.sort(items, Comparator.comparingInt(o -> o[1]));
        int mx = 0;
        for (int[] item : items) {
            mx = Math.max(mx, item[0]);
        }
        int[] freq = new int[mx + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        for (int i = 1; i <= mx; i++) {
            if (freq[i] > 0) {
                for (int j = i * 2; j <= mx; j += i) {
                    freq[i] += freq[j];
                }
            }
        }

        int mn = items[0][1];
        int res = 0;
        for (int[] item : items) {
            int factor = item[0], price = item[1];
            if (price - mn > mn) {
                break;
            }
            int cnt = freq[factor] - 1;
            int take = Math.min(cnt, budget / price);
            res += take * 2;
            budget -= take * price;
        }
        res += budget / mn;
        return res;
    }
}
