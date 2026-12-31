package com.anthropic.helpers

import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.rawSseHandler
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.SseMessage
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicIoException
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode

internal class ResumedStream(
    initialRequest: HttpRequest,
    initialResponse: HttpResponse,
    turn: ResumedTurn,
    resume: () -> HttpResponse,
) : SplicedResponse(initialRequest, initialResponse) {

    private val jsonMapper = jsonMapper()
    private var failedResponse: HttpResponse? = null
    @Volatile private var unread: Iterator<ByteArray>? = read(turn, resume)

    override fun headers() = (failedResponse ?: initialResponse).headers()

    override fun chunks() = generateSequence { unread?.takeIf { it.hasNext() }?.next() }

    override fun close() {
        // The turn can refer to the owner of this stream, which the cleaner would then keep alive.
        unread = null
        super.close()
    }

    private fun read(turn: ResumedTurn, resume: () -> HttpResponse) = iterator {
        var response = initialResponse
        var part = Part(turn, heldStop = null)
        while (startReading(response)) {
            errorHandler(errorBodyHandler(jsonMapper)).handle(response)
            try {
                rawSseHandler(jsonMapper).handle(response).use { events ->
                    for (sse in events) {
                        if (sse.event == "error") failedResponse = response
                        yieldAll(part.feed(sse))
                        if (sse.event == "message_stop") break
                    }
                }
            } catch (e: AnthropicIoException) {
                // As at EOF, deliver events already read before the connection dropped.
                if (!closed.get()) yieldAll(part.ending(null))
                throw e
            }

            val joined = part.message()?.also(turn::join)
            if (joined == null || closed.get() || !turn.startResume(joined, response)) {
                yieldAll(part.ending(joined))
                return@iterator
            }
            part = Part(turn, part.heldStop)
            try {
                response = resume()
            } catch (e: Throwable) {
                if (closed.get()) return@iterator
                throw e
            }
        }
    }

    /** The stop of an incomplete block is held back, because the next response can continue it. */
    private inner class Part(private val turn: ResumedTurn, var heldStop: ByteArray?) {

        private val indexOffset = turn.completeBlocks
        private val accumulator = BetaMessageAccumulator.create()
        private val tail = mutableListOf<SseMessage>()
        private var isFirstBlock = true

        fun feed(sse: SseMessage): List<ByteArray> {
            val json = parseJsonObject(sse.data) ?: return listOf(passthrough(sse))
            val event = jsonMapper.treeToValue(json, BetaRawMessageStreamEvent::class.java)
            accumulator.accumulate(event)
            return when (sse.event) {
                "message_start" ->
                    if (turn.resumed) eventsOfWholeMessage(json.path("message")).flatMap(::feed)
                    else listOf(passthrough(sse))
                "message_delta",
                "message_stop" -> {
                    tail.add(sse)
                    emptyList()
                }
                "content_block_start" -> {
                    val block = event.asContentBlockStart().contentBlock()
                    val continuesBlock = isFirstBlock && heldStop != null && !block.isFallback()
                    isFirstBlock = false
                    if (continuesBlock) emptyList() else release() + emitShifted(json)
                }
                "content_block_delta" ->
                    if (heldStop != null && event.asContentBlockDelta().replayed().orElse(false))
                        emptyList()
                    else listOf(emitShifted(json))
                "content_block_stop" -> {
                    val stop = emitShifted(json)
                    heldStop = stop.takeIf { event.asContentBlockStop().incomplete().orElse(false) }
                    if (heldStop == null) listOf(stop) else emptyList()
                }
                else -> listOf(passthrough(sse))
            }
        }

        private fun eventsOfWholeMessage(message: JsonNode): List<SseMessage> {
            if (!message.hasNonNull("stop_reason")) return emptyList()

            val stop =
                listOf("stop_reason", "stop_sequence", "stop_details").associateWith(message::get)
            return message.path("content").flatMapIndexed { index, block ->
                listOf(
                    sseOf("content_block_start", "index" to index, "content_block" to block),
                    sseOf("content_block_stop", "index" to index, "incomplete" to false),
                )
            } + sseOf("message_delta", "delta" to stop, "usage" to message.get("usage"))
        }

        private fun sseOf(type: String, vararg fields: Pair<String, Any?>): SseMessage =
            SseMessage.builder()
                .jsonMapper(jsonMapper)
                .event(type)
                .data(jsonMapper.writeValueAsString(mapOf("type" to type) + fields))
                .build()

        private fun emitShifted(event: ObjectNode): ByteArray =
            emit(event.put("index", event.path("index").asInt() + indexOffset))

        private fun release(): List<ByteArray> = listOfNotNull(heldStop).also { heldStop = null }

        fun message(): ObjectNode? {
            if (tail.lastOrNull()?.event != "message_stop") return null

            return withDeltaUsage(accumulator.message())
        }

        private fun withDeltaUsage(accumulated: BetaMessage): ObjectNode {
            val message = jsonMapper.valueToTree<ObjectNode>(accumulated)
            val usage = message.get("usage") as? ObjectNode
            tail
                .flatMap { it.json<ObjectNode>().path("usage").fields().asSequence() }
                .filterNot { it.value.isNull }
                .forEach { usage?.set<JsonNode>(it.key, it.value) }
            return message
        }

        fun ending(joined: ObjectNode?): List<ByteArray> {
            val message =
                when {
                    !turn.resumed || tail.isEmpty() -> null
                    joined != null -> joined
                    else ->
                        accumulator
                            .partialMessage()
                            ?.let(::withDeltaUsage)
                            ?.also(turn::joinMetadata)
                }
            return release() +
                tail.map {
                    if (message != null && it.event == "message_delta")
                        emit(joinedDelta(it, message))
                    else passthrough(it)
                }
        }

        private fun joinedDelta(sse: SseMessage, joined: ObjectNode): ObjectNode {
            val event = sse.json<ObjectNode>()
            val delta = event.get("delta") as? ObjectNode
            delta?.set<JsonNode>("container", joined.get("container"))
            return event.set("usage", joined.get("usage"))
        }
    }
}
