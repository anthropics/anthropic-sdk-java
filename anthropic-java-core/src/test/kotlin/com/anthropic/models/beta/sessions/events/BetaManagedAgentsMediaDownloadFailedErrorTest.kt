package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMediaDownloadFailedErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsMediaDownloadFailedError =
            BetaManagedAgentsMediaDownloadFailedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document that could not be downloaded."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsMediaDownloadFailedError.contentIndex()).contains(1)
        assertThat(betaManagedAgentsMediaDownloadFailedError.eventId())
            .contains("sevt_011CZkZXy8kGbPEW7fRoP1vU")
        assertThat(betaManagedAgentsMediaDownloadFailedError.message())
            .isEqualTo(
                "The agent went on without an image or document that could not be downloaded."
            )
        assertThat(betaManagedAgentsMediaDownloadFailedError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsMediaDownloadFailedError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMediaDownloadFailedError =
            BetaManagedAgentsMediaDownloadFailedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message(
                    "The agent went on without an image or document that could not be downloaded."
                )
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMediaDownloadFailedError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMediaDownloadFailedError),
                jacksonTypeRef<BetaManagedAgentsMediaDownloadFailedError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMediaDownloadFailedError)
            .isEqualTo(betaManagedAgentsMediaDownloadFailedError)
    }
}
