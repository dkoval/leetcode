package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/">Maximum Product of Three Elements After One Replacement</a>
 * <p>
 * You are given an integer array nums.
 * <p>
 * You must replace exactly one element in the array with any integer value in the range [-10^5, 10^5] (inclusive).
 * <p>
 * After performing this single replacement, determine the maximum possible product of any three elements at distinct indices from the modified array.
 * <p>
 * Return an integer denoting the maximum product achievable.
 * <p>
 * Constraints:
 * <ul>
 *  <li>3 <= nums.length <= 10^5</li>
 *  <li>-10^5 <= nums[i] <= 10^5</li>
 * </ul>
 */
public interface MaximumProductOfThreeElementsAfterOneReplacement {

    long maxProduct(int[] nums);

    class MaximumProductOfThreeElementsAfterOneReplacementRev1 implements MaximumProductOfThreeElementsAfterOneReplacement {

        @Override
        public long maxProduct(int[] nums) {
            final var n = nums.length;

            // largest1 > largest2
            var largest1 = Integer.MIN_VALUE;
            var largest2 = Integer.MIN_VALUE;
            for (var x : nums) {
                final var curr = Math.abs(x);
                if (curr > largest1) {
                    largest2 = largest1;
                    largest1 = curr;
                } else if (curr > largest2) {
                    largest2 = curr;
                }
            }
            return 100_000L * largest1 * largest2;
        }
    }
}
