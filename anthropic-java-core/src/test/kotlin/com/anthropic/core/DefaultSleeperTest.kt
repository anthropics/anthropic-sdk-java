package com.anthropic.core

import java.time.Duration
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DefaultSleeperTest {

    @Test
    fun close_duringSleepAsync_failsFuture() {
        val sleeper = DefaultSleeper()
        val future = sleeper.sleepAsync(Duration.ofMinutes(1))

        sleeper.close()

        assertThat(future).isCompletedExceptionally()
    }
}
