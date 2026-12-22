package com.github.dkoval.leetcode.challenge;

import java.util.Arrays;

/**
 * <a href="https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/">Minimum Deletions for At Most K Distinct Characters</a>
 * <p>
 * You are given a string s consisting of lowercase English letters, and an integer k.
 * <p>
 * Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.
 * <p>
 * Return the minimum number of deletions required to achieve this.
 * <p>
 * Constraints:
 * <ul>
 *  <li>1 <= s.length <= 16</li>
 *  <li>1 <= k <= 16</li>
 *  <li>s consists only of lowercase English letters.</li>
 * </ul>
 */
public interface MinimumDeletionsForAtMostKDistinctCharacters {

    int minDeletion(String s, int k);

    class MinimumDeletionsForAtMostKDistinctCharactersRev1 implements MinimumDeletionsForAtMostKDistinctCharacters {

        @Override
        public int minDeletion(String s, int k) {
            final var n = s.length();

            var distinct = 0;
            final var counts = new int[26];
            for (var i = 0; i < n; i++) {
                if (++counts[s.charAt(i) - 'a'] == 1) {
                    distinct++;
                }
            }

            if (distinct <= k) {
                return 0;
            }

            // to minimize the number of deletions, take characters with lower frequencies first
            Arrays.sort(counts);

            // there should remain (distinct - k) distinct characters in the resulting string after deletions
            var threshold = distinct - k;
            var res = 0;
            for (var count : counts) {
                if (count == 0) {
                    continue;
                }
                res += count;
                if (--threshold == 0) {
                    break;
                }
            }
            return res;
        }
    }
}
