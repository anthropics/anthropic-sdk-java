package com.anthropic.helpers

import com.anthropic.core.JsonValue
import com.anthropic.core.http.AsyncStreamResponse
import com.anthropic.core.http.HttpClient
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.Interceptor
import com.anthropic.core.http.withRequestPath
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.AnthropicServiceException
import com.anthropic.helpers.FakeHttpClient.TrackedResponse
import com.anthropic.models.beta.messages.BetaContainerParams
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent
import com.anthropic.models.beta.messages.BetaResumptionDisabled
import com.anthropic.models.beta.messages.BetaStopReason
import com.anthropic.models.beta.messages.BetaThreadCreateParams
import com.anthropic.models.beta.messages.MessageCountTokensParams
import com.anthropic.models.messages.MessageCreateParams as StableMessageCreateParams
import com.fasterxml.jackson.databind.JsonNode
import java.io.IOException
import java.io.InputStream
import java.lang.ref.WeakReference
import java.time.Duration
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.assertTimeoutPreemptively
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.EnumSource
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.timeout as within
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

internal class BetaAutoResumeInterceptorTest {

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `joins text that was cut twice, and gives shouldResume each stop`(caller: Caller) {
        val http =
            FakeHttpClient(
                timeout("T1", LONG)
                    .copy(
                        cut = 6,
                        iterations =
                            """
                            [
                              {"type": "compaction", "model": null},
                              {"type": "message", "model": null},
                              {"type": "message", "model": "refused"},
                              {"type": "fallback_message", "model": "other"}
                            ]
                            """,
                    ),
                Reply("max_tokens", listOf(LONG), "T2", cut = 12, replayed = 6),
                timeout("T3", LONG).copy(replayed = 12, iterations = """[{"type": "message"}]"""),
            )
        val seen = mutableListOf<BetaAutoResumeContext>()
        val events = mutableListOf<BetaRawMessageStreamEvent>()
        val interceptor =
            BetaAutoResumeInterceptor.builder().shouldResume { seen.add(it) && seen.size < 3 }

        val message = caller.call(http, interceptor.build(), events = events)

        assertThat(dump(message.content())).containsExactly(LONG)
        assertThat(tokenOf(message)).isEqualTo("T3")
        assertThat(http.jsonBodies.map { it["resumption"]["token"]?.asText() })
            .containsExactly(null, "T1", "T2")
        assertThat(http.jsonBodies).allMatch { it["messages"].size() == 1 }
        assertThat(seen.map { it.requestId().get() }).containsExactly("r1", "r2", "r3")
        assertThat(seen.map { tokenOf(it.message) }).containsExactly("T1", "T2", "T3")
        assertThat(seen[1].message.usage().outputTokens()).isEqualTo(10)
        val iterations = jsonMapper().valueToTree<JsonNode>(message.usage()).path("iterations")
        assertThat(iterations.map { it.path("model").asText("") })
            .containsExactly("", "refused", "refused", "other", "m", "m")
        assertThat(seen[1].message.incompleteContent().get()).hasSize(1)
        assertThat(seen.map { it.resumesTaken })
            .containsExactly(
                mapOf(BetaStopReason.SERVER_TIMEOUT to 0),
                mapOf(BetaStopReason.SERVER_TIMEOUT to 1, BetaStopReason.MAX_TOKENS to 0),
                mapOf(BetaStopReason.SERVER_TIMEOUT to 1, BetaStopReason.MAX_TOKENS to 1),
            )
        if (caller.isStreaming) {
            assertThat(shownText(events)).isEqualTo("Take three steps.")
            assertThat(blockEvents(events)).containsExactly("start 0", "stop 0")
        }
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `resumes with blocks of an unknown type`(caller: Caller) {
        val blocks =
            arrayOf(
                node("""{"type": "new_block", "signature": "S"}"""),
                node("""{"type": "new_tool_use", "id": "a", "input": {"path": "one"}}"""),
            )
        val http = FakeHttpClient(timeout("T1", *blocks), done())

        val message = caller.call(http)

        assertThat(http.jsonBodies[1]["messages"].last()["content"]).containsExactly(*blocks)
        assertThat(dump(message.content())).startsWith(*blocks)
    }

    @Test
    fun `streams a resume that arrives whole in message_start`() {
        val call = node("""{"type": "tool_use", "id": "a", "name": "read", "input": {"n": 1}}""")
        val whole = Reply("tool_use", listOf(call), container = container("c1"))
        val start =
            node("""{"type": "message_start", "message": ${whole.body(2, isStreaming = false)}}""")
        val http = FakeHttpClient(pause("P"), toSse(listOf(start, whole.events(2).last())))

        val message = Caller.SYNC_STREAM.call(http)

        assertThat(dump(message.content())).isEqualTo(pause("P").blocks + whole.blocks)
        assertThat(message.stopReason()).contains(BetaStopReason.TOOL_USE)
        assertThat(message.container().get().id()).isEqualTo("c1")
        assertThat(message.usage().outputTokens()).isEqualTo(10)
    }

    @ParameterizedTest
    @EnumSource(Caller::class, names = ["SYNC_STREAM", "ASYNC_STREAM"])
    fun `a resumed stream reports input transformations from its hidden start`(caller: Caller) {
        val resumed = resumeWithInputTransformation()
        val events = mutableListOf<BetaRawMessageStreamEvent>()

        val message = caller.call(FakeHttpClient(pause("P"), toSse(resumed)), events = events)

        assertThat(events.count { it.isMessageStart() }).isEqualTo(1)
        assertThat(message.inputTransformations().get().single().asThinkingDropped().path())
            .isEqualTo("messages.1.content.0")
    }

    @Test
    fun `a resumed reply arriving whole reports its context edits`() {
        val whole = done()
        val start =
            node("""{"type":"message_start","message":${whole.body(2, isStreaming = false)}}""")
        start
            .withObject("/message/context_management")
            .putArray("applied_edits")
            .add(
                node(
                    """{"type":"clear_tool_uses_20250919","cleared_tool_uses":2,"cleared_input_tokens":14}"""
                )
            )
        val http = FakeHttpClient(pause("P"), toSse(listOf(start, whole.events(2).last())))

        val message = Caller.SYNC_STREAM.call(http)

        val edit = message.contextManagement().get().appliedEdits().single()
        assertThat(edit.asClearToolUses20250919().clearedToolUses()).isEqualTo(2L)
        assertThat(message.usage().outputTokens()).isEqualTo(10)
    }

    @Test
    fun `a null delta context keeps the context from the resumed start`() {
        val resumed = done().events(2)
        resumed.first().withObject("/message/context_management").putArray("applied_edits")
        resumed.first { it.path("type").asText() == "message_delta" }.putNull("context_management")

        val message = Caller.SYNC_STREAM.call(FakeHttpClient(pause("P"), toSse(resumed)))

        assertThat(message.contextManagement().get().appliedEdits()).isEmpty()
    }

    @Test
    fun `an empty list on the resumed delta replaces the start transformations`() {
        val resumed = resumeWithInputTransformation()
        resumed
            .first { it.path("type").asText() == "message_delta" }
            .putArray("input_transformations")
        resumed.add(
            resumed.size - 2,
            node("""{"type":"message_delta","delta":{},"usage":{"output_tokens":2}}"""),
        )
        val events = mutableListOf<BetaRawMessageStreamEvent>()

        val message =
            Caller.SYNC_STREAM.call(FakeHttpClient(pause("P"), toSse(resumed)), events = events)

        val deltas = events.filter { it.isMessageDelta() }.map { it.asMessageDelta() }
        assertThat(deltas).hasSize(2)
        assertThat(deltas.first().inputTransformations()).isEmpty()
        assertThat(message.inputTransformations().get()).isEmpty()
    }

    private fun resumeWithInputTransformation() =
        done().events(2).toMutableList().apply {
            first()
                .withObject("/message")
                .putArray("input_transformations")
                .add(
                    node(
                        """{"type":"thinking_dropped","path":"messages.1.content.0","reason":"model_binding_mismatch"}"""
                    )
                )
        }

    @Test
    fun `starts a block that replaces an incomplete block of the same response`() {
        val thinking = node("""{"type": "thinking", "thinking": "Let me think."}""")
        val cut = done(thinking).copy(cut = 3).events(1).dropLast(2)
        val http = FakeHttpClient(toSse(cut + done().events(1).drop(1)))

        val message = Caller.SYNC_STREAM.call(http)

        assertThat(dump(message.content())).containsExactly(text("end"))
    }

    @ParameterizedTest
    @CsvSource("tool_result,true", "server_tool_use,false", "mcp_tool_result,false")
    fun `enables resumption unless the messages resend a pause`(type: String, enables: Boolean) {
        val http = FakeHttpClient(done())

        Caller.SYNC.call(http) {
            messages(JsonValue.from(listOf(mapOf("content" to listOf(mapOf("type" to type))))))
        }

        assertThat(http.jsonBodies.single().has("resumption")).isEqualTo(enables)
    }

    @Test
    fun `does not resume when resumption is disabled`() {
        val http = FakeHttpClient(timeout("T1"))

        Caller.SYNC.call(http) { resumption(BetaResumptionDisabled.builder().build()) }

        assertThat(http.jsonBodies.single()["resumption"]["type"].asText()).isEqualTo("disabled")
    }

    @Test
    fun `keeps the other fields of the container and of resumption`() {
        val http = FakeHttpClient(pause("P").copy(container = container("c1")), done())

        Caller.SYNC.call(http) {
            container(BetaContainerParams.builder().skills(listOf()).build())
            resumption(JsonValue.from(mapOf("type" to "enabled", "extra" to "e")))
        }

        assertThat(http.jsonBodies[1]["container"])
            .isEqualTo(node("""{"skills": [], "id": "c1"}"""))
        assertThat(http.jsonBodies[1]["resumption"])
            .isEqualTo(node("""{"type": "enabled", "extra": "e", "token": "P"}"""))
    }

    @Test
    fun `sends its beta and the caller's on one header line`() {
        val http = FakeHttpClient(timeout("T1"), done())

        Caller.SYNC.call(http) { addBeta("other") }

        assertThat(http.requests.flatMap { it.headers.values("anthropic-beta") })
            .containsExactly("other,$RESUMPTION_BETA", "other,$RESUMPTION_BETA")
    }

    @Test
    fun `requires a limit`() {
        assertThrows<IllegalStateException> { BetaAutoResumeInterceptor.builder().build() }
    }

    @Test
    fun `only the last of several interceptors applies`() {
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), done())

