package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagCredentialsNotEnabledErrorDetailsTest {

    @Test
    fun create() {
        val betaClaudeTagCredentialsNotEnabledErrorDetails =
            BetaClaudeTagCredentialsNotEnabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagCredentialsNotEnabledErrorDetails =
            BetaClaudeTagCredentialsNotEnabledErrorDetails.builder().build()

        val roundtrippedBetaClaudeTagCredentialsNotEnabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagCredentialsNotEnabledErrorDetails),
                jacksonTypeRef<BetaClaudeTagCredentialsNotEnabledErrorDetails>(),
            )

        assertThat(roundtrippedBetaClaudeTagCredentialsNotEnabledErrorDetails)
            .isEqualTo(betaClaudeTagCredentialsNotEnabledErrorDetails)
    }
}
