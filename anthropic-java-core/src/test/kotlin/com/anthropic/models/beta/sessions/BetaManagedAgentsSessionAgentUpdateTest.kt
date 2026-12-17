package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsEnabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsUrlMcpServerParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionAgentUpdateTest {

    @Test
    fun create() {
        val betaManagedAgentsSessionAgentUpdate =
            BetaManagedAgentsSessionAgentUpdate.builder()
                .addMcpServer(
                    BetaManagedAgentsUrlMcpServerParams.builder()
                        .name("example-mcp")
                        .url("https://example-server.modelcontextprotocol.io/sse")
                        .skills(
                            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                                .defaultConfig(
                                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .addTool(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsSessionAgentUpdate.mcpServers().getOrNull())
            .containsExactly(
                BetaManagedAgentsUrlMcpServerParams.builder()
                    .name("example-mcp")
                    .url("https://example-server.modelcontextprotocol.io/sse")
                    .skills(
                        BetaManagedAgentsMcpSkillsEnabledParams.builder()
                            .defaultConfig(
                                BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(betaManagedAgentsSessionAgentUpdate.tools().getOrNull())
            .containsExactly(
                BetaManagedAgentsSessionAgentUpdate.Tool.ofAgentToolset20260401(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
            )
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaManagedAgentsSessionAgentUpdate =
            BetaManagedAgentsSessionAgentUpdate.builder().build()

        val betaManagedAgentsSessionAgentUpdate =
            baseBetaManagedAgentsSessionAgentUpdate
                .toBuilder()
                .addMcpServer(
                    BetaManagedAgentsUrlMcpServerParams.builder()
                        .name("example-mcp")
                        .url("https://example-server.modelcontextprotocol.io/sse")
                        .skills(
                            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                                .defaultConfig(
                                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .addTool(
                    BetaManagedAgentsSessionAgentUpdate.Tool.ofAgentToolset20260401(
                        BetaManagedAgentsAgentToolset20260401Params.builder()
                            .addConfig(
                                BetaManagedAgentsBashToolConfigParams.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                    .build()
                            )
                            .defaultConfig(
                                BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                )
                .build()

        assertThat(betaManagedAgentsSessionAgentUpdate.mcpServers().getOrNull())
            .containsExactly(
                BetaManagedAgentsUrlMcpServerParams.builder()
                    .name("example-mcp")
                    .url("https://example-server.modelcontextprotocol.io/sse")
                    .skills(
                        BetaManagedAgentsMcpSkillsEnabledParams.builder()
                            .defaultConfig(
                                BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(betaManagedAgentsSessionAgentUpdate.tools().getOrNull())
            .containsExactly(
                BetaManagedAgentsSessionAgentUpdate.Tool.ofAgentToolset20260401(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAgentUpdate =
            BetaManagedAgentsSessionAgentUpdate.builder()
                .addMcpServer(
                    BetaManagedAgentsUrlMcpServerParams.builder()
                        .name("example-mcp")
                        .url("https://example-server.modelcontextprotocol.io/sse")
                        .skills(
                            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                                .defaultConfig(
                                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .addTool(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsSessionAgentUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAgentUpdate),
                jacksonTypeRef<BetaManagedAgentsSessionAgentUpdate>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAgentUpdate)
            .isEqualTo(betaManagedAgentsSessionAgentUpdate)
    }
}
