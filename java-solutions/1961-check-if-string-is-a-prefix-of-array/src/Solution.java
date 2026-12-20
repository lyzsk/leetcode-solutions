/**
 *
 * @author sichu huang
 * @since 2026/12/19
 */
public class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && ch == s.charAt(i)) {
                    ++i;
                } else {
                    return false;
                }
            }
            if (i == n) {
                return true;
            }
        }
        return false;
    }
}
