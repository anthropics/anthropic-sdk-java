package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMemoryToolConfigTest {

    @Test
    fun create() {
        val betaManagedAgentsMemoryToolConfig =
            BetaManagedAgentsMemoryToolConfig.builder()
                .enabled(true)
                .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .build()

        assertThat(betaManagedAgentsMemoryToolConfig.enabled()).isEqualTo(true)
        assertThat(betaManagedAgentsMemoryToolConfig.name())
            .isEqualTo(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
        assertThat(betaManagedAgentsMemoryToolConfig.permissionPolicy())
            .isEqualTo(
                BetaManagedAgentsMemoryToolConfig.PermissionPolicy.ofAlwaysAllow(
                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                )
            )
        assertThat(betaManagedAgentsMemoryToolConfig.type())
            .isEqualTo(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMemoryToolConfig =
            BetaManagedAgentsMemoryToolConfig.builder()
                .enabled(true)
                .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                .build()

        val roundtrippedBetaManagedAgentsMemoryToolConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMemoryToolConfig),
                jacksonTypeRef<BetaManagedAgentsMemoryToolConfig>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMemoryToolConfig)
            .isEqualTo(betaManagedAgentsMemoryToolConfig)
    }
}
