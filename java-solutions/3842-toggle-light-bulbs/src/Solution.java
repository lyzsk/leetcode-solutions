import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author sichu huang
 * @since 2026/12/27
 */
public class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();
        for (int x : bulbs) {
            if (!on.remove(x)) {
                on.add(x);
            }
        }
        return new ArrayList<>(on);
    }
}
