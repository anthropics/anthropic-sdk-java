package com.anthropic.services.async.beta

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.tunnels.TunnelArchiveParams
import com.anthropic.models.beta.tunnels.TunnelCreateParams
import com.anthropic.models.beta.tunnels.TunnelRetrieveParams
import com.anthropic.models.beta.tunnels.TunnelRevealTokenParams
import com.anthropic.models.beta.tunnels.TunnelRotateTokenParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TunnelServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val betaTunnelFuture =
            tunnelServiceAsync.create(
                TunnelCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .displayName("Internal MCP servers")
                    .build()
            )

        val betaTunnel = betaTunnelFuture.get()
        betaTunnel.validate()
    }

    @Test
    fun retrieve() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val betaTunnelFuture =
            tunnelServiceAsync.retrieve(
                TunnelRetrieveParams.builder()
                    .tunnelId("tunnel_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        val betaTunnel = betaTunnelFuture.get()
        betaTunnel.validate()
    }

    @Test
    fun list() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val pageFuture = tunnelServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun archive() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val betaTunnelFuture =
            tunnelServiceAsync.archive(
                TunnelArchiveParams.builder()
                    .tunnelId("tunnel_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        val betaTunnel = betaTunnelFuture.get()
        betaTunnel.validate()
    }

    @Test
    fun revealToken() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val betaTunnelTokenFuture =
            tunnelServiceAsync.revealToken(
                TunnelRevealTokenParams.builder()
                    .tunnelId("tunnel_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        val betaTunnelToken = betaTunnelTokenFuture.get()
        betaTunnelToken.validate()
    }

    @Test
    fun rotateToken() {
        val tunnelServiceAsync =
            client.beta().tunnels().withOptions { it.putQueryParam("beta", "true") }

        val betaTunnelTokenFuture =
            tunnelServiceAsync.rotateToken(
                TunnelRotateTokenParams.builder()
                    .tunnelId("tunnel_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .reason("reason")
                    .build()
            )

        val betaTunnelToken = betaTunnelTokenFuture.get()
        betaTunnelToken.validate()
    }
}
