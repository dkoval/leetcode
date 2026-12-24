package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.BulbSwitcher.BulbSwitcherRev1
import com.github.dkoval.leetcode.challenge.BulbSwitcher.BulbSwitcherRev2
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

internal class BulbSwitcherTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(3, 1),
            arguments(0, 0),
            arguments(1, 1),
            arguments(4, 2),
            arguments(6, 2),
            arguments(99999, 316)
        )
    }

    @Nested
    inner class BulbSwitcherRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the number of bulbs that are on after n rounds`(n: Int, expected: Int) {
            BulbSwitcherRev1().test(n, expected)
        }
    }

    @Nested
    inner class BulbSwitcherRev2Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the number of bulbs that are on after n rounds`(n: Int, expected: Int) {
            BulbSwitcherRev2().test(n, expected)
        }
    }
}

private fun BulbSwitcher.test(n: Int, expected: Int) {
    val actual = bulbSwitch(n)
    assertThat(actual).isEqualTo(expected)
}
