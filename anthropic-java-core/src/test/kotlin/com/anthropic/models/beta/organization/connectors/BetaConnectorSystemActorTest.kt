package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorSystemActorTest {

    @Test
    fun create() {
        val betaConnectorSystemActor = BetaConnectorSystemActor.of("default-connectors")

        assertThat(betaConnectorSystemActor.service()).contains("default-connectors")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorSystemActor = BetaConnectorSystemActor.of("default-connectors")

        val roundtrippedBetaConnectorSystemActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorSystemActor),
                jacksonTypeRef<BetaConnectorSystemActor>(),
            )

        assertThat(roundtrippedBetaConnectorSystemActor).isEqualTo(betaConnectorSystemActor)
    }
}
