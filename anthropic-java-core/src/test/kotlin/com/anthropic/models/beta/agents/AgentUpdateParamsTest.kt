package com.anthropic.models.beta.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.sessions.BetaManagedAgentsMultiagentParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsMultiagentRosterEntryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentUpdateParamsTest {

    @Test
    fun create() {
        AgentUpdateParams.builder()
            .agentId("agent_011CZkYpogX7uDKUyvBTophP")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .description("updated")
            .awsRoleExecutionIdentity("arn:aws:iam::228601553692:role/T")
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
            .metadata(
                AgentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .model(
                BetaManagedAgentsModelConfigParams.builder()
                    .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                    .effort(
                        BetaManagedAgentsModelConfigParams.Effort.BetaManagedAgentsEffortLevel.LOW
                    )
                    .inferenceGeo("inference_geo")
                    .speed(BetaManagedAgentsModelConfigParams.Speed.STANDARD)
                    .build()
            )
            .coordinatorMultiagent(
                listOf(
                    BetaManagedAgentsMultiagentRosterEntryParams.ofString(
                        "agent_011CZkYqphY8vELVzwCUpqiQ"
                    ),
                    BetaManagedAgentsMultiagentRosterEntryParams.ofSelf(
                        BetaManagedAgentsMultiagentSelfParams.builder().build()
                    ),
                )
            )
            .name("name")
            .addSkill(
                BetaManagedAgentsAnthropicSkillParams.builder().skillId("xlsx").version("1").build()
            )
            .system(
                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
            )
            .addTool(
                BetaManagedAgentsAgentToolset20260401Params.builder()
                    .addConfig(
                        BetaManagedAgentsBashToolConfigParams.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                            .build()
                    )
                    .defaultConfig(
                        BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .build()
            )
            .version(1)
            .build()
    }

    @Test
    fun pathParams() {
        val params = AgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        assertThat(params._pathParam(0)).isEqualTo("agent_011CZkYpogX7uDKUyvBTophP")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            AgentUpdateParams.builder()
                .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .description("updated")
                .awsRoleExecutionIdentity("arn:aws:iam::228601553692:role/T")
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
                .metadata(
                    AgentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .model(
                    BetaManagedAgentsModelConfigParams.builder()
                        .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                        .effort(
                            BetaManagedAgentsModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                                .LOW
                        )
                        .inferenceGeo("inference_geo")
                        .speed(BetaManagedAgentsModelConfigParams.Speed.STANDARD)
                        .build()
                )
                .coordinatorMultiagent(
                    listOf(
                        BetaManagedAgentsMultiagentRosterEntryParams.ofString(
                            "agent_011CZkYqphY8vELVzwCUpqiQ"
                        ),
                        BetaManagedAgentsMultiagentRosterEntryParams.ofSelf(
                            BetaManagedAgentsMultiagentSelfParams.builder().build()
                        ),
                    )
                )
                .name("name")
                .addSkill(
                    BetaManagedAgentsAnthropicSkillParams.builder()
                        .skillId("xlsx")
                        .version("1")
                        .build()
                )
                .system(
                    "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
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
                .version(1)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "managed-agents-2026-04-01")
                            .joinToString(","),
                    )
                    .put("anthropic-workspace-id", "wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = AgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            AgentUpdateParams.builder()
                .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .description("updated")
                .awsRoleExecutionIdentity("arn:aws:iam::228601553692:role/T")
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
                .metadata(
                    AgentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .model(
                    BetaManagedAgentsModelConfigParams.builder()
                        .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                        .effort(
                            BetaManagedAgentsModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                                .LOW
                        )
                        .inferenceGeo("inference_geo")
                        .speed(BetaManagedAgentsModelConfigParams.Speed.STANDARD)
                        .build()
                )
                .coordinatorMultiagent(
                    listOf(
                        BetaManagedAgentsMultiagentRosterEntryParams.ofString(
                            "agent_011CZkYqphY8vELVzwCUpqiQ"
                        ),
                        BetaManagedAgentsMultiagentRosterEntryParams.ofSelf(
                            BetaManagedAgentsMultiagentSelfParams.builder().build()
                        ),
                    )
                )
                .name("name")
                .addSkill(
                    BetaManagedAgentsAnthropicSkillParams.builder()
                        .skillId("xlsx")
                        .version("1")
                        .build()
                )
                .system(
                    "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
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
                .version(1)
                .build()

        val body = params._body()

        assertThat(body.description()).contains("updated")
        assertThat(body.executionIdentity())
            .contains(
                BetaManagedAgentsExecutionIdentityParams.ofAwsRole(
                    "arn:aws:iam::228601553692:role/T"
                )
            )
        assertThat(body.mcpServers().getOrNull())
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
        assertThat(body.metadata())
            .contains(
                AgentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.model())
            .contains(
                AgentUpdateParams.Model.ofBetaManagedAgentsModelConfigParams(
                    BetaManagedAgentsModelConfigParams.builder()
                        .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                        .effort(
                            BetaManagedAgentsModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                                .LOW
                        )
                        .inferenceGeo("inference_geo")
                        .speed(BetaManagedAgentsModelConfigParams.Speed.STANDARD)
                        .build()
                )
            )
        assertThat(body.multiagent())
            .contains(
                BetaManagedAgentsMultiagentParams.ofCoordinator(
                    BetaManagedAgentsMultiagentCoordinatorParams.builder()
                        .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                        .build()
                )
            )
        assertThat(body.name()).contains("name")
        assertThat(body.skills().getOrNull())
            .containsExactly(
                BetaManagedAgentsSkillParams.ofAnthropic(
                    BetaManagedAgentsAnthropicSkillParams.builder()
                        .skillId("xlsx")
                        .version("1")
                        .build()
                )
            )
        assertThat(body.system())
            .contains(
                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
            )
        assertThat(body.tools().getOrNull())
            .containsExactly(
                AgentUpdateParams.Tool.ofAgentToolset20260401(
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
        assertThat(body.version()).contains(1)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = AgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        val body = params._body()
    }
}
