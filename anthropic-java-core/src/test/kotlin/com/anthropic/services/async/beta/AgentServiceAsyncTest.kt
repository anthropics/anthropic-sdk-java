package com.anthropic.services.async.beta

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.AgentArchiveParams
import com.anthropic.models.beta.agents.AgentCreateParams
import com.anthropic.models.beta.agents.AgentRetrieveParams
import com.anthropic.models.beta.agents.AgentUpdateParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsAnthropicSkillParams
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsEnabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagent20261001Params
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentAdvisorDisabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentInlineAgentsDisabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSubagentsEnabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentWorkflowsEnabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsUrlMcpServerParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsMultiagentRosterEntryParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AgentServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val agentServiceAsync =
            client.beta().agents().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsAgentFuture =
            agentServiceAsync.create(
                AgentCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .model(
                        BetaManagedAgentsModelConfigParams.builder()
                            .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                            .effort(
                                BetaManagedAgentsModelConfigParams.Effort
                                    .BetaManagedAgentsEffortLevel
                                    .HIGH
                            )
                            .inferenceGeo("inference_geo")
                            .speed(BetaManagedAgentsModelConfigParams.Speed.STANDARD)
                            .build()
                    )
                    .name("My First Agent")
                    .description("A general-purpose starter agent.")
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
                        AgentCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .multiagent(
                        BetaManagedAgentsMultiagent20261001Params.builder()
                            .advisor(
                                BetaManagedAgentsMultiagentAdvisorDisabledParams.builder().build()
                            )
                            .subagents(
                                BetaManagedAgentsMultiagentSubagentsEnabledParams.builder()
                                    .inlineAgents(
                                        BetaManagedAgentsMultiagentInlineAgentsDisabledParams
                                            .builder()
                                            .build()
                                    )
                                    .addPredefinedAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                                    .build()
                            )
                            .workflows(
                                BetaManagedAgentsMultiagentWorkflowsEnabledParams.builder()
                                    .inlineAgents(
                                        BetaManagedAgentsMultiagentInlineAgentsDisabledParams
                                            .builder()
                                            .build()
                                    )
                                    .addPredefinedAgent(
                                        BetaManagedAgentsAgentParams.builder()
                                            .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                                            .version(1)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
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
                    .build()
            )

        val betaManagedAgentsAgent = betaManagedAgentsAgentFuture.get()
        betaManagedAgentsAgent.validate()
    }

    @Test
    fun retrieve() {
        val agentServiceAsync =
            client.beta().agents().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsAgentFuture =
            agentServiceAsync.retrieve(
                AgentRetrieveParams.builder()
                    .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                    .version(0)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        val betaManagedAgentsAgent = betaManagedAgentsAgentFuture.get()
        betaManagedAgentsAgent.validate()
    }

    @Test
    fun update() {
        val agentServiceAsync =
            client.beta().agents().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsAgentFuture =
            agentServiceAsync.update(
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
                                BetaManagedAgentsModelConfigParams.Effort
                                    .BetaManagedAgentsEffortLevel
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
            )

        val betaManagedAgentsAgent = betaManagedAgentsAgentFuture.get()
        betaManagedAgentsAgent.validate()
    }

    @Test
    fun list() {
        val agentServiceAsync =
            client.beta().agents().withOptions { it.putQueryParam("beta", "true") }

        val pageFuture = agentServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun archive() {
        val agentServiceAsync =
            client.beta().agents().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsAgentFuture =
            agentServiceAsync.archive(
                AgentArchiveParams.builder()
                    .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        val betaManagedAgentsAgent = betaManagedAgentsAgentFuture.get()
        betaManagedAgentsAgent.validate()
    }
}
