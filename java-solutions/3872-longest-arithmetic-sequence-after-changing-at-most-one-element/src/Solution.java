/**
 *
 * @author sichu huang
 * @since 2026/12/17
 */
public class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // pre[i]：以 nums[i] 结尾的最长等差子数组
        // 分别记录长度和公差
        int[][] pre = new int[n][2];

        pre[0][0] = 1;

        int res = 1;

        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == d) {
                pre[i][0] = pre[i - 1][0] + 1;
            } else {
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            res = Math.max(res, pre[i][0]);
        }

        // 整个数组已经是等差子数组
        if (res == n) {
            return n;
        }

        // 修改最长等差子数组相邻的一个元素，
        // 一定可以使其长度增加 1
        res++;

        // suf[i]：以 nums[i] 开始的最长等差子数组
        int[][] suf = new int[n][2];

        suf[n - 1][0] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == d) {
                suf[i][0] = suf[i + 1][0] + 1;
            } else {
                suf[i][0] = 2;
            }

            suf[i][1] = d;
        }

        // 枚举被修改的元素
        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];

            // 修改后的元素必须是整数
            if (d % 2 != 0) {
                continue;
            }

            int diff = d / 2;

            // 情况一：向左侧等差子数组末尾增加两个元素
            if (pre[i - 1][1] == diff) {
                res = Math.max(res, pre[i - 1][0] + 2);
            }

            // 情况二：向右侧等差子数组开头增加两个元素
            if (suf[i + 1][1] == diff) {
                res = Math.max(res, suf[i + 1][0] + 2);
            }

            // 情况三：连接左右两个等差子数组
            if (pre[i - 1][1] == diff && suf[i + 1][1] == diff) {
                res = Math.max(res, pre[i - 1][0] + suf[i + 1][0] + 1);
            }
        }

        return res;
    }
}
