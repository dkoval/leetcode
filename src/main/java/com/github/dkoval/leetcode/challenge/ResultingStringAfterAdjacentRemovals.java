package com.github.dkoval.leetcode.challenge;

import java.util.ArrayDeque;

/**
 * <a href="https://leetcode.com/problems/resulting-string-after-adjacent-removals/">Resulting String After Adjacent Removals</a>
 * <p>
 * You are given a string s consisting of lowercase English letters.
 * <p>
 * You must repeatedly perform the following operation while the string s has at least two consecutive characters:
 * <p>
 * Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order
 * (e.g., 'a' and 'b', or 'b' and 'a').
 * <p>
 * Shift the remaining characters to the left to fill the gap.
 * <p>
 * Return the resulting string after no more operations can be performed.
 * <p>
 * Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= s.length <= 10^5</li>
 *  <li>s consists only of lowercase English letters.</li>
 * </ul>
 */
public interface ResultingStringAfterAdjacentRemovals {

    String resultingString(String s);

    class ResultingStringAfterAdjacentRemovalsRev1 implements ResultingStringAfterAdjacentRemovals {

        @Override
        public String resultingString(String s) {
            final var n = s.length();

            final var dq = new ArrayDeque<Character>();
            for (var i = 0; i < n; i++) {
                if (!dq.isEmpty() && consecutive(dq.peekLast(), s.charAt(i))) {
                    dq.pollLast();
                } else {
                    dq.offerLast(s.charAt(i));
                }
            }

            final var sb = new StringBuilder();
            while (!dq.isEmpty()) {
                sb.append(dq.pollFirst());
            }
            return sb.toString();
        }

        private boolean consecutive(char c1, char c2) {
            return Math.abs(c1 - c2) % 24 == 1;
        }
    }
}
