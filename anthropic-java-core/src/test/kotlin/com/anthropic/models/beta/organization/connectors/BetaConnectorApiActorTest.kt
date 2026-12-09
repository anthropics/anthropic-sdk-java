package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorApiActorTest {

    @Test
    fun create() {
        val betaConnectorApiActor = BetaConnectorApiActor.of("api_key_id")

        assertThat(betaConnectorApiActor.apiKeyId()).isEqualTo("api_key_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorApiActor = BetaConnectorApiActor.of("api_key_id")

        val roundtrippedBetaConnectorApiActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorApiActor),
                jacksonTypeRef<BetaConnectorApiActor>(),
            )

        assertThat(roundtrippedBetaConnectorApiActor).isEqualTo(betaConnectorApiActor)
    }
}
