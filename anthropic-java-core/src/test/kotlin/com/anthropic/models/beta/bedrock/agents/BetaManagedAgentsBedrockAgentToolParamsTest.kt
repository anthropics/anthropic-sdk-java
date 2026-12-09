package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolInputSchema
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockAgentToolParamsTest {

    @Test
    fun ofAgentToolset20260401() {
        val agentToolset20260401 =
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

        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(agentToolset20260401)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentToolParams))
            .isEqualTo(mapOf("agentToolset20260401" to Optional.of(agentToolset20260401)))
    }

    @Test
    fun ofAgentToolset20260401Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(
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

        val roundtrippedBetaManagedAgentsBedrockAgentToolParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentToolParams),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentToolParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentToolParams)
            .isEqualTo(betaManagedAgentsBedrockAgentToolParams)
    }

    @Test
    fun ofMcpToolset() {
        val mcpToolset =
            BetaManagedAgentsMcpToolsetParams.builder()
                .mcpServerName("x")
                .addConfig(
                    BetaManagedAgentsMcpToolConfigParams.builder()
                        .name("x")
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .defaultConfig(
                    BetaManagedAgentsMcpToolsetDefaultConfigParams.builder()
                        .enabled(true)
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofMcpToolset(mcpToolset)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentToolParams))
            .isEqualTo(mapOf("mcpToolset" to Optional.of(mcpToolset)))
    }

    @Test
    fun ofMcpToolsetRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofMcpToolset(
                BetaManagedAgentsMcpToolsetParams.builder()
                    .mcpServerName("x")
                    .addConfig(
                        BetaManagedAgentsMcpToolConfigParams.builder()
                            .name("x")
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .defaultConfig(
                        BetaManagedAgentsMcpToolsetDefaultConfigParams.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockAgentToolParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentToolParams),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentToolParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentToolParams)
            .isEqualTo(betaManagedAgentsBedrockAgentToolParams)
    }

    @Test
    fun ofCustom() {
        val custom =
            BetaManagedAgentsCustomToolParams.builder()
                .description("x")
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

        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofCustom(custom)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentToolParams))
            .isEqualTo(mapOf("custom" to Optional.of(custom)))
    }

    @Test
    fun ofCustomRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofCustom(
                BetaManagedAgentsCustomToolParams.builder()
                    .description("x")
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

        val roundtrippedBetaManagedAgentsBedrockAgentToolParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentToolParams),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentToolParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentToolParams)
            .isEqualTo(betaManagedAgentsBedrockAgentToolParams)
    }

    @Test
    fun ofMemoryToolset20261030() {
        val memoryToolset20261030 =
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

        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofMemoryToolset20261030(memoryToolset20261030)

        assertThat(presentVariants(betaManagedAgentsBedrockAgentToolParams))
            .isEqualTo(mapOf("memoryToolset20261030" to Optional.of(memoryToolset20261030)))
    }

    @Test
    fun ofMemoryToolset20261030Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentToolParams =
            BetaManagedAgentsBedrockAgentToolParams.ofMemoryToolset20261030(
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
            )

        val roundtrippedBetaManagedAgentsBedrockAgentToolParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentToolParams),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentToolParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentToolParams)
            .isEqualTo(betaManagedAgentsBedrockAgentToolParams)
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
        val betaManagedAgentsBedrockAgentToolParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockAgentToolParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockAgentToolParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockAgentToolParams: BetaManagedAgentsBedrockAgentToolParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "agentToolset20260401" to
                    betaManagedAgentsBedrockAgentToolParams.agentToolset20260401(),
                "mcpToolset" to betaManagedAgentsBedrockAgentToolParams.mcpToolset(),
                "custom" to betaManagedAgentsBedrockAgentToolParams.custom(),
                "memoryToolset20261030" to
                    betaManagedAgentsBedrockAgentToolParams.memoryToolset20261030(),
            )
            .filterValues { it.isPresent }
}
