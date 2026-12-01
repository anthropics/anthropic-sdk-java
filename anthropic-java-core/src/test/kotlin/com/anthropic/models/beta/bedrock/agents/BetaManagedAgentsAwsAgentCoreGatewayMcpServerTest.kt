package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAwsAgentCoreGatewayMcpServerTest {

    @Test
    fun create() {
        val betaManagedAgentsAwsAgentCoreGatewayMcpServer =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        assertThat(betaManagedAgentsAwsAgentCoreGatewayMcpServer.gatewayArn())
            .isEqualTo(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
            )
        assertThat(betaManagedAgentsAwsAgentCoreGatewayMcpServer.name()).isEqualTo("example-mcp")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAwsAgentCoreGatewayMcpServer =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                .gatewayArn(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                )
                .name("example-mcp")
                .build()

        val roundtrippedBetaManagedAgentsAwsAgentCoreGatewayMcpServer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAwsAgentCoreGatewayMcpServer),
                jacksonTypeRef<BetaManagedAgentsAwsAgentCoreGatewayMcpServer>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAwsAgentCoreGatewayMcpServer)
            .isEqualTo(betaManagedAgentsAwsAgentCoreGatewayMcpServer)
    }
}
