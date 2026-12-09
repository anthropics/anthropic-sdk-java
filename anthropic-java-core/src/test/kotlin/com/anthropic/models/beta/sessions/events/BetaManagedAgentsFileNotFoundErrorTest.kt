package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsFileNotFoundErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsFileNotFoundError =
            BetaManagedAgentsFileNotFoundError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document whose File no longer exists or cannot be accessed."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsFileNotFoundError.contentIndex()).contains(1)
        assertThat(betaManagedAgentsFileNotFoundError.eventId())
            .contains("sevt_011CZkZXy8kGbPEW7fRoP1vU")
        assertThat(betaManagedAgentsFileNotFoundError.message())
            .isEqualTo(
                "The agent went on without an image or document whose File no longer exists or cannot be accessed."
            )
        assertThat(betaManagedAgentsFileNotFoundError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsFileNotFoundError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsFileNotFoundError =
            BetaManagedAgentsFileNotFoundError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document whose File no longer exists or cannot be accessed."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsFileNotFoundError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsFileNotFoundError),
                jacksonTypeRef<BetaManagedAgentsFileNotFoundError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsFileNotFoundError)
            .isEqualTo(betaManagedAgentsFileNotFoundError)
    }
}
