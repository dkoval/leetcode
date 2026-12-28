package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/">Minimum Lights to Illuminate a Road</a>
 * <p>
 * You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.
 * <p>
 * For each position i:
 * <p>
 * If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.
 * <p>
 * If lights[i] = 0, there is no working bulb at position i.
 * <p>
 * A position is visible if it is illuminated by at least one working bulb.
 * <p>
 * You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.
 * <p>
 * Return the minimum number of additional bulbs required to make every position on the road visible.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= n == lights.length <= 10^5</li>
 *  <li>0 <= lights[i] <= n</li>
 * </ul>
 */
public interface MinimumLightsToIlluminateRoad {

    int minLights(int[] lights);

    class MinimumLightsToIlluminateRoadRev1 implements MinimumLightsToIlluminateRoad {

        @Override
        public int minLights(int[] lights) {
            final var n = lights.length;

            // difference array
            final var delta = new int[n + 1];
            for (var i = 0; i < n; i++) {
                if (lights[i] == 0) {
                    continue;
                }

                final var left = Math.max(i - lights[i], 0);
                final var right = Math.min(i + lights[i], n - 1);
                delta[left]++;
                delta[right + 1]--;
            }

            // collect them all
            for (var i = 1; i < n; i++) {
                delta[i] += delta[i - 1];
            }

            var count = 0;
            for (var i = 0; i < n; i++) {
                if (delta[i] > 0) {
                    continue;
                }

                count++;
                delta[i]++;
                if (i + 1 < n) {
                    delta[i + 1]++;
                }
                if (i + 2 < n) {
                    delta[i + 2]++;
                }
            }
            return count;
        }
    }
}
