package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAwsAgentCoreGatewayMcpServerParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsAwsAgentCoreGatewayMcpServerParams =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        assertThat(betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.gatewayArn())
            .isEqualTo(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
            )
        assertThat(betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.name())
            .isEqualTo("example-mcp")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAwsAgentCoreGatewayMcpServerParams =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        val roundtrippedBetaManagedAgentsAwsAgentCoreGatewayMcpServerParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAwsAgentCoreGatewayMcpServerParams),
                jacksonTypeRef<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAwsAgentCoreGatewayMcpServerParams)
            .isEqualTo(betaManagedAgentsAwsAgentCoreGatewayMcpServerParams)
    }
}
