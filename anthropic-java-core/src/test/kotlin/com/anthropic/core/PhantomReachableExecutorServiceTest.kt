package com.anthropic.core

import java.util.concurrent.Executors
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhantomReachableExecutorServiceTest {

    @Test
    fun whenWrapperIsGarbageCollected_shutsDownDelegate() {
        val delegate = Executors.newSingleThreadExecutor()

        try {
            // Don't keep a reference to the wrapper so that it becomes immediately unreachable.
            PhantomReachableExecutorService(delegate)

            assertThat(delegate.isShutdown).isFalse()

            var attempts = 0
            while (!delegate.isShutdown && attempts++ < 50) {
                System.gc()
                Thread.sleep(100)
            }

            assertThat(delegate.isShutdown).isTrue()
        } finally {
            delegate.shutdownNow()
        }
    }
}
