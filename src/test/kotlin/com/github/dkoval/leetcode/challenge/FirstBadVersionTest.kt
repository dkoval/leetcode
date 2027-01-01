package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.FirstBadVersion.FirstBadVersionRev1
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

internal class FirstBadVersionTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(5, 4),
            arguments(1, 1),
            arguments(10, 4),
            arguments(3, 2)
        )
    }

    fun isBadVersion(firstBadVersion: Int): (version: Int) -> Boolean = { version -> version >= firstBadVersion }

    @Nested
    inner class FirstBadVersionKt {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should find the first bad version`(n: Int, expected: Int) {
            FirstBadVersionKt(isBadVersion(firstBadVersion = expected)).test(n, expected)
        }
    }

    @Nested
    inner class FirstBadVersionRev1 {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should find the first bad version`(n: Int, expected: Int) {
            FirstBadVersionRev1(isBadVersion(firstBadVersion = expected)).test(n, expected)
        }
    }
}

private fun FirstBadVersion.test(n: Int, expected: Int) {
    val actual = firstBadVersion(n)
    assertThat(actual).isEqualTo(expected)
}
