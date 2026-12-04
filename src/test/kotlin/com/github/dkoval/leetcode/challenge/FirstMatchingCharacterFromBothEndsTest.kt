package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.FirstMatchingCharacterFromBothEnds.FirstMatchingCharacterFromBothEndsRev1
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

internal class FirstMatchingCharacterFromBothEndsTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments("abcacbd", 1),
            arguments("abc", 1),
            arguments("abcdab", -1)
        )
    }

    @Nested
    inner class FirstMatchingCharacterFromBothEndsRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the smallest index i such that characters match from both ends`(s: String, expected: Int) {
            FirstMatchingCharacterFromBothEndsRev1().test(s, expected)
        }
    }
}

private fun FirstMatchingCharacterFromBothEndsRev1.test(s: String, expected: Int) {
    val actual = firstMatchingIndex(s)
    assertThat(actual).isEqualTo(expected)
}
