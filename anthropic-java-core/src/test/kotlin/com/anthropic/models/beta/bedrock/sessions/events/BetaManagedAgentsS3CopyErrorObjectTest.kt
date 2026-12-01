package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusRetrying
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3CopyErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsS3CopyErrorObject =
            BetaManagedAgentsS3CopyErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsS3CopyErrorObject.message()).isEqualTo("message")
        assertThat(betaManagedAgentsS3CopyErrorObject.path()).contains("path")
        assertThat(betaManagedAgentsS3CopyErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsS3CopyErrorObject.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3CopyErrorObject =
            BetaManagedAgentsS3CopyErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsS3CopyErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3CopyErrorObject),
                jacksonTypeRef<BetaManagedAgentsS3CopyErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3CopyErrorObject)
            .isEqualTo(betaManagedAgentsS3CopyErrorObject)
    }
}
