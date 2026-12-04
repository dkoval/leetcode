package com.github.dkoval.leetcode.challenge;

/**
 * <a href="https://leetcode.com/problems/first-matching-character-from-both-ends/">First Matching Character From Both Ends</a>
 * <p>
 * You are given a string s of length n consisting of lowercase English letters.
 * <p>
 * Return the smallest index i such that s[i] == s[n - i - 1].
 * <p>
 * If no such index exists, return -1.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= n == s.length <= 100</li>
 *  <li>s consists of lowercase English letters.</li>
 * </ul>
 */
public interface FirstMatchingCharacterFromBothEnds {

    int firstMatchingIndex(String s);

    class FirstMatchingCharacterFromBothEndsRev1 implements FirstMatchingCharacterFromBothEnds {

        @Override
        public int firstMatchingIndex(String s) {
            final var n = s.length();

            var left = 0;
            var right = n - 1;
            while (left <= right) {
                if (s.charAt(left) == s.charAt(right)) {
                    return left;
                }
                left++;
                right--;
            }
            return -1;
        }
    }
}
