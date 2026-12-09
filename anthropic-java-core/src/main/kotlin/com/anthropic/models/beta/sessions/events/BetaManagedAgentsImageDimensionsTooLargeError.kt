package com.anthropic.models.beta.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The agent went on without an image, because its width or height is over the limit. The limit is
 * lower on a model request with many images.
 */
class BetaManagedAgentsImageDimensionsTooLargeError
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val contentIndex: JsonField<Int>,
    private val eventId: JsonField<String>,
    private val message: JsonField<String>,
    private val retryStatus: JsonField<RetryStatus>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("content_index")
        @ExcludeMissing
        contentIndex: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("retry_status")
        @ExcludeMissing
        retryStatus: JsonField<RetryStatus> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(contentIndex, eventId, message, retryStatus, type, mutableMapOf())

    /**
     * The block's zero-based position in that event's `content`. Null when the position is not
     * known.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contentIndex(): Optional<Int> = contentIndex.getOptional("content_index")

    /**
     * The `id` of the event whose `content` holds the block. Null when the event is not known.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eventId(): Optional<String> = eventId.getOptional("event_id")

    /**
     * Human-readable error description.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun message(): String = message.getRequired("message")

    /**
     * What the client should do next. Always `retrying`: the session keeps running without the
     * content block.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun retryStatus(): RetryStatus = retryStatus.getRequired("retry_status")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("image_dimensions_too_large_error")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [contentIndex].
     *
     * Unlike [contentIndex], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_index")
    @ExcludeMissing
    fun _contentIndex(): JsonField<Int> = contentIndex

    /**
     * Returns the raw JSON value of [eventId].
     *
     * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [retryStatus].
     *
     * Unlike [retryStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("retry_status")
    @ExcludeMissing
    fun _retryStatus(): JsonField<RetryStatus> = retryStatus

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
         * Returns a mutable builder for constructing an instance of
         * [BetaManagedAgentsImageDimensionsTooLargeError].
         *
         * The following fields are required:
         * ```java
         * .contentIndex()
         * .eventId()
         * .message()
         * .retryStatus()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsImageDimensionsTooLargeError]. */
    class Builder internal constructor() {

        private var contentIndex: JsonField<Int>? = null
        private var eventId: JsonField<String>? = null
        private var message: JsonField<String>? = null
        private var retryStatus: JsonField<RetryStatus>? = null
        private var type: JsonValue = JsonValue.from("image_dimensions_too_large_error")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsImageDimensionsTooLargeError:
                BetaManagedAgentsImageDimensionsTooLargeError
        ) = apply {
            contentIndex = betaManagedAgentsImageDimensionsTooLargeError.contentIndex
            eventId = betaManagedAgentsImageDimensionsTooLargeError.eventId
            message = betaManagedAgentsImageDimensionsTooLargeError.message
            retryStatus = betaManagedAgentsImageDimensionsTooLargeError.retryStatus
            type = betaManagedAgentsImageDimensionsTooLargeError.type
            additionalProperties =
                betaManagedAgentsImageDimensionsTooLargeError.additionalProperties.toMutableMap()
        }

        /**
         * The block's zero-based position in that event's `content`. Null when the position is not
         * known.
         */
        fun contentIndex(contentIndex: Int?) = contentIndex(JsonField.ofNullable(contentIndex))

        /**
         * Alias for [Builder.contentIndex].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun contentIndex(contentIndex: Int) = contentIndex(contentIndex as Int?)

        /** Alias for calling [Builder.contentIndex] with `contentIndex.orElse(null)`. */
        fun contentIndex(contentIndex: Optional<Int>) = contentIndex(contentIndex.getOrNull())

        /**
         * Sets [Builder.contentIndex] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentIndex] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentIndex(contentIndex: JsonField<Int>) = apply { this.contentIndex = contentIndex }

        /**
         * The `id` of the event whose `content` holds the block. Null when the event is not known.
         */
        fun eventId(eventId: String?) = eventId(JsonField.ofNullable(eventId))

        /** Alias for calling [Builder.eventId] with `eventId.orElse(null)`. */
        fun eventId(eventId: Optional<String>) = eventId(eventId.getOrNull())

        /**
         * Sets [Builder.eventId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

        /** Human-readable error description. */
        fun message(message: String) = message(JsonField.of(message))

        /**
         * Sets [Builder.message] to an arbitrary JSON value.
         *
         * You should usually call [Builder.message] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun message(message: JsonField<String>) = apply { this.message = message }

        /**
         * What the client should do next. Always `retrying`: the session keeps running without the
         * content block.
         */
        fun retryStatus(retryStatus: RetryStatus) = retryStatus(JsonField.of(retryStatus))

        /**
         * Sets [Builder.retryStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.retryStatus] with a well-typed [RetryStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun retryStatus(retryStatus: JsonField<RetryStatus>) = apply {
            this.retryStatus = retryStatus
        }

        /** Alias for calling [retryStatus] with `RetryStatus.ofRetrying(retrying)`. */
        fun retryStatus(retrying: BetaManagedAgentsRetryStatusRetrying) =
            retryStatus(RetryStatus.ofRetrying(retrying))

        /** Alias for calling [retryStatus] with `RetryStatus.ofExhausted(exhausted)`. */
        fun retryStatus(exhausted: BetaManagedAgentsRetryStatusExhausted) =
            retryStatus(RetryStatus.ofExhausted(exhausted))

        /** Alias for calling [retryStatus] with `RetryStatus.ofTerminal(terminal)`. */
        fun retryStatus(terminal: BetaManagedAgentsRetryStatusTerminal) =
            retryStatus(RetryStatus.ofTerminal(terminal))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("image_dimensions_too_large_error")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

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
         * Returns an immutable instance of [BetaManagedAgentsImageDimensionsTooLargeError].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .contentIndex()
         * .eventId()
         * .message()
         * .retryStatus()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsImageDimensionsTooLargeError =
            BetaManagedAgentsImageDimensionsTooLargeError(
                checkRequired("contentIndex", contentIndex),
                checkRequired("eventId", eventId),
                checkRequired("message", message),
                checkRequired("retryStatus", retryStatus),
                type,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): BetaManagedAgentsImageDimensionsTooLargeError = apply {
        if (validated) {
            return@apply
        }

        contentIndex()
        eventId()
        message()
        retryStatus().validate()
        _type().let {
            if (it != JsonValue.from("image_dimensions_too_large_error")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (contentIndex.asKnown().isPresent) 1 else 0) +
            (if (eventId.asKnown().isPresent) 1 else 0) +
            (if (message.asKnown().isPresent) 1 else 0) +
            (retryStatus.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("image_dimensions_too_large_error")) 1 else 0 }

    /**
     * What the client should do next. Always `retrying`: the session keeps running without the
     * content block.
     */
    @JsonDeserialize(using = RetryStatus.Deserializer::class)
    @JsonSerialize(using = RetryStatus.Serializer::class)
    class RetryStatus
    private constructor(
        private val retrying: BetaManagedAgentsRetryStatusRetrying? = null,
        private val exhausted: BetaManagedAgentsRetryStatusExhausted? = null,
        private val terminal: BetaManagedAgentsRetryStatusTerminal? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                retrying != null -> Type.RETRYING
                exhausted != null -> Type.EXHAUSTED
                terminal != null -> Type.TERMINAL
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /**
         * The server is retrying automatically. Client should wait; the same error type may fire
         * again as retrying, then once as exhausted when the retry budget runs out.
         */
        fun retrying(): Optional<BetaManagedAgentsRetryStatusRetrying> =
            Optional.ofNullable(retrying)

        /**
         * This turn is dead and the session returns to idle. Client may send a new prompt. User
         * messages that the agent has not yet read stay queued for a later turn. If the session has
         * `async_tools` enabled, it can stay `running` with no time limit. The client can send a
         * new prompt before it goes idle, which can end open tool calls. It can also go idle with
         * `requires_action` if a tool call still waits on the client.
         */
        fun exhausted(): Optional<BetaManagedAgentsRetryStatusExhausted> =
            Optional.ofNullable(exhausted)

        /** The session encountered a terminal error and will transition to `terminated` state. */
        fun terminal(): Optional<BetaManagedAgentsRetryStatusTerminal> =
            Optional.ofNullable(terminal)

        fun isRetrying(): Boolean = retrying != null

        fun isExhausted(): Boolean = exhausted != null

        fun isTerminal(): Boolean = terminal != null

        /**
         * The server is retrying automatically. Client should wait; the same error type may fire
         * again as retrying, then once as exhausted when the retry budget runs out.
         */
        fun asRetrying(): BetaManagedAgentsRetryStatusRetrying = retrying.getOrThrow("retrying")

        /**
         * This turn is dead and the session returns to idle. Client may send a new prompt. User
         * messages that the agent has not yet read stay queued for a later turn. If the session has
         * `async_tools` enabled, it can stay `running` with no time limit. The client can send a
         * new prompt before it goes idle, which can end open tool calls. It can also go idle with
         * `requires_action` if a tool call still waits on the client.
         */
        fun asExhausted(): BetaManagedAgentsRetryStatusExhausted = exhausted.getOrThrow("exhausted")

        /** The session encountered a terminal error and will transition to `terminated` state. */
        fun asTerminal(): BetaManagedAgentsRetryStatusTerminal = terminal.getOrThrow("terminal")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = retryStatus.accept(new RetryStatus.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitRetrying(BetaManagedAgentsRetryStatusRetrying retrying) {
         *         return Optional.of(retrying.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                retrying != null -> visitor.visitRetrying(retrying)
                exhausted != null -> visitor.visitExhausted(exhausted)
                terminal != null -> visitor.visitTerminal(terminal)
                else -> visitor.unknown(_json)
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
        fun validate(): RetryStatus = apply {
            if (validated) {
                return@apply
            }

            when {
                retrying != null -> retrying.validate()
                exhausted != null -> exhausted.validate()
                terminal != null -> terminal.validate()
                else -> throw AnthropicInvalidDataException("Unknown RetryStatus: $_json")
            }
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
            when {
                retrying != null -> retrying.validity()
                exhausted != null -> exhausted.validity()
                terminal != null -> terminal.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is RetryStatus &&
                retrying == other.retrying &&
                exhausted == other.exhausted &&
                terminal == other.terminal
        }

        override fun hashCode(): Int = Objects.hash(retrying, exhausted, terminal)

        override fun toString(): String =
            when {
                retrying != null -> "RetryStatus{retrying=$retrying}"
                exhausted != null -> "RetryStatus{exhausted=$exhausted}"
                terminal != null -> "RetryStatus{terminal=$terminal}"
                _json != null -> "RetryStatus{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid RetryStatus")
            }

        companion object {

            /**
             * The server is retrying automatically. Client should wait; the same error type may
             * fire again as retrying, then once as exhausted when the retry budget runs out.
             */
            @JvmStatic
            fun ofRetrying(retrying: BetaManagedAgentsRetryStatusRetrying) =
                RetryStatus(retrying = retrying)

            /**
             * This turn is dead and the session returns to idle. Client may send a new prompt. User
             * messages that the agent has not yet read stay queued for a later turn. If the session
             * has `async_tools` enabled, it can stay `running` with no time limit. The client can
             * send a new prompt before it goes idle, which can end open tool calls. It can also go
             * idle with `requires_action` if a tool call still waits on the client.
             */
            @JvmStatic
            fun ofExhausted(exhausted: BetaManagedAgentsRetryStatusExhausted) =
                RetryStatus(exhausted = exhausted)

            /**
             * The session encountered a terminal error and will transition to `terminated` state.
             */
            @JvmStatic
            fun ofTerminal(terminal: BetaManagedAgentsRetryStatusTerminal) =
                RetryStatus(terminal = terminal)
        }

        /**
         * An interface that defines how to map each variant of [RetryStatus] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            /**
             * The server is retrying automatically. Client should wait; the same error type may
             * fire again as retrying, then once as exhausted when the retry budget runs out.
             */
            fun visitRetrying(retrying: BetaManagedAgentsRetryStatusRetrying): T

            /**
             * This turn is dead and the session returns to idle. Client may send a new prompt. User
             * messages that the agent has not yet read stay queued for a later turn. If the session
             * has `async_tools` enabled, it can stay `running` with no time limit. The client can
             * send a new prompt before it goes idle, which can end open tool calls. It can also go
             * idle with `requires_action` if a tool call still waits on the client.
             */
            fun visitExhausted(exhausted: BetaManagedAgentsRetryStatusExhausted): T

            /**
             * The session encountered a terminal error and will transition to `terminated` state.
             */
            fun visitTerminal(terminal: BetaManagedAgentsRetryStatusTerminal): T

            /**
             * Maps an unknown variant of [RetryStatus] to a value of type [T].
             *
             * An instance of [RetryStatus] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown RetryStatus: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<RetryStatus>(RetryStatus::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): RetryStatus {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "retrying" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsRetryStatusRetrying>(),
                            )
                            ?.let { RetryStatus(retrying = it, _json = json) }
                            ?: RetryStatus(_json = json)
                    }
                    "exhausted" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsRetryStatusExhausted>(),
                            )
                            ?.let { RetryStatus(exhausted = it, _json = json) }
                            ?: RetryStatus(_json = json)
                    }
                    "terminal" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsRetryStatusTerminal>(),
                            )
                            ?.let { RetryStatus(terminal = it, _json = json) }
                            ?: RetryStatus(_json = json)
                    }
                }

                return RetryStatus(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<RetryStatus>(RetryStatus::class) {

            override fun serialize(
                value: RetryStatus,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.retrying != null -> generator.writeObject(value.retrying)
                    value.exhausted != null -> generator.writeObject(value.exhausted)
                    value.terminal != null -> generator.writeObject(value.terminal)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid RetryStatus")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val RETRYING = Type(JsonField.of("retrying"))

                @JvmField val EXHAUSTED = Type(JsonField.of("exhausted"))

                @JvmField val TERMINAL = Type(JsonField.of("terminal"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "retrying" -> RETRYING
                        "exhausted" -> EXHAUSTED
                        "terminal" -> TERMINAL
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                RETRYING,
                EXHAUSTED,
                TERMINAL,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                RETRYING,
                EXHAUSTED,
                TERMINAL,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    RETRYING -> Value.RETRYING
                    EXHAUSTED -> Value.EXHAUSTED
                    TERMINAL -> Value.TERMINAL
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    RETRYING -> Known.RETRYING
                    EXHAUSTED -> Known.EXHAUSTED
                    TERMINAL -> Known.TERMINAL
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    AnthropicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsImageDimensionsTooLargeError &&
            contentIndex == other.contentIndex &&
            eventId == other.eventId &&
            message == other.message &&
            retryStatus == other.retryStatus &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(contentIndex, eventId, message, retryStatus, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsImageDimensionsTooLargeError{contentIndex=$contentIndex, eventId=$eventId, message=$message, retryStatus=$retryStatus, type=$type, additionalProperties=$additionalProperties}"
}
