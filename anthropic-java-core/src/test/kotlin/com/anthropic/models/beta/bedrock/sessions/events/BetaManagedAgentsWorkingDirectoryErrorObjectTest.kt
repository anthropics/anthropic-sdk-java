package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusRetrying
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsWorkingDirectoryErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsWorkingDirectoryErrorObject =
            BetaManagedAgentsWorkingDirectoryErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsWorkingDirectoryErrorObject.message()).isEqualTo("message")
        assertThat(betaManagedAgentsWorkingDirectoryErrorObject.path()).contains("path")
        assertThat(betaManagedAgentsWorkingDirectoryErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsWorkingDirectoryErrorObject.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsWorkingDirectoryErrorObject =
            BetaManagedAgentsWorkingDirectoryErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsWorkingDirectoryErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsWorkingDirectoryErrorObject),
                jacksonTypeRef<BetaManagedAgentsWorkingDirectoryErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsWorkingDirectoryErrorObject)
            .isEqualTo(betaManagedAgentsWorkingDirectoryErrorObject)
    }
}
