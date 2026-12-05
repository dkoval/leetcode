package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.ResultingStringAfterAdjacentRemovals.ResultingStringAfterAdjacentRemovalsRev1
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

internal class ResultingStringAfterAdjacentRemovalsTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments("abc", "c"),
            arguments("adcb", ""),
            arguments("zadb", "db")
        )
    }

    @Nested
    inner class ResultingStringAfterAdjacentRemovalsRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the resulting string after adjacent removals`(s: String, expected: String) {
            ResultingStringAfterAdjacentRemovalsRev1().test(s, expected)
        }
    }
}

private fun ResultingStringAfterAdjacentRemovalsRev1.test(s: String, expected: String) {
    val actual = resultingString(s)
    assertThat(actual).isEqualTo(expected)
}
