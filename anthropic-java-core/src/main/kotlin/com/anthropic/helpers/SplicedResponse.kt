package com.anthropic.helpers

import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.SseMessage
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaCacheCreation
import com.anthropic.models.beta.messages.BetaMessageIterationUsage
import com.anthropic.models.messages.Model
import com.fasterxml.jackson.databind.node.ObjectNode
import java.io.ByteArrayInputStream
import java.io.InputStream
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference
import kotlin.math.min

/**
 * A streamed response whose body lazily continues [initialResponse] with the streams of later
 * requests. They share the cancellation of [initialRequest], so a close aborts an async one.
 */
internal abstract class SplicedResponse(
    private val initialRequest: HttpRequest,
    protected val initialResponse: HttpResponse,
) : HttpResponse {

    protected val closed = AtomicBoolean()
    /** Seeded with [initialResponse] so a close before the first read still releases it. */
    private val currentResponse = AtomicReference<HttpResponse?>(initialResponse)
    private val body by lazy { ChunkedInputStream(chunks().iterator()) }

    protected abstract fun chunks(): Sequence<ByteArray>

    /** Returns `false`, with [response] closed, if this response was closed in the meantime. */
    protected fun startReading(response: HttpResponse): Boolean {
        currentResponse.set(response)
        if (closed.get()) {
            finishReading()
            return false
        }
        return true
    }

    protected fun finishReading() {
        currentResponse.getAndSet(null)?.close()
    }

    override fun statusCode(): Int = initialResponse.statusCode()

    override fun headers() = initialResponse.headers()

    override fun body(): InputStream = body

    override fun close() {
        closed.set(true)
        finishReading()
        initialRequest.cancellation.complete(null)
    }

    /** An [InputStream] over a lazily produced sequence of byte chunks. */
    private inner class ChunkedInputStream(private val chunks: Iterator<ByteArray>) :
        InputStream() {

        private var current = ByteArray(0)
        private var position = 0

        override fun read(): Int {
            val buffer = ByteArray(1)
            return if (read(buffer, 0, 1) == -1) -1 else buffer[0].toInt() and 0xFF
        }

        override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
            if (length == 0) {
                return 0
            }
            while (position >= current.size) {
                if (closed.get() || !chunks.hasNext()) {
                    return -1
                }
                current = chunks.next()
                position = 0
            }
            val count = min(length, current.size - position)
            System.arraycopy(current, position, buffer, offset, count)
            position += count
            return count
        }

        override fun close() = this@SplicedResponse.close()
    }
}

/** Returns this response with [json] as its body. */
@JvmSynthetic
internal fun HttpResponse.withJsonBody(json: ObjectNode): HttpResponse {
    val response = this
    val body = jsonMapper().writeValueAsBytes(json)
    // Any Content-Length the upstream response carried is now wrong.
    val headers = response.headers().toBuilder().remove("Content-Length").build()
    return object : HttpResponse {
        override fun statusCode(): Int = response.statusCode()

        override fun headers() = headers

        override fun body(): InputStream = ByteArrayInputStream(body)

        override fun close() = response.close()
    }
}

/**
 * Returns a copy of this request with [betas] appended to its `anthropic-beta` header (skipping
 * values already present) and [helper] appended to its helper telemetry.
 */
@JvmSynthetic
internal fun HttpRequest.withInterceptorHeaders(
    betas: List<AnthropicBeta>,
    helper: StainlessHelperHeaderValue,
): HttpRequest {
    val builder = toBuilder()
    val allBetas =
        headers.values("anthropic-beta").flatMapTo(mutableSetOf()) { value ->
            value.split(",").map { it.trim() }
        }
    if (allBetas.addAll(betas.map { it.asString() })) {
        // Vertex reads only one `anthropic-beta` line.
        builder.replaceHeaders("anthropic-beta", allBetas.joinToString(","))
    }
    return builder
        .replaceHeaders(STAINLESS_HELPER_HEADER, mergedStainlessHelperValue(headers, helper))
        .build()
}

/** Serializes an event payload to its SSE wire form. */
@JvmSynthetic
internal fun emit(event: String, payload: Any): ByteArray =
    "event: $event\ndata: ${jsonMapper().writeValueAsString(payload)}\n\n".toByteArray()

/** Serializes a wire event payload to its SSE wire form (its `type` is the event name). */
@JvmSynthetic
internal fun emit(event: ObjectNode): ByteArray = emit(event.path("type").asText(), event)

/**
 * Forwards a decoded event in its original wire bytes, preserving SSE fields the decoder doesn't
 * model (`id:`, `retry:`, comment lines).
 */
@JvmSynthetic
internal fun passthrough(sse: SseMessage): ByteArray =
    (sse.rawLines.joinToString("\n") + "\n\n").toByteArray()

@JvmSynthetic
internal fun parseJsonObject(data: String): ObjectNode? =
    try {
        jsonMapper().readTree(data) as? ObjectNode
    } catch (e: Exception) {
        null
    }

/** Builds the `usage.iterations` entry of one request from its raw usage. */
@JvmSynthetic
internal fun toMessageIterationUsage(model: String, usage: ObjectNode?): ObjectNode =
    jsonMapper()
        .valueToTree(
            BetaMessageIterationUsage.builder()
                .model(Model.of(model))
                .inputTokens(usage.longField("input_tokens"))
                .outputTokens(usage.longField("output_tokens"))
                .cacheReadInputTokens(usage.longField("cache_read_input_tokens"))
                .cacheCreationInputTokens(usage.longField("cache_creation_input_tokens"))
                .cacheCreation(usage.cacheCreation())
                .build()
        )

private fun ObjectNode?.longField(name: String): Long =
    this?.get(name)?.takeIf { it.isNumber }?.asLong() ?: 0L

private fun ObjectNode?.cacheCreation(): BetaCacheCreation? =
    this?.get("cache_creation")
        ?.takeIf { it.isObject }
        ?.let { jsonMapper().treeToValue(it, BetaCacheCreation::class.java) }
