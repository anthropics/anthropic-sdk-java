package com.anthropic.core

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhantomReachableTest {

    @Test
    fun closeWhenPhantomReachable_whenObservedIsGarbageCollected_closesCloseable() {
        var closed = false
        val closeable = AutoCloseable { closed = true }

        closeWhenPhantomReachable(
            // Pass an inline object for the object to observe so that it becomes immediately
            // unreachable.
            Any(),
            closeable,
        )

        assertThat(closed).isFalse()

        // The JVM closes it on a thread of its own, which can take a while on a busy machine.
        var attempts = 0
        while (!closed && attempts++ < 50) {
            System.gc()
            Thread.sleep(100)
        }

        assertThat(closed).isTrue()
    }
}
