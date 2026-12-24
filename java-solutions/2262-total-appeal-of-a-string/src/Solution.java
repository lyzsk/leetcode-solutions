/**
 *
 * @author sichu huang
 * @since 2026/12/23
 */
public class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        long res = 0;
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i - last[c];
            res += sum;
            last[c] = i;
        }
        return res;
    }
}
