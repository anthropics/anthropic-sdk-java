package com.anthropic.models.beta.bedrock.sessions.threads.events

import com.anthropic.core.Params
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockDeltaType
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Streams the thread's events. The result of a built-in tool call can be a `user.tool_result` event
 * or an `agent.tool_result` event, so handle both.
 */
class BedrockEventStreamParams
private constructor(
    private val sessionId: String,
    private val threadId: String?,
    private val eventDeltas: List<BetaManagedAgentsBedrockDeltaType>?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Unique identifier of the session the thread belongs to. */
    fun sessionId(): String = sessionId

    /** Thread ID to stream events from. */
    fun threadId(): Optional<String> = Optional.ofNullable(threadId)

    /**
     * When set, this connection also receives streaming deltas (`event_start`, `event_delta`) while
     * an event is being produced, before the event itself arrives. Deltas are best-effort; when the
     * final event is produced it carries the complete content. A model request that ends early (an
     * error or interrupt) produces no final event — its terminal `span.model_request_end` closes
     * the preview. Accepts one or more event types to preview and may be repeated: `agent.message`
     * streams `content_delta` fragments; `agent.thinking` is start-only — a signal that the agent
     * has begun extended thinking, concluded by the `agent.thinking` event itself. Only previews of
     * the requested event types are sent.
     */
    fun eventDeltas(): Optional<List<BetaManagedAgentsBedrockDeltaType>> =
        Optional.ofNullable(eventDeltas)

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockEventStreamParams].
         *
         * The following fields are required:
         * ```java
         * .sessionId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockEventStreamParams]. */
    class Builder internal constructor() {

        private var sessionId: String? = null
        private var threadId: String? = null
        private var eventDeltas: MutableList<BetaManagedAgentsBedrockDeltaType>? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockEventStreamParams: BedrockEventStreamParams) = apply {
            sessionId = bedrockEventStreamParams.sessionId
            threadId = bedrockEventStreamParams.threadId
            eventDeltas = bedrockEventStreamParams.eventDeltas?.toMutableList()
            betas = bedrockEventStreamParams.betas?.toMutableList()
            additionalHeaders = bedrockEventStreamParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockEventStreamParams.additionalQueryParams.toBuilder()
        }

        /** Unique identifier of the session the thread belongs to. */
        fun sessionId(sessionId: String) = apply { this.sessionId = sessionId }

        /** Thread ID to stream events from. */
        fun threadId(threadId: String?) = apply { this.threadId = threadId }

        /** Alias for calling [Builder.threadId] with `threadId.orElse(null)`. */
        fun threadId(threadId: Optional<String>) = threadId(threadId.getOrNull())

        /**
         * When set, this connection also receives streaming deltas (`event_start`, `event_delta`)
         * while an event is being produced, before the event itself arrives. Deltas are
         * best-effort; when the final event is produced it carries the complete content. A model
         * request that ends early (an error or interrupt) produces no final event — its terminal
         * `span.model_request_end` closes the preview. Accepts one or more event types to preview
         * and may be repeated: `agent.message` streams `content_delta` fragments; `agent.thinking`
         * is start-only — a signal that the agent has begun extended thinking, concluded by the
         * `agent.thinking` event itself. Only previews of the requested event types are sent.
         */
        fun eventDeltas(eventDeltas: List<BetaManagedAgentsBedrockDeltaType>?) = apply {
            this.eventDeltas = eventDeltas?.toMutableList()
        }

        /** Alias for calling [Builder.eventDeltas] with `eventDeltas.orElse(null)`. */
        fun eventDeltas(eventDeltas: Optional<List<BetaManagedAgentsBedrockDeltaType>>) =
            eventDeltas(eventDeltas.getOrNull())

        /**
         * Adds a single [BetaManagedAgentsBedrockDeltaType] to [eventDeltas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEventDelta(eventDelta: BetaManagedAgentsBedrockDeltaType) = apply {
            eventDeltas = (eventDeltas ?: mutableListOf()).apply { add(eventDelta) }
        }

        /**
         * This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header.
         */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [BedrockEventStreamParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sessionId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockEventStreamParams =
            BedrockEventStreamParams(
                checkRequired("sessionId", sessionId),
                threadId,
                eventDeltas?.toImmutable(),
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sessionId
            1 -> threadId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("managed-agents-2026-04-01") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                eventDeltas?.forEach { put("event_deltas[]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.sessions.threads.events.stream",
            route = "/v1/sessions/{session_id}/threads/{thread_id}/stream",
            attributes =
                mapOf(
                    "anthropic.session.id" to _pathParam(0),
                    "anthropic.session.thread.id" to _pathParam(1),
                ),
            queryParams = listOf("event_deltas"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockEventStreamParams &&
            sessionId == other.sessionId &&
            threadId == other.threadId &&
            eventDeltas == other.eventDeltas &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            sessionId,
            threadId,
            eventDeltas,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "BedrockEventStreamParams{sessionId=$sessionId, threadId=$threadId, eventDeltas=$eventDeltas, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
