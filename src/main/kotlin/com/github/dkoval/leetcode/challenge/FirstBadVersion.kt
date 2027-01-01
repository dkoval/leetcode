package com.github.dkoval.leetcode.challenge

class FirstBadVersionKt(private val isBadVersion: (version: Int) -> Boolean) : FirstBadVersion {

    override fun firstBadVersion(n: Int): Int {
        var left = 1
        var right = n
        while (left < right) {
            val mid = left + (right - left) / 2
            val bad = isBadVersion(mid)
            if (bad) {
                right = mid
            } else {
                left = mid + 1
            }
        }
        return left
    }
}