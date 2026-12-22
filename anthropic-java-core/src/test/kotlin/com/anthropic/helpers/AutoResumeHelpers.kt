package com.anthropic.helpers

import com.anthropic.client.AnthropicClient
import com.anthropic.client.AnthropicClientImpl
import com.anthropic.core.ClientOptions
import com.anthropic.core.Sleeper
import com.anthropic.core.http.AsyncStreamResponse
import com.anthropic.core.http.HttpClient
import com.anthropic.core.http.Interceptor
import com.anthropic.core.http.StreamResponse
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaContentBlock
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent
import com.anthropic.models.beta.messages.MessageCreateParams
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock

internal val RESUMPTION_BETA = AnthropicBeta.RESUMPTION_2026_10_08.asString()

private val SEARCH =
    node("""{"type": "server_tool_use", "id": "srvtoolu_1", "name": "web_search", "input": {}}""")

internal fun node(json: String): ObjectNode = jsonMapper().readValue(json, ObjectNode::class.java)

internal fun text(value: String): ObjectNode = node("""{"type": "text", "text": "$value"}""")

internal fun container(id: String): ObjectNode =
    node("""{"id": "$id", "expires_at": "2026-01-01T00:00:00Z", "skills": null}""")

internal fun timeout(token: String, vararg blocks: ObjectNode): Reply =
    Reply("server_timeout", blocks.toList().ifEmpty { listOf(text("a")) }, token)

internal fun pause(token: String?): Reply = Reply("pause_turn", listOf(SEARCH), token)

internal fun done(vararg blocks: ObjectNode): Reply =
    Reply("end_turn", blocks.toList().ifEmpty { listOf(text("end")) })

/** [cut] counts characters of the last block, and [replayed] those of the first. */
internal data class Reply(
    val stop: String,
    val blocks: List<ObjectNode>,
    val token: String? = null,
    val cut: Int? = null,
    val replayed: Int = 0,
    val container: ObjectNode? = null,
    val iterations: String = "[]",
) {
    fun body(n: Int, isStreaming: Boolean): String =
        if (isStreaming) toSse(events(n)) else message(n).toString()

    private fun ObjectNode.putStop() = apply {
        put("stop_reason", stop)
        putNull("stop_sequence")
        set<JsonNode>("container", container)
        val details = putObject("stop_details").put("type", stop)
        if (token != null) {
            details.putObject("resumption").put("type", "available").put("token", token)
        } else if (stop == "pause_turn") {
            details.putObject("resumption").put("type", "unavailable")
        }
    }

    private fun message(n: Int): ObjectNode =
        envelope(n).putStop().apply {
            set<JsonNode>(
                "usage",
                node("""{"input_tokens": 10, "output_tokens": 5, "iterations": $iterations}"""),
            )
            withArray("content").addAll(if (cut == null) blocks else blocks.dropLast(1))
            if (cut != null) {
                val block = blocks.last()
                val item = block.deepCopy().without<ObjectNode>("input")
                item.put("type", "incomplete_${block.type()}")
                item.remove("id")?.let { item.replace("tool_use_id", it) }
                withArray("incomplete_content")
                    .add(item.put(block.deltaField(), block.streamed().take(cut)))
            }
        }

    fun events(n: Int): List<ObjectNode> {
        val start = node("""{"type": "message_start"}""")
        start.set<JsonNode>("message", envelope(n))
        val blockEvents =
            blocks.flatMapIndexed { index, block ->
                val isCut = cut != null && index == blocks.lastIndex
                val value = block.streamed().let { if (isCut) it.take(cut!!) else it }
                val split = if (index == 0) replayed else 0
                blockEvents(index, block, value.take(split), value.drop(split), isCut)
            }
        val delta =
            node(
                """{"type": "message_delta", "usage": {"output_tokens": 5, "iterations": $iterations}}"""
            )
        delta.putObject("delta").putStop()
        return listOf(start) + blockEvents + listOf(delta, node("""{"type": "message_stop"}"""))
    }
}

private fun envelope(n: Int): ObjectNode =
    node(
        """{"id": "m$n", "type": "message", "role": "assistant", "model": "m", "content": [], """ +
            """"incomplete_content": [], "stop_reason": null, "stop_sequence": null, """ +
            """"stop_details": null, "usage": {"input_tokens": 10, "output_tokens": 1}}"""
    )

private fun JsonNode.type() = path("type").asText()

private fun ObjectNode.deltaField() = if (has("input")) "partial_json" else type()

private fun ObjectNode.streamed() =
    if (has("input")) get("input").toString() else path(type()).asText()

