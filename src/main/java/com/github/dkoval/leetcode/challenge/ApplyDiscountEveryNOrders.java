package com.github.dkoval.leetcode.challenge;

import java.util.HashMap;
import java.util.Map;

/**
 * <a href="https://leetcode.com/problems/apply-discount-every-n-orders/">Apply Discount Every n Orders</a>
 * <p>
 * There is a supermarket that is frequented by many customers. The products sold at the supermarket are represented as
 * two parallel integer arrays products and prices, where the ith product has an ID of products[i] and a price of prices[i].
 * <p>
 * When a customer is paying, their bill is represented as two parallel integer arrays product and amount,
 * where the jth product they purchased has an ID of product[j], and amount[j] is how much of the product they bought.
 * Their subtotal is calculated as the sum of each amount[j] * (price of the jth product).
 * <p>
 * The supermarket decided to have a sale. Every nth customer paying for their groceries will be given a percentage discount.
 * The discount amount is given by discount, where they will be given discount percent off their subtotal.
 * More formally, if their subtotal is bill, then they would actually pay bill * ((100 - discount) / 100).
 * <p>
 * Implement the Cashier class:
 * <p>
 * Cashier(int n, int discount, int[] products, int[] prices) Initializes the object with n, the discount, and the products and their prices.
 * <p>
 * double getBill(int[] product, int[] amount) Returns the final total of the bill with the discount applied (if any).
 * Answers within 10-5 of the actual value will be accepted.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= n <= 10^4</li>
 *  <li>0 <= discount <= 100</li>
 *  <li>1 <= products.length <= 200</li>
 *  <li>prices.length == products.length</li>
 *  <li>1 <= products[i] <= 200</li>
 *  <li>1 <= prices[i] <= 1000</li>
 *  <li>The elements in products are unique.</li>
 *  <li>1 <= product.length <= products.length</li>
 *  <li>amount.length == product.length</li>
 *  <li>product[j] exists in products.</li>
 *  <li>1 <= amount[j] <= 1000</li>
 *  <li>The elements of product are unique.</li>
 *  <li>At most 1000 calls will be made to getBill.</li>
 *  <li>Answers within 10^-5 of the actual value will be accepted.</li>
 * </ul>
 */
public interface ApplyDiscountEveryNOrders {

    abstract class Cashier {

        public Cashier(int n, int discount, int[] products, int[] prices) {
            // noop by default
        }

        public abstract double getBill(int[] product, int[] amount);
    }

    class CashierRev1 extends Cashier {
        private final int n;
        private final double percentageAfterDiscount;
        private final Map<Integer, Integer> priceByProduct;

        private int count = 0;

        public CashierRev1(int n, int discount, int[] products, int[] prices) {
            super(n, discount, products, prices);
            this.n = n;
            this.percentageAfterDiscount = percentageAfterDiscount(discount);
            this.priceByProduct = priceByProduct(products, prices);
        }

        private double percentageAfterDiscount(int discount) {
            return (100 - discount) / (double) 100;
        }

        private Map<Integer, Integer> priceByProduct(int[] products, int[] prices) {
            final var n = products.length;

            final var result = new HashMap<Integer, Integer>();
            for (var i = 0; i < n; i++) {
                result.put(products[i], prices[i]);
            }
            return result;
        }

        @Override
        public double getBill(int[] product, int[] amount) {
            var bill = bill(product, amount);
            return discountApplicable() ? bill * percentageAfterDiscount : bill;
        }

        private int bill(int[] product, int[] amount) {
            final var n = product.length;

            var total = 0;
            for (var i = 0; i < n; i++) {
                total += priceByProduct.get(product[i]) * amount[i];
            }
            return total;
        }

        private boolean discountApplicable() {
            count++;
            count %= n;
            return count == 0;
        }
    }
}
