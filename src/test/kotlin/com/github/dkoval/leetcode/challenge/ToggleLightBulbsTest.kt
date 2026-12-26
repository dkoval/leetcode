package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.ToggleLightBulbs.ToggleLightBulbsRev1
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

internal class ToggleLightBulbsTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                listOf(10, 30, 20, 10),
                listOf(20, 30),
            ),
            arguments(
                listOf(100, 100),
                emptyList<Int>()
            )
        )
    }

    @Nested
    inner class ToggleLightBulbsRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order`(
            bulbs: List<Int>,
            expected: List<Int>
        ) {
            ToggleLightBulbsRev1().test(bulbs, expected)
        }
    }
}

private fun ToggleLightBulbs.test(bulbs: List<Int>, expected: List<Int>) {
    val actual = toggleLightBulbs(bulbs)
    assertThat(actual).isEqualTo(expected)
}
