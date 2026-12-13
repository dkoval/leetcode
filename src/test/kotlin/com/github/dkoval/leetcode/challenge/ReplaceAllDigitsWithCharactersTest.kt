package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.ReplaceAllDigitsWithCharacters.ReplaceAllDigitsWithCharactersRev1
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

internal class ReplaceAllDigitsWithCharactersTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments("a1c1e1", "abcdef"),
            arguments("a1b2c3d4e", "abbdcfdhe")
        )
    }

    @Nested
    inner class ReplaceAllDigitsWithCharactersRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should replace all digits with characters`(s: String, expected: String) {
            ReplaceAllDigitsWithCharactersRev1().test(s, expected)
        }
    }
}

private fun ReplaceAllDigitsWithCharactersRev1.test(s: String, expected: String) {
    val actual = replaceDigits(s)
    assertThat(actual).isEqualTo(expected)
}
