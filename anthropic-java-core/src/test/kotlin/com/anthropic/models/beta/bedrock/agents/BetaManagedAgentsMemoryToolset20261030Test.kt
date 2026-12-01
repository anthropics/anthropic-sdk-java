package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMemoryToolset20261030Test {

    @Test
    fun create() {
        val betaManagedAgentsMemoryToolset20261030 =
            BetaManagedAgentsMemoryToolset20261030.builder()
                .addConfig(
                    BetaManagedAgentsMemoryToolConfig.builder()
                        .enabled(true)
                        .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsMemoryToolset20261030.configs())
            .containsExactly(
                BetaManagedAgentsMemoryToolConfig.builder()
                    .enabled(true)
                    .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .build()
            )
        assertThat(betaManagedAgentsMemoryToolset20261030.defaultConfig())
            .isEqualTo(
                BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                    .enabled(true)
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMemoryToolset20261030 =
            BetaManagedAgentsMemoryToolset20261030.builder()
                .addConfig(
                    BetaManagedAgentsMemoryToolConfig.builder()
                        .enabled(true)
                        .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsMemoryToolset20261030 =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMemoryToolset20261030),
                jacksonTypeRef<BetaManagedAgentsMemoryToolset20261030>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMemoryToolset20261030)
            .isEqualTo(betaManagedAgentsMemoryToolset20261030)
    }
}
