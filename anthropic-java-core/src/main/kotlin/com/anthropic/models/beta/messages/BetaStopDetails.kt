package com.anthropic.models.beta.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

@JsonDeserialize(using = BetaStopDetails.Deserializer::class)
@JsonSerialize(using = BetaStopDetails.Serializer::class)
class BetaStopDetails
private constructor(
    private val refusal: BetaRefusalStopDetails? = null,
    private val pauseTurn: BetaPauseStopDetails? = null,
    private val maxTokens: BetaMaxTokensStopDetails? = null,
    private val serverTimeout: BetaServerTimeoutStopDetails? = null,
    private val endTurn: BetaEndTurnStopDetails? = null,
    private val toolUse: BetaToolUseStopDetails? = null,
    private val stopSequence: BetaStopSequenceStopDetails? = null,
    private val compaction: BetaCompactionStopDetails? = null,
    private val modelContextWindowExceeded: BetaModelContextWindowExceededStopDetails? = null,
    private val schemaEnforcementFailed: BetaSchemaEnforcementFailedStopDetails? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            refusal != null -> Type.REFUSAL
            pauseTurn != null -> Type.PAUSE_TURN
            maxTokens != null -> Type.MAX_TOKENS
            serverTimeout != null -> Type.SERVER_TIMEOUT
            endTurn != null -> Type.END_TURN
            toolUse != null -> Type.TOOL_USE
            stopSequence != null -> Type.STOP_SEQUENCE
            compaction != null -> Type.COMPACTION
            modelContextWindowExceeded != null -> Type.MODEL_CONTEXT_WINDOW_EXCEEDED
            schemaEnforcementFailed != null -> Type.SCHEMA_ENFORCEMENT_FAILED
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Structured information about a refusal. */
    fun refusal(): Optional<BetaRefusalStopDetails> = Optional.ofNullable(refusal)

    /**
     * The server paused the turn. The caller continues it by sending the request again with the
     * response's content at the end of `messages` in an `assistant` message. That request also
     * sends the token, or disables `resumption`.
     */
    fun pauseTurn(): Optional<BetaPauseStopDetails> = Optional.ofNullable(pauseTurn)

    /** The response reached `max_tokens`. */
    fun maxTokens(): Optional<BetaMaxTokensStopDetails> = Optional.ofNullable(maxTokens)

    /** The response reached the server timeout. */
    fun serverTimeout(): Optional<BetaServerTimeoutStopDetails> = Optional.ofNullable(serverTimeout)

    /** The model reached a natural stopping point. */
    fun endTurn(): Optional<BetaEndTurnStopDetails> = Optional.ofNullable(endTurn)

    /** The model called one or more tools. */
    fun toolUse(): Optional<BetaToolUseStopDetails> = Optional.ofNullable(toolUse)

    /** The model wrote a stop sequence. */
    fun stopSequence(): Optional<BetaStopSequenceStopDetails> = Optional.ofNullable(stopSequence)

    /** The server compacted the conversation. */
    fun compaction(): Optional<BetaCompactionStopDetails> = Optional.ofNullable(compaction)

    /** The turn filled the model's context window. */
    fun modelContextWindowExceeded(): Optional<BetaModelContextWindowExceededStopDetails> =
        Optional.ofNullable(modelContextWindowExceeded)

    /** The model's output didn't match your schema. */
    fun schemaEnforcementFailed(): Optional<BetaSchemaEnforcementFailedStopDetails> =
        Optional.ofNullable(schemaEnforcementFailed)

    fun isRefusal(): Boolean = refusal != null

    fun isPauseTurn(): Boolean = pauseTurn != null

    fun isMaxTokens(): Boolean = maxTokens != null

    fun isServerTimeout(): Boolean = serverTimeout != null

    fun isEndTurn(): Boolean = endTurn != null

    fun isToolUse(): Boolean = toolUse != null

    fun isStopSequence(): Boolean = stopSequence != null

    fun isCompaction(): Boolean = compaction != null

    fun isModelContextWindowExceeded(): Boolean = modelContextWindowExceeded != null

    fun isSchemaEnforcementFailed(): Boolean = schemaEnforcementFailed != null

    /** Structured information about a refusal. */
    fun asRefusal(): BetaRefusalStopDetails = refusal.getOrThrow("refusal")

    /**
     * The server paused the turn. The caller continues it by sending the request again with the
     * response's content at the end of `messages` in an `assistant` message. That request also
     * sends the token, or disables `resumption`.
     */
    fun asPauseTurn(): BetaPauseStopDetails = pauseTurn.getOrThrow("pauseTurn")

    /** The response reached `max_tokens`. */
    fun asMaxTokens(): BetaMaxTokensStopDetails = maxTokens.getOrThrow("maxTokens")

    /** The response reached the server timeout. */
    fun asServerTimeout(): BetaServerTimeoutStopDetails = serverTimeout.getOrThrow("serverTimeout")

    /** The model reached a natural stopping point. */
    fun asEndTurn(): BetaEndTurnStopDetails = endTurn.getOrThrow("endTurn")

    /** The model called one or more tools. */
    fun asToolUse(): BetaToolUseStopDetails = toolUse.getOrThrow("toolUse")

    /** The model wrote a stop sequence. */
    fun asStopSequence(): BetaStopSequenceStopDetails = stopSequence.getOrThrow("stopSequence")

    /** The server compacted the conversation. */
    fun asCompaction(): BetaCompactionStopDetails = compaction.getOrThrow("compaction")

    /** The turn filled the model's context window. */
    fun asModelContextWindowExceeded(): BetaModelContextWindowExceededStopDetails =
        modelContextWindowExceeded.getOrThrow("modelContextWindowExceeded")

    /** The model's output didn't match your schema. */
    fun asSchemaEnforcementFailed(): BetaSchemaEnforcementFailedStopDetails =
        schemaEnforcementFailed.getOrThrow("schemaEnforcementFailed")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaStopDetails.accept(new BetaStopDetails.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitRefusal(BetaRefusalStopDetails refusal) {
     *         return Optional.of(refusal.toString());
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
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            refusal != null -> visitor.visitRefusal(refusal)
            pauseTurn != null -> visitor.visitPauseTurn(pauseTurn)
            maxTokens != null -> visitor.visitMaxTokens(maxTokens)
            serverTimeout != null -> visitor.visitServerTimeout(serverTimeout)
            endTurn != null -> visitor.visitEndTurn(endTurn)
            toolUse != null -> visitor.visitToolUse(toolUse)
            stopSequence != null -> visitor.visitStopSequence(stopSequence)
            compaction != null -> visitor.visitCompaction(compaction)
            modelContextWindowExceeded != null ->
                visitor.visitModelContextWindowExceeded(modelContextWindowExceeded)
            schemaEnforcementFailed != null ->
                visitor.visitSchemaEnforcementFailed(schemaEnforcementFailed)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaStopDetails = apply {
        if (validated) {
            return@apply
        }

        when {
            refusal != null -> refusal.validate()
            pauseTurn != null -> pauseTurn.validate()
            maxTokens != null -> maxTokens.validate()
            serverTimeout != null -> serverTimeout.validate()
            endTurn != null -> endTurn.validate()
            toolUse != null -> toolUse.validate()
            stopSequence != null -> stopSequence.validate()
            compaction != null -> compaction.validate()
            modelContextWindowExceeded != null -> modelContextWindowExceeded.validate()
            schemaEnforcementFailed != null -> schemaEnforcementFailed.validate()
            else -> throw AnthropicInvalidDataException("Unknown BetaStopDetails: $_json")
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
        when {
            refusal != null -> refusal.validity()
            pauseTurn != null -> pauseTurn.validity()
            maxTokens != null -> maxTokens.validity()
            serverTimeout != null -> serverTimeout.validity()
            endTurn != null -> endTurn.validity()
            toolUse != null -> toolUse.validity()
            stopSequence != null -> stopSequence.validity()
            compaction != null -> compaction.validity()
            modelContextWindowExceeded != null -> modelContextWindowExceeded.validity()
            schemaEnforcementFailed != null -> schemaEnforcementFailed.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaStopDetails &&
            refusal == other.refusal &&
            pauseTurn == other.pauseTurn &&
            maxTokens == other.maxTokens &&
            serverTimeout == other.serverTimeout &&
            endTurn == other.endTurn &&
            toolUse == other.toolUse &&
            stopSequence == other.stopSequence &&
            compaction == other.compaction &&
            modelContextWindowExceeded == other.modelContextWindowExceeded &&
            schemaEnforcementFailed == other.schemaEnforcementFailed
    }

    override fun hashCode(): Int =
        Objects.hash(
            refusal,
            pauseTurn,
            maxTokens,
            serverTimeout,
            endTurn,
            toolUse,
            stopSequence,
            compaction,
            modelContextWindowExceeded,
            schemaEnforcementFailed,
        )

    override fun toString(): String =
        when {
            refusal != null -> "BetaStopDetails{refusal=$refusal}"
            pauseTurn != null -> "BetaStopDetails{pauseTurn=$pauseTurn}"
            maxTokens != null -> "BetaStopDetails{maxTokens=$maxTokens}"
            serverTimeout != null -> "BetaStopDetails{serverTimeout=$serverTimeout}"
            endTurn != null -> "BetaStopDetails{endTurn=$endTurn}"
            toolUse != null -> "BetaStopDetails{toolUse=$toolUse}"
            stopSequence != null -> "BetaStopDetails{stopSequence=$stopSequence}"
            compaction != null -> "BetaStopDetails{compaction=$compaction}"
            modelContextWindowExceeded != null ->
                "BetaStopDetails{modelContextWindowExceeded=$modelContextWindowExceeded}"
            schemaEnforcementFailed != null ->
                "BetaStopDetails{schemaEnforcementFailed=$schemaEnforcementFailed}"
            _json != null -> "BetaStopDetails{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaStopDetails")
        }

    companion object {

        /** Structured information about a refusal. */
        @JvmStatic
        fun ofRefusal(refusal: BetaRefusalStopDetails) = BetaStopDetails(refusal = refusal)

        /**
         * The server paused the turn. The caller continues it by sending the request again with the
         * response's content at the end of `messages` in an `assistant` message. That request also
         * sends the token, or disables `resumption`.
         */
        @JvmStatic
        fun ofPauseTurn(pauseTurn: BetaPauseStopDetails) = BetaStopDetails(pauseTurn = pauseTurn)

        /**
         * Returns an immutable instance of [BetaStopDetails] whose [ofPauseTurn] variant is built
         * from the given required [resumption].
         */
        @JvmStatic
        fun ofPauseTurn(resumption: BetaStopDetailsResumption) =
            ofPauseTurn(BetaPauseStopDetails.of(resumption))

        /**
         * Alias for calling [ofPauseTurn] with `BetaStopDetailsResumption.ofAvailable(available)`.
         */
        @JvmStatic
        fun ofPauseTurn(available: BetaResumptionAvailable) =
            ofPauseTurn(BetaStopDetailsResumption.ofAvailable(available))

        /**
         * Alias for calling [ofPauseTurn] with
         * `BetaStopDetailsResumption.ofUnavailable(unavailable)`.
         */
        @JvmStatic
        fun ofPauseTurn(unavailable: BetaResumptionUnavailable) =
            ofPauseTurn(BetaStopDetailsResumption.ofUnavailable(unavailable))

        /** The response reached `max_tokens`. */
        @JvmStatic
        fun ofMaxTokens(maxTokens: BetaMaxTokensStopDetails) =
            BetaStopDetails(maxTokens = maxTokens)

        /**
         * Returns an immutable instance of [BetaStopDetails] whose [ofMaxTokens] variant is built
         * from the given required [resumption].
         */
        @JvmStatic
        fun ofMaxTokens(resumption: BetaStopDetailsResumption) =
            ofMaxTokens(BetaMaxTokensStopDetails.of(resumption))

        /**
         * Alias for calling [ofMaxTokens] with `BetaStopDetailsResumption.ofAvailable(available)`.
         */
        @JvmStatic
        fun ofMaxTokens(available: BetaResumptionAvailable) =
            ofMaxTokens(BetaStopDetailsResumption.ofAvailable(available))

        /**
         * Alias for calling [ofMaxTokens] with
         * `BetaStopDetailsResumption.ofUnavailable(unavailable)`.
         */
        @JvmStatic
        fun ofMaxTokens(unavailable: BetaResumptionUnavailable) =
            ofMaxTokens(BetaStopDetailsResumption.ofUnavailable(unavailable))

        /** The response reached the server timeout. */
        @JvmStatic
        fun ofServerTimeout(serverTimeout: BetaServerTimeoutStopDetails) =
            BetaStopDetails(serverTimeout = serverTimeout)

        /**
         * Returns an immutable instance of [BetaStopDetails] whose [ofServerTimeout] variant is
         * built from the given required [resumption].
         */
        @JvmStatic
        fun ofServerTimeout(resumption: BetaStopDetailsResumption) =
            ofServerTimeout(BetaServerTimeoutStopDetails.of(resumption))

        /**
         * Alias for calling [ofServerTimeout] with
         * `BetaStopDetailsResumption.ofAvailable(available)`.
         */
        @JvmStatic
        fun ofServerTimeout(available: BetaResumptionAvailable) =
            ofServerTimeout(BetaStopDetailsResumption.ofAvailable(available))

        /**
         * Alias for calling [ofServerTimeout] with
         * `BetaStopDetailsResumption.ofUnavailable(unavailable)`.
         */
        @JvmStatic
        fun ofServerTimeout(unavailable: BetaResumptionUnavailable) =
            ofServerTimeout(BetaStopDetailsResumption.ofUnavailable(unavailable))

        /** The model reached a natural stopping point. */
        @JvmStatic
        fun ofEndTurn(endTurn: BetaEndTurnStopDetails) = BetaStopDetails(endTurn = endTurn)

        /** The model called one or more tools. */
        @JvmStatic
        fun ofToolUse(toolUse: BetaToolUseStopDetails) = BetaStopDetails(toolUse = toolUse)

        /** The model wrote a stop sequence. */
        @JvmStatic
        fun ofStopSequence(stopSequence: BetaStopSequenceStopDetails) =
            BetaStopDetails(stopSequence = stopSequence)

        /** The server compacted the conversation. */
        @JvmStatic
        fun ofCompaction(compaction: BetaCompactionStopDetails) =
            BetaStopDetails(compaction = compaction)

        /** The turn filled the model's context window. */
        @JvmStatic
        fun ofModelContextWindowExceeded(
            modelContextWindowExceeded: BetaModelContextWindowExceededStopDetails
        ) = BetaStopDetails(modelContextWindowExceeded = modelContextWindowExceeded)

        /** The model's output didn't match your schema. */
        @JvmStatic
        fun ofSchemaEnforcementFailed(
            schemaEnforcementFailed: BetaSchemaEnforcementFailedStopDetails
        ) = BetaStopDetails(schemaEnforcementFailed = schemaEnforcementFailed)
    }

    /**
     * An interface that defines how to map each variant of [BetaStopDetails] to a value of type
     * [T].
     */
    interface Visitor<out T> {

        /** Structured information about a refusal. */
        fun visitRefusal(refusal: BetaRefusalStopDetails): T

        /**
         * The server paused the turn. The caller continues it by sending the request again with the
         * response's content at the end of `messages` in an `assistant` message. That request also
         * sends the token, or disables `resumption`.
         */
        fun visitPauseTurn(pauseTurn: BetaPauseStopDetails): T

        /** The response reached `max_tokens`. */
        fun visitMaxTokens(maxTokens: BetaMaxTokensStopDetails): T

        /** The response reached the server timeout. */
        fun visitServerTimeout(serverTimeout: BetaServerTimeoutStopDetails): T

        /** The model reached a natural stopping point. */
        fun visitEndTurn(endTurn: BetaEndTurnStopDetails): T

        /** The model called one or more tools. */
        fun visitToolUse(toolUse: BetaToolUseStopDetails): T

        /** The model wrote a stop sequence. */
        fun visitStopSequence(stopSequence: BetaStopSequenceStopDetails): T

        /** The server compacted the conversation. */
        fun visitCompaction(compaction: BetaCompactionStopDetails): T

        /** The turn filled the model's context window. */
        fun visitModelContextWindowExceeded(
            modelContextWindowExceeded: BetaModelContextWindowExceededStopDetails
        ): T

        /** The model's output didn't match your schema. */
        fun visitSchemaEnforcementFailed(
            schemaEnforcementFailed: BetaSchemaEnforcementFailedStopDetails
        ): T

        /**
         * Maps an unknown variant of [BetaStopDetails] to a value of type [T].
         *
         * An instance of [BetaStopDetails] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaStopDetails: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<BetaStopDetails>(BetaStopDetails::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaStopDetails {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "refusal" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaRefusalStopDetails>())?.let {
                        BetaStopDetails(refusal = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "pause_turn" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaPauseStopDetails>())?.let {
                        BetaStopDetails(pauseTurn = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "max_tokens" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaMaxTokensStopDetails>())?.let {
                        BetaStopDetails(maxTokens = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "server_timeout" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaServerTimeoutStopDetails>())
                        ?.let { BetaStopDetails(serverTimeout = it, _json = json) }
                        ?: BetaStopDetails(_json = json)
                }
                "end_turn" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaEndTurnStopDetails>())?.let {
                        BetaStopDetails(endTurn = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "tool_use" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaToolUseStopDetails>())?.let {
                        BetaStopDetails(toolUse = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "stop_sequence" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaStopSequenceStopDetails>())
                        ?.let { BetaStopDetails(stopSequence = it, _json = json) }
                        ?: BetaStopDetails(_json = json)
                }
                "compaction" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaCompactionStopDetails>())?.let {
                        BetaStopDetails(compaction = it, _json = json)
                    } ?: BetaStopDetails(_json = json)
                }
                "model_context_window_exceeded" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaModelContextWindowExceededStopDetails>(),
                        )
                        ?.let { BetaStopDetails(modelContextWindowExceeded = it, _json = json) }
                        ?: BetaStopDetails(_json = json)
                }
                "schema_enforcement_failed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaSchemaEnforcementFailedStopDetails>(),
                        )
                        ?.let { BetaStopDetails(schemaEnforcementFailed = it, _json = json) }
                        ?: BetaStopDetails(_json = json)
                }
            }

            return BetaStopDetails(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<BetaStopDetails>(BetaStopDetails::class) {

        override fun serialize(
            value: BetaStopDetails,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.refusal != null -> generator.writeObject(value.refusal)
                value.pauseTurn != null -> generator.writeObject(value.pauseTurn)
                value.maxTokens != null -> generator.writeObject(value.maxTokens)
                value.serverTimeout != null -> generator.writeObject(value.serverTimeout)
                value.endTurn != null -> generator.writeObject(value.endTurn)
                value.toolUse != null -> generator.writeObject(value.toolUse)
                value.stopSequence != null -> generator.writeObject(value.stopSequence)
                value.compaction != null -> generator.writeObject(value.compaction)
                value.modelContextWindowExceeded != null ->
                    generator.writeObject(value.modelContextWindowExceeded)
                value.schemaEnforcementFailed != null ->
                    generator.writeObject(value.schemaEnforcementFailed)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaStopDetails")
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val REFUSAL = Type(JsonField.of("refusal"))

            @JvmField val PAUSE_TURN = Type(JsonField.of("pause_turn"))

            @JvmField val MAX_TOKENS = Type(JsonField.of("max_tokens"))

            @JvmField val SERVER_TIMEOUT = Type(JsonField.of("server_timeout"))

            @JvmField val END_TURN = Type(JsonField.of("end_turn"))

            @JvmField val TOOL_USE = Type(JsonField.of("tool_use"))

            @JvmField val STOP_SEQUENCE = Type(JsonField.of("stop_sequence"))

            @JvmField val COMPACTION = Type(JsonField.of("compaction"))

            @JvmField
            val MODEL_CONTEXT_WINDOW_EXCEEDED = Type(JsonField.of("model_context_window_exceeded"))

            @JvmField
            val SCHEMA_ENFORCEMENT_FAILED = Type(JsonField.of("schema_enforcement_failed"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "refusal" -> REFUSAL
                    "pause_turn" -> PAUSE_TURN
                    "max_tokens" -> MAX_TOKENS
                    "server_timeout" -> SERVER_TIMEOUT
                    "end_turn" -> END_TURN
                    "tool_use" -> TOOL_USE
                    "stop_sequence" -> STOP_SEQUENCE
                    "compaction" -> COMPACTION
                    "model_context_window_exceeded" -> MODEL_CONTEXT_WINDOW_EXCEEDED
                    "schema_enforcement_failed" -> SCHEMA_ENFORCEMENT_FAILED
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            REFUSAL,
            PAUSE_TURN,
            MAX_TOKENS,
            SERVER_TIMEOUT,
            END_TURN,
            TOOL_USE,
            STOP_SEQUENCE,
            COMPACTION,
            MODEL_CONTEXT_WINDOW_EXCEEDED,
            SCHEMA_ENFORCEMENT_FAILED,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REFUSAL,
            PAUSE_TURN,
            MAX_TOKENS,
            SERVER_TIMEOUT,
            END_TURN,
            TOOL_USE,
            STOP_SEQUENCE,
            COMPACTION,
            MODEL_CONTEXT_WINDOW_EXCEEDED,
            SCHEMA_ENFORCEMENT_FAILED,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                REFUSAL -> Value.REFUSAL
                PAUSE_TURN -> Value.PAUSE_TURN
                MAX_TOKENS -> Value.MAX_TOKENS
                SERVER_TIMEOUT -> Value.SERVER_TIMEOUT
                END_TURN -> Value.END_TURN
                TOOL_USE -> Value.TOOL_USE
                STOP_SEQUENCE -> Value.STOP_SEQUENCE
                COMPACTION -> Value.COMPACTION
                MODEL_CONTEXT_WINDOW_EXCEEDED -> Value.MODEL_CONTEXT_WINDOW_EXCEEDED
                SCHEMA_ENFORCEMENT_FAILED -> Value.SCHEMA_ENFORCEMENT_FAILED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                REFUSAL -> Known.REFUSAL
                PAUSE_TURN -> Known.PAUSE_TURN
                MAX_TOKENS -> Known.MAX_TOKENS
                SERVER_TIMEOUT -> Known.SERVER_TIMEOUT
                END_TURN -> Known.END_TURN
                TOOL_USE -> Known.TOOL_USE
                STOP_SEQUENCE -> Known.STOP_SEQUENCE
                COMPACTION -> Known.COMPACTION
                MODEL_CONTEXT_WINDOW_EXCEEDED -> Known.MODEL_CONTEXT_WINDOW_EXCEEDED
                SCHEMA_ENFORCEMENT_FAILED -> Known.SCHEMA_ENFORCEMENT_FAILED
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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
