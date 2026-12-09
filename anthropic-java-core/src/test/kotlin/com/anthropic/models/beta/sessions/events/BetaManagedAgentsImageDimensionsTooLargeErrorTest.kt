package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsImageDimensionsTooLargeErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsImageDimensionsTooLargeError =
            BetaManagedAgentsImageDimensionsTooLargeError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image that is over the limit on its width or height."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsImageDimensionsTooLargeError.contentIndex()).contains(1)
        assertThat(betaManagedAgentsImageDimensionsTooLargeError.eventId())
            .contains("sevt_011CZkZXy8kGbPEW7fRoP1vU")
        assertThat(betaManagedAgentsImageDimensionsTooLargeError.message())
            .isEqualTo(
                "The agent went on without an image that is over the limit on its width or height."
            )
        assertThat(betaManagedAgentsImageDimensionsTooLargeError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsImageDimensionsTooLargeError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsImageDimensionsTooLargeError =
            BetaManagedAgentsImageDimensionsTooLargeError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image that is over the limit on its width or height."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsImageDimensionsTooLargeError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsImageDimensionsTooLargeError),
                jacksonTypeRef<BetaManagedAgentsImageDimensionsTooLargeError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsImageDimensionsTooLargeError)
            .isEqualTo(betaManagedAgentsImageDimensionsTooLargeError)
    }
}
