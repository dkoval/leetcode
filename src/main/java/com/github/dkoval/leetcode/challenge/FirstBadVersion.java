package com.github.dkoval.leetcode.challenge;

import java.util.function.Predicate;

/**
 * <a href="https://leetcode.com/problems/first-bad-version/">First Bad Version</a>
 * <p>
 * You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check.
 * Since each version is developed based on the previous version, all the versions after a bad version are also bad.
 * <p>
 * Suppose you have n versions [1, 2, ..., n] and you want to find out the first bad one, which causes all the following ones to be bad.
 * <p>
 * You are given an API bool isBadVersion(version) which returns whether version is bad. Implement a function to find the first bad version.
 * You should minimize the number of calls to the API.
 * <p>
 * Constraints:
 * <p>
 * 1 <= bad <= n <= 2^31 - 1
 */
public interface FirstBadVersion {

    int firstBadVersion(int n);

    class FirstBadVersionRev1 implements FirstBadVersion {
        private final Predicate<Integer> isBadVersion;

        public FirstBadVersionRev1(Predicate<Integer> isBadVersion) {
            this.isBadVersion = isBadVersion;
        }

        @Override
        public int firstBadVersion(int n) {
            var left = 1;
            var right = n;
            while (left < right) {
                final var mid = left + (right - left) / 2;
                if (isBadVersion(mid)) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            return left;
        }

        private boolean isBadVersion(int mid) {
            return isBadVersion.test(mid);
        }
    }
}
