package com.anthropic.models.beta.bedrock.sessions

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
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionMultiagentTest {

    @Test
    fun ofCoordinator() {
        val coordinator =
            BetaManagedAgentsBedrockSessionMultiagentCoordinator.builder()
                .addAgent(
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
                .build()

        val betaManagedAgentsBedrockSessionMultiagent =
            BetaManagedAgentsBedrockSessionMultiagent.ofCoordinator(coordinator)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionMultiagent))
            .isEqualTo(mapOf("coordinator" to Optional.of(coordinator)))
    }

    @Test
    fun ofCoordinatorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionMultiagent =
            BetaManagedAgentsBedrockSessionMultiagent.ofCoordinator(
                BetaManagedAgentsBedrockSessionMultiagentCoordinator.builder()
                    .addAgent(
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
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionMultiagent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionMultiagent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionMultiagent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionMultiagent)
            .isEqualTo(betaManagedAgentsBedrockSessionMultiagent)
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
        val betaManagedAgentsBedrockSessionMultiagent =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionMultiagent>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionMultiagent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionMultiagent: BetaManagedAgentsBedrockSessionMultiagent
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "coordinator" to betaManagedAgentsBedrockSessionMultiagent.coordinator()
            )
            .filterValues { it.isPresent }
}
