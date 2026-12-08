package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequiresSetupErrorDetailsTest {

    @Test
    fun create() {
        val betaConnectorRequiresSetupErrorDetails =
            BetaConnectorRequiresSetupErrorDetails.of(
                BetaConnectorRequiresSetupErrorDetails.Setup.OAUTH_CLIENT
            )

        assertThat(betaConnectorRequiresSetupErrorDetails.setup())
            .isEqualTo(BetaConnectorRequiresSetupErrorDetails.Setup.OAUTH_CLIENT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequiresSetupErrorDetails =
            BetaConnectorRequiresSetupErrorDetails.of(
                BetaConnectorRequiresSetupErrorDetails.Setup.OAUTH_CLIENT
            )

        val roundtrippedBetaConnectorRequiresSetupErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequiresSetupErrorDetails),
                jacksonTypeRef<BetaConnectorRequiresSetupErrorDetails>(),
            )

        assertThat(roundtrippedBetaConnectorRequiresSetupErrorDetails)
            .isEqualTo(betaConnectorRequiresSetupErrorDetails)
    }
}
