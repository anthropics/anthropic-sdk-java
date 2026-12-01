package com.anthropic.models.beta.bedrock.sessions.threads

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServer
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionThreadAgent
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionThreadAgentEntryTest {

    @Test
    fun ofAgent() {
        val agent =
            BetaManagedAgentsBedrockSessionThreadAgent.builder()
                .id("id")
                .description("description")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .model(
                    BetaManagedAgentsModelConfig.builder()
                        .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                        .effort(BetaManagedAgentsEffortLow.builder().build())
                        .inferenceGeo("inference_geo")
                        .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                        .build()
                )
                .name("name")
                .addSandboxPathSkill("/workspace/skills")
                .system("system")
                .addTool(
                    BetaManagedAgentsAgentToolset20260401.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfig.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
                .version(0)
                .build()

        val betaManagedAgentsBedrockSessionThreadAgentEntry =
            BetaManagedAgentsBedrockSessionThreadAgentEntry.ofAgent(agent)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionThreadAgentEntry))
            .isEqualTo(mapOf("agent" to Optional.of(agent)))
    }

    @Test
    fun ofAgentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionThreadAgentEntry =
            BetaManagedAgentsBedrockSessionThreadAgentEntry.ofAgent(
                BetaManagedAgentsBedrockSessionThreadAgent.builder()
                    .id("id")
                    .description("description")
                    .addMcpServer(
                        BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                            .gatewayArn(
                                "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                            )
                            .name("example-mcp")
                            .build()
                    )
                    .model(
                        BetaManagedAgentsModelConfig.builder()
                            .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                            .effort(BetaManagedAgentsEffortLow.builder().build())
                            .inferenceGeo("inference_geo")
                            .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                            .build()
                    )
                    .name("name")
                    .addSandboxPathSkill("/workspace/skills")
                    .system("system")
                    .addTool(
                        BetaManagedAgentsAgentToolset20260401.builder()
                            .addConfig(
                                BetaManagedAgentsBashToolConfig.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .defaultConfig(
                                BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .version(0)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionThreadAgentEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionThreadAgentEntry),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionThreadAgentEntry>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionThreadAgentEntry)
            .isEqualTo(betaManagedAgentsBedrockSessionThreadAgentEntry)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaManagedAgentsBedrockSessionThreadAgentEntry =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionThreadAgentEntry>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionThreadAgentEntry.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionThreadAgentEntry:
            BetaManagedAgentsBedrockSessionThreadAgentEntry
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "agent" to betaManagedAgentsBedrockSessionThreadAgentEntry.agent()
            )
            .filterValues { it.isPresent }
}
