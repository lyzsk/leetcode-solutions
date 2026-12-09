/**
 *
 * @author sichu huang
 * @since 2026/12/09
 */
public class Solution {
    private static int id(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('A' <= c && c <= 'Z') {
            return c - 'A' + 10;
        }
        return c - 'a' + 36;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        long[] allowed = new long[62];
        for (int i = 0; i < 62; i++) {
            allowed[i] = 1L << i;
        }
        for (char[] p : mappings) {
            allowed[id(p[0])] |= 1L << id(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if ((allowed[id(sub.charAt(j))] & (1L << id(s.charAt(i + j)))) == 0) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
