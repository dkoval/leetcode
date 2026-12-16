package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/">Longest Non-Decreasing Subarray After Replacing at Most One Element</a>
 * <p>
 * You are given an integer array nums.
 * <p>
 * You are allowed to replace at most one element in the array with any other integer value of your choice.
 * <p>
 * Return the length of the longest non-decreasing subarray that can be obtained after performing at most one replacement.
 * <p>
 * An array is said to be non-decreasing if each element is greater than or equal to its previous one (if it exists).
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= nums.length <= 10^5</li>
 *  <li>-10^9 <= nums[i] <= 10^9</li>
 * </ul>
 */
public interface LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement {

    int longestSubarray(int[] nums);

    class LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementRev1 implements LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement {

        @Override
        public int longestSubarray(int[] nums) {
            final var n = nums.length;

            // prefix[i] - the length of the longest non-decreasing subarray ending at i
            final var prefix = new int[n];
            prefix[0] = 1;
            for (var i = 1; i < n; i++) {
                prefix[i] = 1;
                if (nums[i] >= nums[i - 1]) {
                    prefix[i] += prefix[i - 1];
                }
            }

            // suffix[i] - the length of the longest non-decreasing subarray starting at i
            final var suffix = new int[n];
            suffix[n - 1] = 1;
            for (var i = n - 2; i >= 0; i--) {
                suffix[i] = 1;
                if (nums[i] <= nums[i + 1]) {
                    suffix[i] += suffix[i + 1];
                }
            }

            var best = 1;
            for (var i = 0; i < n; i++) {
                // replace nums[i] with x such that x >= nums[i - 1], then
                // append it to the current prefix
                if (i > 0) {
                    best = Math.max(best, prefix[i - 1] + 1);
                }

                // replace nums[i] with x such that x <= nums[i + 1],
                // then prepend it to the current suffix
                if (i + 1 < n) {
                    best = Math.max(best, suffix[i + 1] + 1);
                }

                // replace nums[i] with x such that a new non-decreasing
                // [..., nums[i - 1], x, nums[i + 1], ...] subarray is formed
                if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                    best = Math.max(best, prefix[i - 1] + suffix[i + 1] + 1);
                }
            }
            return best;
        }
    }
}
