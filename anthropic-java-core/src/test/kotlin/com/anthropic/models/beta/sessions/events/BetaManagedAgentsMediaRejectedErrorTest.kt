package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMediaRejectedErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsMediaRejectedError =
            BetaManagedAgentsMediaRejectedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document after a model request was rejected. The image or document may be fine."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsMediaRejectedError.contentIndex()).contains(1)
        assertThat(betaManagedAgentsMediaRejectedError.eventId())
            .contains("sevt_011CZkZXy8kGbPEW7fRoP1vU")
        assertThat(betaManagedAgentsMediaRejectedError.message())
            .isEqualTo(
                "The agent went on without an image or document after a model request was rejected. The image or document may be fine."
            )
        assertThat(betaManagedAgentsMediaRejectedError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsMediaRejectedError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMediaRejectedError =
            BetaManagedAgentsMediaRejectedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document after a model request was rejected. The image or document may be fine."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMediaRejectedError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMediaRejectedError),
                jacksonTypeRef<BetaManagedAgentsMediaRejectedError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMediaRejectedError)
            .isEqualTo(betaManagedAgentsMediaRejectedError)
    }
}
