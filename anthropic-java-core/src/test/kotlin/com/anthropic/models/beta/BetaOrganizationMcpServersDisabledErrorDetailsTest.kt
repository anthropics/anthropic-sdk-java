package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaOrganizationMcpServersDisabledErrorDetailsTest {

    @Test
    fun create() {
        val betaOrganizationMcpServersDisabledErrorDetails =
            BetaOrganizationMcpServersDisabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaOrganizationMcpServersDisabledErrorDetails =
            BetaOrganizationMcpServersDisabledErrorDetails.builder().build()

        val roundtrippedBetaOrganizationMcpServersDisabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaOrganizationMcpServersDisabledErrorDetails),
                jacksonTypeRef<BetaOrganizationMcpServersDisabledErrorDetails>(),
            )

        assertThat(roundtrippedBetaOrganizationMcpServersDisabledErrorDetails)
            .isEqualTo(betaOrganizationMcpServersDisabledErrorDetails)
    }
}
