package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.SmallestStringWithSwaps.SmallestStringWithSwapsRev1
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

internal class SmallestStringWithSwapsTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                "dcab",
                listOf(
                    listOf(0, 3),
                    listOf(1, 2)
                ),
                "bacd"
            ),
            arguments(
                "dcab",
                listOf(
                    listOf(0, 3),
                    listOf(1, 2),
                    listOf(0, 2)
                ),
                "abcd"
            ),
            arguments(
                "cba",
                listOf(
                    listOf(0, 1),
                    listOf(1, 2)
                ),
                "abc"
            )
        )
    }

    @Nested
    inner class SmallestStringWithSwapsRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the lexicographically smallest string that s can be changed to after using the swaps`(
            s: String,
            pairs: List<List<Int>>,
            expected: String
        ) {
            SmallestStringWithSwapsRev1().test(s, pairs, expected)
        }
    }
}

private fun SmallestStringWithSwapsRev1.test(
    s: String,
    pairs: List<List<Int>>,
    expected: String
) {
    val actual = smallestStringWithSwaps(s, pairs)
    assertThat(actual).isEqualTo(expected)
}
