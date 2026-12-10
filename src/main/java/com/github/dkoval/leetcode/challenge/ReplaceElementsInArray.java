package com.github.dkoval.leetcode.challenge;

import java.util.HashMap;

/**
 * <a href="https://leetcode.com/problems/replace-elements-in-an-array/">Replace Elements in an Array</a>
 * <p>
 * You are given a 0-indexed array nums that consists of n distinct positive integers.
 * Apply m operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].
 * <p>
 * It is guaranteed that in the ith operation:
 * <ul>
 *  <li>operations[i][0] exists in nums.</li>
 *  <li>operations[i][1] does not exist in nums.</li>
 * </ul>
 * Return the array obtained after applying all the operations.
 */
public interface ReplaceElementsInArray {

    int[] arrayChange(int[] nums, int[][] operations);

    class ReplaceElementsInArrayRev1 implements ReplaceElementsInArray {

        @Override
        public int[] arrayChange(int[] nums, int[][] operations) {
            final var n = nums.length;
            final var m = operations.length;

            final var indexByNum = new HashMap<Integer, Integer>();
            for (var i = 0; i < n; i++) {
                indexByNum.put(nums[i], i);
            }

            for (int[] operation : operations) {
                final var index = indexByNum.get(operation[0]);
                nums[index] = operation[1];
                indexByNum.remove(operation[0]);
                indexByNum.put(operation[1], index);
            }
            return nums;
        }
    }
}
