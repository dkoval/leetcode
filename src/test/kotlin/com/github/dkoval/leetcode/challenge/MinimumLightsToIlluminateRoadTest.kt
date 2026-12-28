package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.MinimumLightsToIlluminateRoad.MinimumLightsToIlluminateRoadRev1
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

internal class MinimumLightsToIlluminateRoadTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                intArrayOf(0, 0, 0, 0),
                2
            ),
            arguments(
                intArrayOf(0, 0, 0, 2, 0),
                1
            )
        )
    }

    @Nested
    inner class MinimumLightsToIlluminateRoadRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return the minimum number of additional bulbs required to make every position on the road visible`(
            lights: IntArray,
            expected: Int
        ) {
            MinimumLightsToIlluminateRoadRev1().test(lights, expected)
        }
    }
}

private fun MinimumLightsToIlluminateRoad.test(lights: IntArray, expected: Int) {
    val actual = minLights(lights)
    assertThat(actual).isEqualTo(expected)
}
