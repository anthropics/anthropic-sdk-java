package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMediaProcessingFailedErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsMediaProcessingFailedError =
            BetaManagedAgentsMediaProcessingFailedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message("The agent went on without an image or document that could not be read.")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsMediaProcessingFailedError.contentIndex()).contains(1)
        assertThat(betaManagedAgentsMediaProcessingFailedError.eventId())
            .contains("sevt_011CZkZXy8kGbPEW7fRoP1vU")
        assertThat(betaManagedAgentsMediaProcessingFailedError.message())
            .isEqualTo("The agent went on without an image or document that could not be read.")
        assertThat(betaManagedAgentsMediaProcessingFailedError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsMediaProcessingFailedError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMediaProcessingFailedError =
            BetaManagedAgentsMediaProcessingFailedError.builder()
                .contentIndex(1)
                .eventId("sevt_011CZkZXy8kGbPEW7fRoP1vU")
                .message("The agent went on without an image or document that could not be read.")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMediaProcessingFailedError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMediaProcessingFailedError),
                jacksonTypeRef<BetaManagedAgentsMediaProcessingFailedError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMediaProcessingFailedError)
            .isEqualTo(betaManagedAgentsMediaProcessingFailedError)
    }
}
