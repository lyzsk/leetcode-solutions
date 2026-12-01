/**
 *
 * @author sichu huang
 * @since 2026/12/01
 */
public class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lab = lcm(a, b);
        long lac = lcm(a, c);
        long lbc = lcm(b, c);
        long labc = lcm(lab, c);

        long lo = 1, hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countUgly(mid, a, b, c, lab, lac, lbc, labc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int)lo;
    }

    private long countUgly(long x, long a, long b, long c, long lab, long lac, long lbc,
        long labc) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