private fun blockEvents(
    index: Int,
    block: ObjectNode,
    replayed: String,
    fresh: String,
    incomplete: Boolean,
): List<ObjectNode> {
    val field = block.deltaField()
    val start = block.deepCopy()
    if (block.has("input")) start.putObject("input") else if (block.has(field)) start.put(field, "")
    if (block.has("signature")) start.put("signature", "")

    fun event(type: String) = node("""{"type": "$type", "index": $index}""")
    fun delta(type: String, name: String, value: String, isReplayed: Boolean) =
        event("content_block_delta").put("replayed", isReplayed).apply {
            putObject("delta").put("type", type).put(name, value)
        }

    val deltaType = if (block.has("input")) "input_json_delta" else "${field}_delta"
    return buildList {
        add(event("content_block_start").apply { set<JsonNode>("content_block", start) })
        replayed.chunked(4).mapTo(this) { delta(deltaType, field, it, true) }
        fresh.chunked(4).mapTo(this) { delta(deltaType, field, it, false) }
        block.get("signature")?.let {
            add(delta("signature_delta", "signature", it.asText(), false))
        }
        add(event("content_block_stop").put("incomplete", incomplete))
    }
}

internal fun toSse(events: List<ObjectNode>): String =
    events.joinToString("") { "event: ${it.type()}\ndata: $it\n\n" }

internal fun FakeHttpClient.header(name: String): List<String> =
    requests.map { it.headers.values(name).joinToString(",") }

internal fun HttpClient.client(vararg interceptors: Interceptor): AnthropicClient =
    AnthropicClientImpl(
        ClientOptions.builder()
            .httpClient(this)
            .interceptors(interceptors.toList())
            .maxRetries(1)
            .sleeper(
                mock<Sleeper> {
                    on { sleepAsync(any()) } doReturn CompletableFuture.completedFuture(null)
                }
            )
            .build()
    )

internal fun messageParams(
    params: MessageCreateParams.Builder.() -> Unit = {}
): MessageCreateParams =
    MessageCreateParams.builder()
        .model("m")
        .maxTokens(8000)
        .addUserMessage("hi")
        .apply(params)
        .build()

internal fun autoResume(maxResumes: Int = 3): BetaAutoResumeInterceptor =
    BetaAutoResumeInterceptor.builder().maxResumes(maxResumes).build()

internal enum class Caller(val isAsync: Boolean, val isStreaming: Boolean) {
    SYNC(false, false),
    SYNC_STREAM(false, true),
    ASYNC(true, false),
    ASYNC_STREAM(true, true);

    fun call(
        http: FakeHttpClient,
        vararg interceptors: Interceptor = arrayOf(autoResume()),
        events: MutableList<BetaRawMessageStreamEvent> = mutableListOf(),
        params: MessageCreateParams.Builder.() -> Unit = {},
    ): BetaMessage {
        val client = http.client(*interceptors)
        val request = messageParams(params)
        val messages = client.beta().messages()
        val asyncMessages = client.async().beta().messages()
        return when (this) {
            SYNC -> messages.create(request)
            SYNC_STREAM -> messages.createStreaming(request).accumulated(events)
            ASYNC -> asyncMessages.create(request).unwrapped()
            ASYNC_STREAM -> asyncMessages.createStreaming(request).accumulated(events)
        }
    }
}

internal fun StreamResponse<BetaRawMessageStreamEvent>.accumulated(
    events: MutableList<BetaRawMessageStreamEvent> = mutableListOf()
): BetaMessage {
    val accumulator = BetaMessageAccumulator.create()
    use { stream().forEach { events.add(accumulator.accumulate(it)) } }
    return accumulator.message()
}

internal fun AsyncStreamResponse<BetaRawMessageStreamEvent>.accumulated(
    events: MutableList<BetaRawMessageStreamEvent> = mutableListOf()
): BetaMessage {
    val accumulator = BetaMessageAccumulator.create()
    subscribe { events.add(accumulator.accumulate(it)) }.onCompleteFuture().unwrapped()
    return accumulator.message()
}

internal fun <T> CompletableFuture<T>.unwrapped(): T =
    try {
        join()
    } catch (e: CompletionException) {
        throw e.cause ?: e
    }

internal fun dump(blocks: List<BetaContentBlock>): List<JsonNode> =
    blocks.map { jsonMapper().valueToTree(it) }

internal fun tokenOf(message: BetaMessage): String =
    jsonMapper().valueToTree<JsonNode>(message).at("/stop_details/resumption/token").asText()
