import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sichu huang
 * @since 2026/11/30
 */
public class Cashier {
    private final Map<Integer, Integer> price;
    private final int discount;
    private final int n;
    private int customId;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customId = 0;
        this.price = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customId++;
        double payment = 0.0;

        for (int i = 0; i < product.length; i++) {
            payment += price.get(product[i]) * amount[i];
        }

        if (customId % n == 0) {
            payment -= payment * discount / 100.0;
        }

        return payment;
    }
}
