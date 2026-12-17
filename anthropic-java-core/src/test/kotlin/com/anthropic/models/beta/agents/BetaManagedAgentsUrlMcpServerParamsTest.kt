package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsUrlMcpServerParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsUrlMcpServerParams =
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

        assertThat(betaManagedAgentsUrlMcpServerParams.name()).isEqualTo("example-mcp")
        assertThat(betaManagedAgentsUrlMcpServerParams.url())
            .isEqualTo("https://example-server.modelcontextprotocol.io/sse")
        assertThat(betaManagedAgentsUrlMcpServerParams.skills())
            .contains(
                BetaManagedAgentsMcpSkillsParams.ofEnabled(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsUrlMcpServerParams =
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

        val roundtrippedBetaManagedAgentsUrlMcpServerParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsUrlMcpServerParams),
                jacksonTypeRef<BetaManagedAgentsUrlMcpServerParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsUrlMcpServerParams)
            .isEqualTo(betaManagedAgentsUrlMcpServerParams)
    }
}
