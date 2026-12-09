package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorUserActorTest {

    @Test
    fun create() {
        val betaConnectorUserActor =
            BetaConnectorUserActor.builder()
                .emailAddress("email_address")
                .name("name")
                .userId("user_id")
                .build()

        assertThat(betaConnectorUserActor.emailAddress()).contains("email_address")
        assertThat(betaConnectorUserActor.name()).contains("name")
        assertThat(betaConnectorUserActor.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorUserActor =
            BetaConnectorUserActor.builder()
                .emailAddress("email_address")
                .name("name")
                .userId("user_id")
                .build()

        val roundtrippedBetaConnectorUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorUserActor),
                jacksonTypeRef<BetaConnectorUserActor>(),
            )

        assertThat(roundtrippedBetaConnectorUserActor).isEqualTo(betaConnectorUserActor)
    }
}
