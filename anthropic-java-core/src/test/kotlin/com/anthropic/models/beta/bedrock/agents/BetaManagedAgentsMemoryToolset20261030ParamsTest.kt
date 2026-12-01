package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMemoryToolset20261030ParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMemoryToolset20261030Params =
            BetaManagedAgentsMemoryToolset20261030Params.builder()
                .addConfig(
                    BetaManagedAgentsMemoryToolConfigParams.builder()
                        .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsMemoryToolset20261030Params.configs().getOrNull())
            .containsExactly(
                BetaManagedAgentsMemoryToolConfigParams.builder()
                    .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .enabled(true)
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .build()
            )
        assertThat(betaManagedAgentsMemoryToolset20261030Params.defaultConfig())
            .contains(
                BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                    .enabled(true)
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaManagedAgentsMemoryToolset20261030Params =
            BetaManagedAgentsMemoryToolset20261030Params.builder().build()

        val betaManagedAgentsMemoryToolset20261030Params =
            baseBetaManagedAgentsMemoryToolset20261030Params
                .toBuilder()
                .addConfig(
                    BetaManagedAgentsMemoryToolConfigParams.builder()
                        .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsMemoryToolset20261030Params.configs().getOrNull())
            .containsExactly(
                BetaManagedAgentsMemoryToolConfigParams.builder()
                    .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .enabled(true)
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMemoryToolset20261030Params =
            BetaManagedAgentsMemoryToolset20261030Params.builder()
                .addConfig(
                    BetaManagedAgentsMemoryToolConfigParams.builder()
                        .name(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .type(BetaManagedAgentsMemoryToolName.MEMORY_LIST)
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsMemoryToolset20261030Params =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMemoryToolset20261030Params),
                jacksonTypeRef<BetaManagedAgentsMemoryToolset20261030Params>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMemoryToolset20261030Params)
            .isEqualTo(betaManagedAgentsMemoryToolset20261030Params)
    }
}
