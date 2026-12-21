import java.util.Arrays;

/**
 *
 * @author sichu huang
 * @since 2026/12/21
 */
public class Solution {
    private static int[][][][] f;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        f = new int[m + 1][n + 1][2][1000];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(f[i][j][k], -1);
                }
            }
        }
        return dfs(0, 0, 0, 0, s1, s2);
    }

    private boolean dfs(int i, int j, int which, int rest, String s1, String s2) {
        int m = s1.length(), n = s2.length();

        if (f[i][j][which][rest] != -1) {
            return f[i][j][which][rest] == 1;
        }

        boolean result = false;

        if (which == 0) {
            if (j == n) {
                result = (i == m && rest == 0);
            } else if (Character.isLetter(s2.charAt(j))) {
                if (rest == 0 && i != m && Character.isLetter(s1.charAt(i))) {
                    result =
                        (s1.charAt(i) == s2.charAt(j) ? dfs(i + 1, j + 1, 0, 0, s1, s2) : false);
                } else {
                    result = (rest >= 1 ? dfs(i, j + 1, 0, rest - 1, s1, s2) :
                        dfs(i, j + 1, 1, 1, s1, s2));
                }
            } else {
                int x = 0, k = j;
                while (k < n && Character.isDigit(s2.charAt(k))) {
                    x = x * 10 + (s2.charAt(k) - '0');
                    if ((rest >= x && dfs(i, k + 1, 0, rest - x, s1, s2)) || (rest < x && dfs(i,
                        k + 1, 1, x - rest, s1, s2))) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        } else {
            if (i == m) {
                result = (j == n && rest == 0);
            } else if (Character.isLetter(s1.charAt(i))) {
                if (rest == 0 && j != n && Character.isLetter(s2.charAt(j))) {
                    result =
                        (s1.charAt(i) == s2.charAt(j) ? dfs(i + 1, j + 1, 0, 0, s1, s2) : false);
                } else {
                    result = (rest >= 1 ? dfs(i + 1, j, 1, rest - 1, s1, s2) :
                        dfs(i + 1, j, 0, 1, s1, s2));
                }
            } else {
                int x = 0, k = i;
                while (k < m && Character.isDigit(s1.charAt(k))) {
                    x = x * 10 + (s1.charAt(k) - '0');
                    if ((rest >= x && dfs(k + 1, j, 1, rest - x, s1, s2)) || (rest < x && dfs(k + 1,
                        j, 0, x - rest, s1, s2))) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        }

        f[i][j][which][rest] = result ? 1 : 0;
        return result;
    }
}
