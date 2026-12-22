package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.MinimumDeletionsForAtMostKDistinctCharacters.MinimumDeletionsForAtMostKDistinctCharactersRev1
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

internal class MinimumDeletionsForAtMostKDistinctCharactersTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments("abc", 2, 1),
            arguments("aabb", 2, 0),
            arguments("yyyzz", 1, 2),
        )
    }

    @Nested
    inner class MinimumDeletionsForAtMostKDistinctCharactersRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the minimum number of deletions required to achieve this`(s: String, k: Int, expected: Int) {
            MinimumDeletionsForAtMostKDistinctCharactersRev1().test(s, k, expected)
        }
    }
}

private fun MinimumDeletionsForAtMostKDistinctCharactersRev1.test(s: String, k: Int, expected: Int) {
    val actual = minDeletion(s, k)
    assertThat(actual).isEqualTo(expected)
}
