import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sichu huang
 * @since 2026/12/10
 */
public class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> trans = new HashMap<>();
        int m = operations.length;
        for (int i = m - 1; i >= 0; --i) {
            int x = operations[i][0], y = operations[i][1];
            trans.put(x, trans.getOrDefault(y, y));
        }

        for (int i = 0; i < nums.length; i++) {
            if (trans.containsKey(nums[i])) {
                nums[i] = trans.get(nums[i]);
            }
        }
        return nums;
    }
}
