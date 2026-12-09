package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWaitTool20261101Test {

    @Test
    fun create() {
        val betaWaitTool20261101 =
            BetaWaitTool20261101.builder()
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .maxWaitSeconds(1L)
                .build()

        assertThat(betaWaitTool20261101.cacheControl())
            .contains(
                BetaCacheControlEphemeral.builder()
                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                    .build()
            )
        assertThat(betaWaitTool20261101.maxWaitSeconds()).contains(1L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWaitTool20261101 =
            BetaWaitTool20261101.builder()
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .maxWaitSeconds(1L)
                .build()

        val roundtrippedBetaWaitTool20261101 =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWaitTool20261101),
                jacksonTypeRef<BetaWaitTool20261101>(),
            )

        assertThat(roundtrippedBetaWaitTool20261101).isEqualTo(betaWaitTool20261101)
    }
}
