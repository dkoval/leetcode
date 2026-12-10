package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.ReplaceElementsInArray.ReplaceElementsInArrayRev1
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

internal class ReplaceElementsInArrayTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                intArrayOf(1, 2, 4, 6),
                arrayOf(
                    intArrayOf(1, 3),
                    intArrayOf(4, 7),
                    intArrayOf(6, 1)
                ),
                intArrayOf(3, 2, 7, 1)
            ),
            arguments(
                intArrayOf(1, 2),
                arrayOf(
                    intArrayOf(1, 3),
                    intArrayOf(2, 1),
                    intArrayOf(3, 2)
                ),
                intArrayOf(2, 1)
            )
        )
    }

    @Nested
    inner class ReplaceElementsInArrayRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the array obtained after applying all the operations`(
            nums: IntArray,
            operations: Array<IntArray>,
            expected: IntArray
        ) {
            ReplaceElementsInArrayRev1().test(nums, operations, expected)
        }
    }
}

private fun ReplaceElementsInArrayRev1.test(nums: IntArray, operations: Array<IntArray>, expected: IntArray) {
    val actual = arrayChange(nums, operations)
    assertThat(actual).isEqualTo(expected)
}
