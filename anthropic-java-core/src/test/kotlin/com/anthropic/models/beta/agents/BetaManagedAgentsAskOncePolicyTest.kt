package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAskOncePolicyTest {

    @Test
    fun create() {
        val betaManagedAgentsAskOncePolicy = BetaManagedAgentsAskOncePolicy.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAskOncePolicy = BetaManagedAgentsAskOncePolicy.builder().build()

        val roundtrippedBetaManagedAgentsAskOncePolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAskOncePolicy),
                jacksonTypeRef<BetaManagedAgentsAskOncePolicy>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAskOncePolicy)
            .isEqualTo(betaManagedAgentsAskOncePolicy)
    }
}
