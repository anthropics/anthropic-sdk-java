package com.anthropic.services.blocking.beta.organization.claudetag

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagGuestPolicyAllow
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagReplyModeAutomatic
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagSettingsCreate
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagSettingsUpdate
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagSlackChannelIdentifiers
import com.anthropic.models.beta.organization.claudetag.slackchannels.SlackChannelCreateParams
import com.anthropic.models.beta.organization.claudetag.slackchannels.SlackChannelDeleteParams
import com.anthropic.models.beta.organization.claudetag.slackchannels.SlackChannelListParams
import com.anthropic.models.beta.organization.claudetag.slackchannels.SlackChannelRetrieveParams
import com.anthropic.models.beta.organization.claudetag.slackchannels.SlackChannelUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SlackChannelServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val slackChannelService =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannel =
            slackChannelService.create(
                SlackChannelCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .slack(
                        BetaClaudeTagSlackChannelIdentifiers.builder()
                            .channelId("C0456EFGH")
                            .workspaceId("T0123ABCD")
                            .build()
                    )
                    .settings(
                        BetaClaudeTagSettingsCreate.builder()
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

        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun retrieve() {
        val slackChannelService =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannel =
            slackChannelService.retrieve(
                SlackChannelRetrieveParams.builder()
                    .id("slch_01SvpyRQK3nN6eH9uhRA7n1q")
                    .includeInherited(true)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun update() {
        val slackChannelService =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannel =
            slackChannelService.update(
                SlackChannelUpdateParams.builder()
                    .id("slch_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .settings(
                        BetaClaudeTagSettingsUpdate.builder()
                            .enabled(true)
                            .environmentId("x")
                            .guestPolicy(BetaClaudeTagGuestPolicyAllow.builder().build())
                            .instructions("instructions")
                            .model("x")
                            .replyMode(BetaClaudeTagReplyModeAutomatic.builder().build())
                            .build()
                    )
                    .build()
            )

        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun list() {
        val slackChannelService =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page =
            slackChannelService.list(
                SlackChannelListParams.builder().slackWorkspaceId("slack_workspace_id").build()
            )

        page.response().validate()
    }

    @Test
    fun delete() {
        val slackChannelService =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedSlackChannel =
            slackChannelService.delete(
                SlackChannelDeleteParams.builder()
                    .id("slch_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagDeletedSlackChannel.validate()
    }
}
