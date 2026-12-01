package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsGatewayMcpServerParamsTest {

    @Test
    fun ofAwsAgentcoreGateway() {
        val awsAgentcoreGateway =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        val betaManagedAgentsGatewayMcpServerParams =
            BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(awsAgentcoreGateway)

        assertThat(presentVariants(betaManagedAgentsGatewayMcpServerParams))
            .isEqualTo(mapOf("awsAgentcoreGateway" to Optional.of(awsAgentcoreGateway)))
    }

    @Test
    fun ofAwsAgentcoreGatewayRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsGatewayMcpServerParams =
            BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(
                BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                    .gatewayArn(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                    )
                    .name("example-mcp")
                    .build()
            )

        val roundtrippedBetaManagedAgentsGatewayMcpServerParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsGatewayMcpServerParams),
                jacksonTypeRef<BetaManagedAgentsGatewayMcpServerParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsGatewayMcpServerParams)
            .isEqualTo(betaManagedAgentsGatewayMcpServerParams)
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
        val betaManagedAgentsGatewayMcpServerParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsGatewayMcpServerParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsGatewayMcpServerParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsGatewayMcpServerParams: BetaManagedAgentsGatewayMcpServerParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "awsAgentcoreGateway" to
                    betaManagedAgentsGatewayMcpServerParams.awsAgentcoreGateway()
            )
            .filterValues { it.isPresent }
}
