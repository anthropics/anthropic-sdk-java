package com.anthropic.services.async.beta.organization.claudetag

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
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
internal class SlackChannelServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val slackChannelServiceAsync =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannelFuture =
            slackChannelServiceAsync.create(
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

        val betaClaudeTagSlackChannel = betaClaudeTagSlackChannelFuture.get()
        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun retrieve() {
        val slackChannelServiceAsync =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannelFuture =
            slackChannelServiceAsync.retrieve(
                SlackChannelRetrieveParams.builder()
                    .id("slch_01SvpyRQK3nN6eH9uhRA7n1q")
                    .includeInherited(true)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagSlackChannel = betaClaudeTagSlackChannelFuture.get()
        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun update() {
        val slackChannelServiceAsync =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagSlackChannelFuture =
            slackChannelServiceAsync.update(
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

        val betaClaudeTagSlackChannel = betaClaudeTagSlackChannelFuture.get()
        betaClaudeTagSlackChannel.validate()
    }

    @Test
    fun list() {
        val slackChannelServiceAsync =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture =
            slackChannelServiceAsync.list(
                SlackChannelListParams.builder().slackWorkspaceId("slack_workspace_id").build()
            )

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val slackChannelServiceAsync =
            client.beta().organization().claudeTag().slackChannels().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedSlackChannelFuture =
            slackChannelServiceAsync.delete(
                SlackChannelDeleteParams.builder()
                    .id("slch_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagDeletedSlackChannel = betaClaudeTagDeletedSlackChannelFuture.get()
        betaClaudeTagDeletedSlackChannel.validate()
    }
}
