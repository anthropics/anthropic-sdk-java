package com.anthropic.services.blocking.beta.organization.claudetag

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagGuestPolicyAllow
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagReplyModeAutomatic
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagSettingsUpdate
import com.anthropic.models.beta.organization.claudetag.slackworkspaces.SlackWorkspaceRetrieveParams
import com.anthropic.models.beta.organization.claudetag.slackworkspaces.SlackWorkspaceUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SlackWorkspaceServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val slackWorkspaceService =
            client.beta().organization().claudeTag().slackWorkspaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackWorkspace =
            slackWorkspaceService.retrieve(
                SlackWorkspaceRetrieveParams.builder()
                    .id("slws_01Hq8TzW5mKc2YbX7vNd4RfJ")
                    .includeInherited(true)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagSlackWorkspace.validate()
    }

    @Test
    fun update() {
        val slackWorkspaceService =
            client.beta().organization().claudeTag().slackWorkspaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackWorkspace =
            slackWorkspaceService.update(
                SlackWorkspaceUpdateParams.builder()
                    .id("slws_01Hq8TzW5mKc2YbX7vNd4RfJ")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .settings(
                        BetaClaudeTagSettingsUpdate.builder()
                            .enabled(true)
                            .environmentId("x")
                            .guestPolicy(BetaClaudeTagGuestPolicyAllow.builder().build())
                            .instructions("Keep replies short.")
                            .model("x")
                            .replyMode(BetaClaudeTagReplyModeAutomatic.builder().build())
                            .build()
                    )
                    .build()
            )

        betaClaudeTagSlackWorkspace.validate()
    }

    @Test
    fun list() {
        val slackWorkspaceService =
            client.beta().organization().claudeTag().slackWorkspaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = slackWorkspaceService.list()

        page.response().validate()
    }
}