        Caller.SYNC.call(http, autoResume(3), autoResume(1))

        assertThat(http.header(STAINLESS_HELPER_HEADER))
            .containsExactly("auto-resume-middleware", "auto-resume-middleware")
    }

    @Test
    fun `leaves a request that sets thread alone`() {
        val http = FakeHttpClient(done())

        Caller.SYNC.call(http) { thread(BetaThreadCreateParams.builder().build()) }

        assertThat(http.jsonBodies.single().has("resumption")).isFalse()
    }

    @Test
    fun `leaves stable messages and countTokens alone`() {
        val http = FakeHttpClient(done(), """{"input_tokens": 1}""")
        val client = http.client(autoResume())

        client
            .messages()
            .create(
                StableMessageCreateParams.builder()
                    .model("m")
                    .maxTokens(8000)
                    .addUserMessage("hi")
                    .build()
            )
        client
            .beta()
            .messages()
            .countTokens(MessageCountTokensParams.builder().model("m").addUserMessage("hi").build())

        assertThat(http.jsonBodies).noneMatch { it.has("resumption") }
        assertThat(http.header("anthropic-beta")).noneMatch { RESUMPTION_BETA in it }
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `each resume has the retries of the client`(caller: Caller) {
        val http =
            FakeHttpClient(
                timeout("T1"),
                Failure(AnthropicIoException("x")),
                timeout("T2"),
                529 to "{}",
                529 to "{}",
            )

        assertThrows<AnthropicServiceException> { caller.call(http) }

        assertThat(http.header("X-Stainless-Retry-Count")).containsExactly("0", "0", "1", "0", "1")
    }

    @Test
    fun `retries a body that fails while it is read`() {
        val dropped =
            Streaming(
                object : InputStream() {
                    override fun read(): Int = throw IOException("Connection reset")
                }
            )
        val http = FakeHttpClient(dropped, done(), dropped, timeout("T1"), dropped, done())

        Caller.SYNC.call(http) { resumption(BetaResumptionDisabled.builder().build()) }
        val message = Caller.SYNC.call(http)

        assertThat(dump(message.content())).containsExactly(text("a"), text("end"))
        assertThat(http.header("X-Stainless-Retry-Count"))
            .containsExactly("0", "1", "0", "1", "0", "1")
    }

    @Test
    fun `an error event names the request that it came from`() {
        val http = FakeHttpClient(timeout("T1"), toSse(listOf(node("""{"type": "error"}"""))))
        val rerouting =
            Interceptor.syncOnly { client, request, options ->
                client.execute(request, options).withRequestPath("/other")
            }

        val error =
            assertThrows<AnthropicServiceException> {
                Caller.SYNC_STREAM.call(http, autoResume(), rerouting)
            }

        assertThat(error.headers().values("request-id")).containsExactly("r2")
        assertThat(error).hasMessageContaining("path: /other")
    }

    @Test
    fun `ignores a failure after message_stop`() {
        val error = listOf(node("""{"type": "error"}"""))
        val http =
            FakeHttpClient(toSse(timeout("T1").events(1) + error), toSse(done().events(2) + error))

        val message = Caller.SYNC_STREAM.call(http)

        assertThat(dump(message.content())).containsExactly(text("a"), text("end"))
    }

    @Test
    fun `closing the stream closes the response being read`() {
        val http = FakeHttpClient(timeout("T1"), done())

        http.client(autoResume()).beta().messages().createStreaming(messageParams()).use { stream ->
            stream.stream().anyMatch { "end" in it.toString() && it.isContentBlockDelta() }
        }

        assertThat(http.issued).hasSize(2).allMatch { it.closed.get() }
    }

    @Test
    fun `closing the async stream aborts the resume in flight`() {
        val first = TrackedResponse(toSse(timeout("T1").events(1)))
        val resume = CompletableFuture<HttpResponse>()
        val httpClient = mock<HttpClient>()
        whenever(httpClient.executeAsync(any(), any()))
            .thenReturn(CompletableFuture.completedFuture(first), resume)
        val client = httpClient.client(autoResume()).async()

        val stream = client.beta().messages().createStreaming(messageParams())
        val completion = CompletableFuture<Optional<Throwable>>()
        stream.subscribe(
            object : AsyncStreamResponse.Handler<BetaRawMessageStreamEvent> {
                override fun onNext(value: BetaRawMessageStreamEvent) {}

                override fun onComplete(error: Optional<Throwable>) {
                    completion.complete(error)
                }
            }
        )
        verify(httpClient, within(60_000).times(2)).executeAsync(any(), any())
        stream.close()

        assertThat(completion.get(60, TimeUnit.SECONDS)).isEmpty
        assertThat(resume).isCancelled
    }

    @Test
    fun `closing the async stream does not wait for a resume that an interceptor holds`() {
        val http = FakeHttpClient(timeout("T1"))
        val resuming = CompletableFuture<Unit>()
        val holding =
            Interceptor.asyncOnly { client, request, options ->
                if (http.requests.isEmpty()) client.executeAsync(request, options)
                else CompletableFuture<HttpResponse>().also { resuming.complete(Unit) }
            }
        val messages = http.client(autoResume(), holding).async().beta().messages()
        val stream = messages.createStreaming(messageParams()).subscribe {}
        resuming.get(60, TimeUnit.SECONDS)

        assertTimeoutPreemptively(Duration.ofSeconds(60)) { stream.close() }
    }

    @Test
    @Timeout(60)
    fun `a closed stream is collected when shouldResume refers to it`() {
        fun closedStream(): WeakReference<*> {
            val streams = mutableListOf<AutoCloseable>()
            val interceptor = BetaAutoResumeInterceptor.builder().shouldResume { streams.any() }
            val messages = FakeHttpClient(done()).client(interceptor.build()).beta().messages()
            messages.createStreaming(messageParams()).also(streams::add).accumulated()
            return WeakReference(streams.single())
        }

        val stream = closedStream()

        while (stream.get() != null) {
            System.gc()
            Thread.sleep(100)
        }
    }

    @Test
    fun `closes the response when shouldResume throws`() {
        val http = FakeHttpClient(timeout("T1"))
        val interceptor = BetaAutoResumeInterceptor.builder().shouldResume { error("x") }.build()

        assertThrows<IllegalStateException> { Caller.SYNC.call(http, interceptor) }

        assertThat(http.issued.single().closed.get()).isTrue()
    }

    private companion object {
        val LONG = text("Take three steps.")

        fun blockEvents(events: List<BetaRawMessageStreamEvent>): List<String> =
            events.mapNotNull { event ->
                event.contentBlockStart().getOrNull()?.let { "start ${it.index()}" }
                    ?: event.contentBlockStop().getOrNull()?.let { "stop ${it.index()}" }
            }

        fun shownText(events: List<BetaRawMessageStreamEvent>): String =
            events
                .mapNotNull { it.contentBlockDelta().getOrNull()?.delta()?.text()?.getOrNull() }
                .joinToString("") { it.text() }
    }
}
