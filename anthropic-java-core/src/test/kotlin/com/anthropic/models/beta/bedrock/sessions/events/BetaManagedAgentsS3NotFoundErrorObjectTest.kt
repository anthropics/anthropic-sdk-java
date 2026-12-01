package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusRetrying
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3NotFoundErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsS3NotFoundErrorObject =
            BetaManagedAgentsS3NotFoundErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsS3NotFoundErrorObject.message()).isEqualTo("message")
        assertThat(betaManagedAgentsS3NotFoundErrorObject.path()).contains("path")
        assertThat(betaManagedAgentsS3NotFoundErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsS3NotFoundErrorObject.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3NotFoundErrorObject =
            BetaManagedAgentsS3NotFoundErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsS3NotFoundErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3NotFoundErrorObject),
                jacksonTypeRef<BetaManagedAgentsS3NotFoundErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3NotFoundErrorObject)
            .isEqualTo(betaManagedAgentsS3NotFoundErrorObject)
    }
}
