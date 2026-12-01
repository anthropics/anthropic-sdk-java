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

internal class BetaManagedAgentsGatewayMcpServerTest {

    @Test
    fun ofAwsAgentcoreGateway() {
        val awsAgentcoreGateway =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        val betaManagedAgentsGatewayMcpServer =
            BetaManagedAgentsGatewayMcpServer.ofAwsAgentcoreGateway(awsAgentcoreGateway)

        assertThat(presentVariants(betaManagedAgentsGatewayMcpServer))
            .isEqualTo(mapOf("awsAgentcoreGateway" to Optional.of(awsAgentcoreGateway)))
    }

    @Test
    fun ofAwsAgentcoreGatewayRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsGatewayMcpServer =
            BetaManagedAgentsGatewayMcpServer.ofAwsAgentcoreGateway(
                BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                    .gatewayArn(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                    )
                    .name("example-mcp")
                    .build()
            )

        val roundtrippedBetaManagedAgentsGatewayMcpServer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsGatewayMcpServer),
                jacksonTypeRef<BetaManagedAgentsGatewayMcpServer>(),
            )

        assertThat(roundtrippedBetaManagedAgentsGatewayMcpServer)
            .isEqualTo(betaManagedAgentsGatewayMcpServer)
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
        val betaManagedAgentsGatewayMcpServer =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsGatewayMcpServer>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsGatewayMcpServer.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsGatewayMcpServer: BetaManagedAgentsGatewayMcpServer
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "awsAgentcoreGateway" to betaManagedAgentsGatewayMcpServer.awsAgentcoreGateway()
            )
            .filterValues { it.isPresent }
}
