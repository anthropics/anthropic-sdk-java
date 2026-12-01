package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusRetrying
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3MountErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsS3MountErrorObject =
            BetaManagedAgentsS3MountErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsS3MountErrorObject.message()).isEqualTo("message")
        assertThat(betaManagedAgentsS3MountErrorObject.path()).contains("path")
        assertThat(betaManagedAgentsS3MountErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsS3MountErrorObject.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3MountErrorObject =
            BetaManagedAgentsS3MountErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsS3MountErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3MountErrorObject),
                jacksonTypeRef<BetaManagedAgentsS3MountErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3MountErrorObject)
            .isEqualTo(betaManagedAgentsS3MountErrorObject)
    }
}
