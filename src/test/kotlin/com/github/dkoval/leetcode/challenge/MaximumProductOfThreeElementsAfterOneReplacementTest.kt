package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.MaximumProductOfThreeElementsAfterOneReplacement.MaximumProductOfThreeElementsAfterOneReplacementRev1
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

internal class MaximumProductOfThreeElementsAfterOneReplacementTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                intArrayOf(-5, 7, 0),
                3500000L
            ),
            arguments(
                intArrayOf(-4, -2, -1, -3),
                1200000L
            ),
            arguments(
                intArrayOf(0, 10, 0),
                0L
            )
        )
    }

    @Nested
    inner class MaximumProductOfThreeElementsAfterOneReplacementRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return an integer denoting the maximum product achievable`(nums: IntArray, expected: Long) {
            MaximumProductOfThreeElementsAfterOneReplacementRev1().test(nums, expected)
        }
    }
}

private fun MaximumProductOfThreeElementsAfterOneReplacementRev1.test(nums: IntArray, expected: Long) {
    val actual = maxProduct(nums)
    assertThat(actual).isEqualTo(expected)
}
