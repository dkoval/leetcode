package com.github.dkoval.leetcode.challenge;

import java.util.ArrayList;
import java.util.List;

/**
 * <a href="https://leetcode.com/problems/toggle-light-bulbs/">Toggle Light Bulbs</a>
 * <p>
 * You are given an array bulbs of integers between 1 and 100.
 * <p>
 * There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.
 * <p>
 * For each element bulbs[i] in the array bulbs:
 * <p>
 * If the bulbs[i]th light bulb is currently off, switch it on.
 * Otherwise, switch it off.
 * <p>
 * Return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order.
 * If no bulb is on, return an empty list.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= bulbs.length <= 100</li>
 *  <li>1 <= bulbs[i] <= 100</li>
 * </ul>
 */
public interface ToggleLightBulbs {

    List<Integer> toggleLightBulbs(List<Integer> bulbs);

    class ToggleLightBulbsRev1 implements ToggleLightBulbs {

        private static final int N = 100;

        @Override
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
            final var counts = new int[N + 1];
            for (var x : bulbs) {
                counts[x]++;
            }

            final var res = new ArrayList<Integer>();
            for (var i = 1; i <= N; i++) {
                if (counts[i] % 2 != 0) {
                    res.add(i);
                }
            }
            return res;
        }
    }
}
