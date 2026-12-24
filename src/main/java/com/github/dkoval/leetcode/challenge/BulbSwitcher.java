package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/bulb-switcher/">Bulb Switcher</a>
 * <p>
 * There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.
 * <p>
 * On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on).
 * For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.
 * <p>
 * Return the number of bulbs that are on after n rounds.
 * <p>
 * Constraints:
 * <p>
 * 0 <= n <= 10^9
 */
public interface BulbSwitcher {

    int bulbSwitch(int n);

    class BulbSwitcherRev1 implements BulbSwitcher {

        @Override
        public int bulbSwitch(int n) {
            // At i-th round, bulb k gets touched IFF i divides k evenly.
            // Bulb k stays ON if k has odd number of divisors.
            // Perfect square number has the odd number of factors:
            // 1 -> {1}, 4 -> {1, 2, 4}, 9 -> {1, 3, 9}
            //
            // Find the number of perfect squares from 1 to n.
            // 1^2, 2^2, 3^2, ..., k^2, ..., n, where k^2 <= n
            var left = 0;
            var right = n;
            while (left < right) {
                var mid = left + (right - left + 1) / 2;
                if ((long) mid * mid <= (long) n) {
                    left = mid;
                } else {
                    right = mid - 1;
                }
            }
            return left;
        }
    }

    class BulbSwitcherRev2 implements BulbSwitcher {

        @Override
        public int bulbSwitch(int n) {
            return (int) Math.sqrt(n);
        }
    }
}
