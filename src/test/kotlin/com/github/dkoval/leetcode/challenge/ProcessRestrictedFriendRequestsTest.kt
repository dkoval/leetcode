package com.github.dkoval.leetcode.challenge

import com.github.dkoval.leetcode.challenge.ProcessRestrictedFriendRequests.ProcessRestrictedFriendRequestsRev1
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

internal class ProcessRestrictedFriendRequestsTest {

    class InputArgumentsProvider : ArgumentsProvider {

        override fun provideArguments(
            parameters: ParameterDeclarations,
            context: ExtensionContext
        ): Stream<out Arguments> = Stream.of(
            arguments(
                5,
                arrayOf(
                    intArrayOf(0, 1),
                    intArrayOf(1, 2),
                    intArrayOf(2, 3)
                ),
                arrayOf(
                    intArrayOf(0, 4),
                    intArrayOf(1, 2),
                    intArrayOf(3, 1),
                    intArrayOf(3, 4)
                ),
                booleanArrayOf(true, false, true, false)
            ),
            arguments(
                3,
                arrayOf(
                    intArrayOf(0, 1)
                ),
                arrayOf(
                    intArrayOf(1, 2),
                    intArrayOf(0, 2)
                ),
                booleanArrayOf(true, false)
            ),
            arguments(
                5,
                arrayOf(
                    intArrayOf(0, 1),
                    intArrayOf(1, 2),
                    intArrayOf(2, 3)
                ),
                arrayOf(
                    intArrayOf(0, 4),
                    intArrayOf(1, 2),
                    intArrayOf(3, 1),
                    intArrayOf(3, 4)
                ),
                booleanArrayOf(true, false, true, false)
            )
        )
    }

    @Nested
    inner class ProcessRestrictedFriendRequestsRev1Test {

        @ParameterizedTest
        @ArgumentsSource(InputArgumentsProvider::class)
        fun `should return a boolean array result, where each i-th result is true if the i-th friend request is successful or false otherwise`(
            n: Int,
            restrictions: Array<IntArray>,
            requests: Array<IntArray>,
            expected: BooleanArray
        ) {
            ProcessRestrictedFriendRequestsRev1().test(n, restrictions, requests, expected)
        }
    }
}

private fun ProcessRestrictedFriendRequestsRev1.test(
    n: Int,
    restrictions: Array<IntArray>,
    requests: Array<IntArray>,
    expected: BooleanArray
) {
    val actual = friendRequests(n, restrictions, requests)
    assertThat(actual).isEqualTo(expected)
}
