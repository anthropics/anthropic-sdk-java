@file:JvmName("SseHandler")

package com.anthropic.core.handlers

import com.anthropic.core.JsonMissing
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.SseMessage
import com.anthropic.core.http.StreamResponse
import com.anthropic.core.http.map
import com.anthropic.core.http.requestPath
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.SseException
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef

private const val DEFAULT_MAX_SSE_EVENT_CHARS = 16 * 1024 * 1024

@JvmSynthetic
internal fun sseHandler(jsonMapper: JsonMapper): Handler<StreamResponse<SseMessage>> =
    sseHandler(jsonMapper, DEFAULT_MAX_SSE_EVENT_CHARS)

@JvmSynthetic
internal fun sseHandler(
    jsonMapper: JsonMapper,
    maxEventChars: Int,
): Handler<StreamResponse<SseMessage>> = streamHandler { response, lines ->
    val state = SseState(jsonMapper, maxEventChars = maxEventChars)
    for (line in lines) {
        val message = state.decode(line) ?: continue

        when (message.event) {
            "ping",
            null -> continue
            "error" -> {
                throw SseException.builder()
                    .statusCode(response.statusCode())
                    .headers(response.headers())
                    .body(
                        try {
                            jsonMapper.readValue(message.data, jacksonTypeRef())
                        } catch (e: Exception) {
                            JsonMissing.of()
                        }
                    )
                    .path(response.requestPath())
                    .build()
            }
            else -> {
                if (message.data.isEmpty()) {
                    continue
                }

                yield(message)
            }
        }
    }
}

/**
 * Like [sseHandler], but yields every decoded [SseMessage] — no event-name filtering, no `ping`
 * dropping, no `error` throwing — with each message's original wire lines retained
 * ([SseMessage.rawLines]). For consumers that fully replace a stream's body and must forward events
 * they don't model verbatim, like an interceptor splicing streams.
 */
@JvmSynthetic
internal fun rawSseHandler(jsonMapper: JsonMapper): Handler<StreamResponse<SseMessage>> =
    rawSseHandler(jsonMapper, DEFAULT_MAX_SSE_EVENT_CHARS)

@JvmSynthetic
internal fun rawSseHandler(
    jsonMapper: JsonMapper,
    maxEventChars: Int,
): Handler<StreamResponse<SseMessage>> = streamHandler { _, lines ->
    val state = SseState(jsonMapper, collectRawLines = true, maxEventChars = maxEventChars)
    for (line in lines) {
        state.decode(line)?.let { yield(it) }
    }
    // A stream ending without a trailing blank line still flushes its final message.
    state.decode("")?.let { yield(it) }
}

private class SseState(
    val jsonMapper: JsonMapper,
    /** Only [rawSseHandler] reads [SseMessage.rawLines]; skip the per-event copies otherwise. */
    val collectRawLines: Boolean = false,
    val maxEventChars: Int = DEFAULT_MAX_SSE_EVENT_CHARS,
    var event: String? = null,
    val data: MutableList<String> = mutableListOf(),
    var lastId: String? = null,
    var retry: Int? = null,
    val rawLines: MutableList<String> = mutableListOf(),
) {
    private var bufferedChars: Int = 0

    // https://html.spec.whatwg.org/multipage/server-sent-events.html#event-stream-interpretation
    fun decode(line: String): SseMessage? {
        if (line.isEmpty()) {
            return flush()
        }

        if (collectRawLines) {
            recordBufferedChars(line.length + 1)
            rawLines.add(line)
        }

        if (line.startsWith(':')) {
            return null
        }

        val fieldName: String
        var value: String

        val colonIndex = line.indexOf(':')
        if (colonIndex == -1) {
            fieldName = line
            value = ""
        } else {
            fieldName = line.substring(0, colonIndex)
            value = line.substring(colonIndex + 1)
        }

        if (value.startsWith(' ')) {
            value = value.substring(1)
        }

        when (fieldName) {
            "event" -> {
                if (!collectRawLines) {
                    recordBufferedChars(value.length)
                }
                event = value
            }
            "data" -> {
                if (!collectRawLines) {
                    recordBufferedChars(value.length + 1)
                }
                data.add(value)
            }
            "id" -> {
                if (!value.contains('\u0000')) {
                    lastId = value
                }
            }
            "retry" -> value.toIntOrNull()?.let { retry = it }
        }

        return null
    }

    private fun recordBufferedChars(added: Int) {
        bufferedChars += added
        if (bufferedChars > maxEventChars) {
            throw AnthropicIoException(
                "SSE event exceeded maximum buffered size of $maxEventChars characters"
            )
        }
    }

    private fun flush(): SseMessage? {
        if (isEmpty()) {
            // Keep any raw lines (e.g. a comment-only block): they attach to the next message.
            return null
        }

        val message =
            SseMessage.builder()
                .jsonMapper(jsonMapper)
                .event(event)
                .data(data.joinToString("\n"))
                .id(lastId)
                .retry(retry)
                .rawLines(rawLines.toList())
                .build()

        // NOTE: Per the SSE spec, do not reset lastId.
        event = null
        data.clear()
        retry = null
        rawLines.clear()
        bufferedChars = 0

        return message
    }

    private fun isEmpty(): Boolean =
        event.isNullOrEmpty() && data.isEmpty() && lastId.isNullOrEmpty() && retry == null
}

@JvmSynthetic
internal inline fun <reified T> Handler<StreamResponse<SseMessage>>.mapJson():
    Handler<StreamResponse<T>> =
    object : Handler<StreamResponse<T>> {
        override fun handle(response: HttpResponse): StreamResponse<T> =
            this@mapJson.handle(response).map { it.json<T>() }
    }
