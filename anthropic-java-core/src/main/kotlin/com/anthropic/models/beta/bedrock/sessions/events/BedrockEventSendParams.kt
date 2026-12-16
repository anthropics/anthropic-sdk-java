package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSystemMessageEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserCustomToolResultEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserInterruptEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserToolConfirmationEventParams
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Sends events to the session. Unless it holds only `user.interrupt` events, the request tries to
 * start the session's sandbox if none is running. In a session that has an `s3_mount` or
 * `s3_object` resource, the request does not wait for the sandbox: if the sandbox does not start,
 * the request still succeeds. In such a session, `session.error` events report a failed mount or
 * copy, or a `working_directory` that cannot be created, and can report other causes. Messages the
 * session accepted are kept if the sandbox does not start, so do not send them again. In a session
 * with no S3 resource and no S3 skills folder, the request can wait for the sandbox and fail if it
 * does not start.
 */
class BedrockEventSendParams
private constructor(
    private val sessionId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Session ID to send events to. */
    fun sessionId(): Optional<String> = Optional.ofNullable(sessionId)

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Events to send to the `session`, applied in order. Maximum 1000 events.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun events(): List<BetaManagedAgentsBedrockEventParams> = body.events()

    /**
     * Returns the raw JSON value of [events].
     *
     * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _events(): JsonField<List<BetaManagedAgentsBedrockEventParams>> = body._events()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockEventSendParams].
         *
         * The following fields are required:
         * ```java
         * .events()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockEventSendParams]. */
    class Builder internal constructor() {

        private var sessionId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockEventSendParams: BedrockEventSendParams) = apply {
            sessionId = bedrockEventSendParams.sessionId
            betas = bedrockEventSendParams.betas?.toMutableList()
            body = bedrockEventSendParams.body.toBuilder()
            additionalHeaders = bedrockEventSendParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockEventSendParams.additionalQueryParams.toBuilder()
        }

        /** Session ID to send events to. */
        fun sessionId(sessionId: String?) = apply { this.sessionId = sessionId }

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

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

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [events]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Events to send to the `session`, applied in order. Maximum 1000 events. */
        fun events(events: List<BetaManagedAgentsBedrockEventParams>) = apply {
            body.events(events)
        }

        /**
         * Sets [Builder.events] to an arbitrary JSON value.
         *
         * You should usually call [Builder.events] with a well-typed
         * `List<BetaManagedAgentsBedrockEventParams>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun events(events: JsonField<List<BetaManagedAgentsBedrockEventParams>>) = apply {
            body.events(events)
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockEventParams] to [events].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEvent(event: BetaManagedAgentsBedrockEventParams) = apply { body.addEvent(event) }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofUserMessage(userMessage)`.
         */
        fun addEvent(userMessage: BetaManagedAgentsBedrockUserMessageEventParams) = apply {
            body.addEvent(userMessage)
        }

        /**
         * Alias for calling [addEvent] with the following:
         * ```java
         * BetaManagedAgentsBedrockUserMessageEventParams.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessageEvent(content: List<BetaManagedAgentsBedrockUserContentBlock>) = apply {
            body.addUserMessageEvent(content)
        }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofUserInterrupt(userInterrupt)`.
         */
        fun addEvent(userInterrupt: BetaManagedAgentsUserInterruptEventParams) = apply {
            body.addEvent(userInterrupt)
        }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofUserToolConfirmation(userToolConfirmation)`.
         */
        fun addEvent(userToolConfirmation: BetaManagedAgentsUserToolConfirmationEventParams) =
            apply {
                body.addEvent(userToolConfirmation)
            }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofUserCustomToolResult(userCustomToolResult)`.
         */
        fun addEvent(userCustomToolResult: BetaManagedAgentsUserCustomToolResultEventParams) =
            apply {
                body.addEvent(userCustomToolResult)
            }

        /**
         * Alias for calling [addEvent] with the following:
         * ```java
         * BetaManagedAgentsUserCustomToolResultEventParams.builder()
         *     .customToolUseId(customToolUseId)
         *     .build()
         * ```
         */
        fun addUserCustomToolResultEvent(customToolUseId: String) = apply {
            body.addUserCustomToolResultEvent(customToolUseId)
        }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofSystemMessage(systemMessage)`.
         */
        fun addEvent(systemMessage: BetaManagedAgentsSystemMessageEventParams) = apply {
            body.addEvent(systemMessage)
        }

        /**
         * Alias for calling [addEvent] with the following:
         * ```java
         * BetaManagedAgentsSystemMessageEventParams.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addSystemMessageEvent(content: List<BetaManagedAgentsSystemContentBlock>) = apply {
            body.addSystemMessageEvent(content)
        }

        /**
         * Alias for calling [addEvent] with
         * `BetaManagedAgentsBedrockEventParams.ofUserMcpElicitationResponse(userMcpElicitationResponse)`.
         */
        fun addEvent(
            userMcpElicitationResponse:
                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
        ) = apply { body.addEvent(userMcpElicitationResponse) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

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
         * Returns an immutable instance of [BedrockEventSendParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .events()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockEventSendParams =
            BedrockEventSendParams(
                sessionId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sessionId ?: ""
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

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.sessions.events.send",
            route = "/v1/sessions/{session_id}/events",
            attributes = mapOf("anthropic.session.id" to _pathParam(0)),
        )

    /** Request parameters for sending events to a `session` on Amazon Bedrock. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val events: JsonField<List<BetaManagedAgentsBedrockEventParams>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("events")
            @ExcludeMissing
            events: JsonField<List<BetaManagedAgentsBedrockEventParams>> = JsonMissing.of()
        ) : this(events, mutableMapOf())

        /**
         * Events to send to the `session`, applied in order. Maximum 1000 events.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun events(): List<BetaManagedAgentsBedrockEventParams> = events.getRequired("events")

        /**
         * Returns the raw JSON value of [events].
         *
         * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("events")
        @ExcludeMissing
        fun _events(): JsonField<List<BetaManagedAgentsBedrockEventParams>> = events

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .events()
             * ```
             */
            @JvmStatic fun builder() = Builder()

            /**
             * Returns an immutable instance of [Body] with the required [events] set to the given
             * value.
             */
            @JvmStatic
            fun of(events: List<BetaManagedAgentsBedrockEventParams>) =
                builder().events(events).build()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var events: JsonField<MutableList<BetaManagedAgentsBedrockEventParams>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                events = body.events.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Events to send to the `session`, applied in order. Maximum 1000 events. */
            fun events(events: List<BetaManagedAgentsBedrockEventParams>) =
                events(JsonField.of(events))

            /**
             * Sets [Builder.events] to an arbitrary JSON value.
             *
             * You should usually call [Builder.events] with a well-typed
             * `List<BetaManagedAgentsBedrockEventParams>` value instead. This method is primarily
             * for setting the field to an undocumented or not yet supported value.
             */
            fun events(events: JsonField<List<BetaManagedAgentsBedrockEventParams>>) = apply {
                this.events = events.map { it.toMutableList() }
            }

            /**
             * Adds a single [BetaManagedAgentsBedrockEventParams] to [events].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvent(event: BetaManagedAgentsBedrockEventParams) = apply {
                events =
                    (events ?: JsonField.of(mutableListOf())).also {
                        checkKnown("events", it).add(event)
                    }
            }

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofUserMessage(userMessage)`.
             */
            fun addEvent(userMessage: BetaManagedAgentsBedrockUserMessageEventParams) =
                addEvent(BetaManagedAgentsBedrockEventParams.ofUserMessage(userMessage))

            /**
             * Alias for calling [addEvent] with the following:
             * ```java
             * BetaManagedAgentsBedrockUserMessageEventParams.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addUserMessageEvent(content: List<BetaManagedAgentsBedrockUserContentBlock>) =
                addEvent(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .content(content)
                        .build()
                )

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofUserInterrupt(userInterrupt)`.
             */
            fun addEvent(userInterrupt: BetaManagedAgentsUserInterruptEventParams) =
                addEvent(BetaManagedAgentsBedrockEventParams.ofUserInterrupt(userInterrupt))

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofUserToolConfirmation(userToolConfirmation)`.
             */
            fun addEvent(userToolConfirmation: BetaManagedAgentsUserToolConfirmationEventParams) =
                addEvent(
                    BetaManagedAgentsBedrockEventParams.ofUserToolConfirmation(userToolConfirmation)
                )

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofUserCustomToolResult(userCustomToolResult)`.
             */
            fun addEvent(userCustomToolResult: BetaManagedAgentsUserCustomToolResultEventParams) =
                addEvent(
                    BetaManagedAgentsBedrockEventParams.ofUserCustomToolResult(userCustomToolResult)
                )

            /**
             * Alias for calling [addEvent] with the following:
             * ```java
             * BetaManagedAgentsUserCustomToolResultEventParams.builder()
             *     .customToolUseId(customToolUseId)
             *     .build()
             * ```
             */
            fun addUserCustomToolResultEvent(customToolUseId: String) =
                addEvent(
                    BetaManagedAgentsUserCustomToolResultEventParams.builder()
                        .customToolUseId(customToolUseId)
                        .build()
                )

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofSystemMessage(systemMessage)`.
             */
            fun addEvent(systemMessage: BetaManagedAgentsSystemMessageEventParams) =
                addEvent(BetaManagedAgentsBedrockEventParams.ofSystemMessage(systemMessage))

            /**
             * Alias for calling [addEvent] with the following:
             * ```java
             * BetaManagedAgentsSystemMessageEventParams.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addSystemMessageEvent(content: List<BetaManagedAgentsSystemContentBlock>) =
                addEvent(
                    BetaManagedAgentsSystemMessageEventParams.builder().content(content).build()
                )

            /**
             * Alias for calling [addEvent] with
             * `BetaManagedAgentsBedrockEventParams.ofUserMcpElicitationResponse(userMcpElicitationResponse)`.
             */
            fun addEvent(
                userMcpElicitationResponse:
                    BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
            ) =
                addEvent(
                    BetaManagedAgentsBedrockEventParams.ofUserMcpElicitationResponse(
                        userMcpElicitationResponse
                    )
                )

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .events()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("events", events).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            events().forEach { it.validate() }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (events.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                events == other.events &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(events, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{events=$events, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockEventSendParams &&
            sessionId == other.sessionId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sessionId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BedrockEventSendParams{sessionId=$sessionId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
