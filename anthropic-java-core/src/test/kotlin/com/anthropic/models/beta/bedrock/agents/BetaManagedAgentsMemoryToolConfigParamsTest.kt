package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMemoryToolConfigParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMemoryToolConfigParams =
            BetaManagedAgentsMemoryToolConfigParams.builder()
                .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .enabled(true)
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .build()

        assertThat(betaManagedAgentsMemoryToolConfigParams.name())
            .isEqualTo(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
        assertThat(betaManagedAgentsMemoryToolConfigParams.enabled()).contains(true)
        assertThat(betaManagedAgentsMemoryToolConfigParams.permissionPolicy())
            .contains(
                BetaManagedAgentsMemoryToolConfigParams.PermissionPolicy.ofAlwaysAllow(
                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                )
            )
        assertThat(betaManagedAgentsMemoryToolConfigParams.type())
            .contains(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMemoryToolConfigParams =
            BetaManagedAgentsMemoryToolConfigParams.builder()
                .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .enabled(true)
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .build()

        val roundtrippedBetaManagedAgentsMemoryToolConfigParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMemoryToolConfigParams),
                jacksonTypeRef<BetaManagedAgentsMemoryToolConfigParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMemoryToolConfigParams)
            .isEqualTo(betaManagedAgentsMemoryToolConfigParams)
    }
}
