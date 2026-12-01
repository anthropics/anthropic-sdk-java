package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusRetrying
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMountPathConflictErrorObjectTest {

    @Test
    fun create() {
        val betaManagedAgentsMountPathConflictErrorObject =
            BetaManagedAgentsMountPathConflictErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsMountPathConflictErrorObject.message()).isEqualTo("message")
        assertThat(betaManagedAgentsMountPathConflictErrorObject.path()).contains("path")
        assertThat(betaManagedAgentsMountPathConflictErrorObject.retryStatus())
            .isEqualTo(
                BetaManagedAgentsMountPathConflictErrorObject.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMountPathConflictErrorObject =
            BetaManagedAgentsMountPathConflictErrorObject.builder()
                .message("message")
                .path("path")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMountPathConflictErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMountPathConflictErrorObject),
                jacksonTypeRef<BetaManagedAgentsMountPathConflictErrorObject>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMountPathConflictErrorObject)
            .isEqualTo(betaManagedAgentsMountPathConflictErrorObject)
    }
}
