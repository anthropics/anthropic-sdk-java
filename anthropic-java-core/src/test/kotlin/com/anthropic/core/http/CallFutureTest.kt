package com.anthropic.core.http

import com.anthropic.client.AnthropicClientAsync
import com.anthropic.client.AnthropicClientAsyncImpl
import com.anthropic.core.ClientOptions
import com.anthropic.core.opentelemetry.OpenTelemetryOptions
import com.anthropic.models.messages.MessageCreateParams
import com.anthropic.models.messages.Model
import io.opentelemetry.api.trace.TracerProvider
import java.io.IOException
import java.util.Optional
import java.util.concurrent.CompletableFuture
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

internal class CallFutureTest {

    private val tasks = ArrayDeque<Runnable>()
    private val responses = mutableListOf<CompletableFuture<HttpResponse>>()
    private val client: AnthropicClientAsync =
        AnthropicClientAsyncImpl(
            ClientOptions.builder()
                .httpClient(
                    mock {
                        on { executeAsync(any(), any()) } doAnswer
                            {
                                CompletableFuture<HttpResponse>().also { responses += it }
                            }
                    }
                )
                .baseUrl("http://localhost")
                .completionExecutor(tasks::add)
                .sleeper(mock { on { sleepAsync(any()) } doAnswer { CompletableFuture() } })
                .openTelemetry(
                    OpenTelemetryOptions.builder()
                        .tracerProvider(object : TracerProvider by TracerProvider.noop() {})
                        .build()
                )
                .build()
        )

    @Test
    fun cancelOfDerivedFutureAbortsRequest() {
        val future =
            client
                .messages()
                .create(
                    MessageCreateParams.builder()
                        .maxTokens(1024L)
                        .addUserMessage("Hello, world")
                        .model(Model.CLAUDE_OPUS_5_5)
                        .build()
                )
                .thenApply { it }
        runTasks()
        future.cancel(false)
        assertThat(responses.single()).isCancelled()
    }

    @Test
    fun cancelBeforeRequestIsSentSendsNoRequest() {
        client
            .messages()
            .create(
                MessageCreateParams.builder()
                    .maxTokens(1024L)
                    .addUserMessage("Hello, world")
                    .model(Model.CLAUDE_OPUS_5_5)
                    .build()
            )
            .cancel(false)
        runTasks()
        assertThat(responses).isEmpty()
    }

    @Test
    fun closeOfStreamAbortsRequest() {
        val handler = mock<AsyncStreamResponse.Handler<Any?>>()
        val stream =
            client
                .messages()
                .createStreaming(
                    MessageCreateParams.builder()
                        .maxTokens(1024L)
                        .addUserMessage("Hello, world")
                        .model(Model.CLAUDE_OPUS_5_5)
                        .build()
                )
                .subscribe(handler, tasks::add)
        runTasks()
        stream.close()
        assertThat(responses.single()).isCancelled()
        runTasks()
        verify(handler).onComplete(Optional.empty())
    }

    @Test
    fun cancelDuringBackoffEndsCallWithoutRetry() {
        val future =
            client
                .messages()
                .create(
                    MessageCreateParams.builder()
                        .maxTokens(1024L)
                        .addUserMessage("Hello, world")
                        .model(Model.CLAUDE_OPUS_5_5)
                        .build()
                )
        runTasks()
        responses.single().completeExceptionally(IOException())
        runTasks()
        future.thenApply { it }.cancel(false)
        runTasks()
        assertThat(future).isCompletedExceptionally()
        assertThat(responses).hasSize(1)
    }

    @Test
    fun cancelAfterResponseArrivesClosesResponse() {
        val future =
            client
                .messages()
                .create(
                    MessageCreateParams.builder()
                        .maxTokens(1024L)
                        .addUserMessage("Hello, world")
                        .model(Model.CLAUDE_OPUS_5_5)
                        .build()
                )
        runTasks()
        val response = mock<HttpResponse>()
        responses.single().complete(response)
        future.cancel(false)
        verify(response).close()
    }

    private fun runTasks() {
        while (tasks.isNotEmpty()) {
            tasks.removeFirst().run()
        }
    }
}
