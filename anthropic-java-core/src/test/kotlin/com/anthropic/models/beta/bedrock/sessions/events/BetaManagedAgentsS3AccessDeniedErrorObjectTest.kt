package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusExhausted
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3AccessDeniedErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsS3AccessDeniedErrorObject =
            BetaManagedAgentsS3AccessDeniedErrorObject.builder()
                .message("S3 refused the execution role of the sandbox.")
                .path("/mnt/claim")
                .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                .build()

        assertThat(betaManagedAgentsS3AccessDeniedErrorObject.message())
            .isEqualTo("S3 refused the execution role of the sandbox.")
        assertThat(betaManagedAgentsS3AccessDeniedErrorObject.path()).contains("/mnt/claim")
        assertThat(betaManagedAgentsS3AccessDeniedErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsS3AccessDeniedErrorObject.RetryStatus.ofExhausted(
                    BetaManagedAgentsRetryStatusExhausted.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3AccessDeniedErrorObject =
            BetaManagedAgentsS3AccessDeniedErrorObject.builder()
                .message("S3 refused the execution role of the sandbox.")
                .path("/mnt/claim")
                .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsS3AccessDeniedErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3AccessDeniedErrorObject),
                jacksonTypeRef<BetaManagedAgentsS3AccessDeniedErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3AccessDeniedErrorObject)
            .isEqualTo(betaManagedAgentsS3AccessDeniedErrorObject)
    }
}
