package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.LongestNonDecreasingSubarrayAfterReplacingAtMostOneElement.LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementRev1
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.extension.ExtensionContext
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.ArgumentsProvider
import org.junit.jupiter.params.provider.ArgumentsSource
import org.junit.jupiter.params.support.ParameterDeclarations
import java.util.stream.Stream

internal class LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                intArrayOf(1, 2, 3, 1, 2),
                4
            ),
            arguments(
                intArrayOf(2, 2, 2, 2, 2),
                5
            )
        )
    }

    @Nested
    inner class LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the length of the longest non-decreasing subarray that can be obtained after performing at most one replacement`(
            nums: IntArray,
            expected: Int
        ) {
            LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementRev1().test(nums, expected)
        }
    }
}

private fun LongestNonDecreasingSubarrayAfterReplacingAtMostOneElementRev1.test(nums: IntArray, expected: Int) {
    val actual = longestSubarray(nums)
    assertThat(actual).isEqualTo(expected)
}
