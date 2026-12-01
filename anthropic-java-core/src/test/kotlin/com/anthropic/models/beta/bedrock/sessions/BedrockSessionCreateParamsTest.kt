package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEventParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockSessionCreateParamsTest {

    @Test
    fun create() {
        BedrockSessionCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .agent("agent_011CZkYpogX7uDKUyvBTophP")
            .environmentId(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
            )
            .budget(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
            .executionIdentity(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::111122223333:role/ExampleRole"
                )
            )
            .addInitialEvent(
                BetaManagedAgentsBedrockUserMessageEventParams.builder()
                    .addTextContent("Summarize claim 2291.")
                    .build()
            )
            .metadata(
                BedrockSessionCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .addResource(
                BetaManagedAgentsS3MountResourceParams.builder()
                    .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_WRITE)
                    .mountPath("/mnt/outputs")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/outputs/{session_id}/")
                    .description("The finished claim report")
                    .instructions("Cite the file and page for every fact you take from these.")
                    .isOutput(true)
                    .build()
            )
            .roleArn("arn:y:iam::i:role/y")
            .title("Claim 2291")
            .workingDirectory("/")
            .build()
    }

    @Test
    fun headers() {
        val params =
            BedrockSessionCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleRole"
                    )
                )
                .addInitialEvent(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .addTextContent("Summarize claim 2291.")
                        .build()
                )
                .metadata(
                    BedrockSessionCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsS3MountResourceParams.builder()
                        .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/{session_id}/")
                        .description("The finished claim report")
                        .instructions("Cite the file and page for every fact you take from these.")
                        .isOutput(true)
                        .build()
                )
                .roleArn("arn:y:iam::i:role/y")
                .title("Claim 2291")
                .workingDirectory("/")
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
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            BedrockSessionCreateParams.builder()
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockSessionCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleRole"
                    )
                )
                .addInitialEvent(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .addTextContent("Summarize claim 2291.")
                        .build()
                )
                .metadata(
                    BedrockSessionCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsS3MountResourceParams.builder()
                        .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/{session_id}/")
                        .description("The finished claim report")
                        .instructions("Cite the file and page for every fact you take from these.")
                        .isOutput(true)
                        .build()
                )
                .roleArn("arn:y:iam::i:role/y")
                .title("Claim 2291")
                .workingDirectory("/")
                .build()

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(BedrockSessionCreateParams.Agent.ofString("agent_011CZkYpogX7uDKUyvBTophP"))
        assertThat(body.environmentId())
            .isEqualTo(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
            )
        assertThat(body.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(body.executionIdentity())
            .contains(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::111122223333:role/ExampleRole"
                )
            )
        assertThat(body.initialEvents().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockUserMessageEventParams.builder()
                    .addTextContent("Summarize claim 2291.")
                    .build()
            )
        assertThat(body.metadata())
            .contains(
                BedrockSessionCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.resources().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(
                    BetaManagedAgentsS3MountResourceParams.builder()
                        .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/{session_id}/")
                        .description("The finished claim report")
                        .instructions("Cite the file and page for every fact you take from these.")
                        .isOutput(true)
                        .build()
                )
            )
        assertThat(body.roleArn()).contains("arn:y:iam::i:role/y")
        assertThat(body.title()).contains("Claim 2291")
        assertThat(body.workingDirectory()).contains("/")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockSessionCreateParams.builder()
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .build()

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(BedrockSessionCreateParams.Agent.ofString("agent_011CZkYpogX7uDKUyvBTophP"))
        assertThat(body.environmentId())
            .isEqualTo(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
            )
    }
}
