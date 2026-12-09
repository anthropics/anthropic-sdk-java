package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomTool
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolInputSchema
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolset
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetDefaultConfig
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockAgentToolTest {

    @Test
    fun ofAgentToolset20260401() {
        val agentToolset20260401 =
            BetaManagedAgentsAgentToolset20260401.builder()
                .addConfig(
                    BetaManagedAgentsBashToolConfig.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(agentToolset20260401)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentTool))
            .isEqualTo(mapOf("agentToolset20260401" to Optional.of(agentToolset20260401)))
    }

    @Test
    fun ofAgentToolset20260401Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(
                BetaManagedAgentsAgentToolset20260401.builder()
                    .addConfig(
                        BetaManagedAgentsBashToolConfig.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .defaultConfig(
                        BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockAgentTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentTool),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentTool>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentTool)
            .isEqualTo(betaManagedAgentsBedrockAgentTool)
    }

    @Test
    fun ofMcpToolset() {
        val mcpToolset =
            BetaManagedAgentsMcpToolset.builder()
                .addConfig(
                    BetaManagedAgentsMcpToolConfig.builder()
                        .enabled(true)
                        .name("name")
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsMcpToolsetDefaultConfig.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .mcpServerName("mcp_server_name")
                .build()

        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofMcpToolset(mcpToolset)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentTool))
            .isEqualTo(mapOf("mcpToolset" to Optional.of(mcpToolset)))
    }

    @Test
    fun ofMcpToolsetRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofMcpToolset(
                BetaManagedAgentsMcpToolset.builder()
                    .addConfig(
                        BetaManagedAgentsMcpToolConfig.builder()
                            .enabled(true)
                            .name("name")
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .defaultConfig(
                        BetaManagedAgentsMcpToolsetDefaultConfig.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .mcpServerName("mcp_server_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockAgentTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentTool),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentTool>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentTool)
            .isEqualTo(betaManagedAgentsBedrockAgentTool)
    }

    @Test
    fun ofCustom() {
        val custom =
            BetaManagedAgentsCustomTool.builder()
                .description("description")
                .inputSchema(
                    BetaManagedAgentsCustomToolInputSchema.builder()
                        .properties(
                            BetaManagedAgentsCustomToolInputSchema.Properties.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .addRequired("string")
                        .build()
                )
                .name("name")
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .build()

        val betaManagedAgentsBedrockAgentTool = BetaManagedAgentsBedrockAgentTool.ofCustom(custom)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentTool))
            .isEqualTo(mapOf("custom" to Optional.of(custom)))
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofCustom(
                BetaManagedAgentsCustomTool.builder()
                    .description("description")
                    .inputSchema(
                        BetaManagedAgentsCustomToolInputSchema.builder()
                            .properties(
                                BetaManagedAgentsCustomToolInputSchema.Properties.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .addRequired("string")
                            .build()
                    )
                    .name("name")
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockAgentTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentTool),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentTool>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentTool)
            .isEqualTo(betaManagedAgentsBedrockAgentTool)
    }

    @Test
    fun ofMemoryToolset20261030() {
        val memoryToolset20261030 =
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

        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofMemoryToolset20261030(memoryToolset20261030)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentTool))
            .isEqualTo(mapOf("memoryToolset20261030" to Optional.of(memoryToolset20261030)))
    }

    @Test
    fun ofMemoryToolset20261030Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentTool =
            BetaManagedAgentsBedrockAgentTool.ofMemoryToolset20261030(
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
            )

        val roundtrippedBetaManagedAgentsBedrockAgentTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentTool),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentTool>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentTool)
            .isEqualTo(betaManagedAgentsBedrockAgentTool)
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
        val betaManagedAgentsBedrockAgentTool =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockAgentTool>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockAgentTool.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockAgentTool: BetaManagedAgentsBedrockAgentTool
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "agentToolset20260401" to betaManagedAgentsBedrockAgentTool.agentToolset20260401(),
                "mcpToolset" to betaManagedAgentsBedrockAgentTool.mcpToolset(),
                "custom" to betaManagedAgentsBedrockAgentTool.custom(),
                "memoryToolset20261030" to betaManagedAgentsBedrockAgentTool.memoryToolset20261030(),
            )
            .filterValues { it.isPresent }
}
