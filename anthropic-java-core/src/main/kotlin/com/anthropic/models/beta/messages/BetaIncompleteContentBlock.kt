package com.anthropic.models.beta.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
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

@JsonDeserialize(using = BetaIncompleteContentBlock.Deserializer::class)
@JsonSerialize(using = BetaIncompleteContentBlock.Serializer::class)
class BetaIncompleteContentBlock
private constructor(
    private val incompleteText: BetaIncompleteTextBlock? = null,
    private val incompleteThinking: BetaIncompleteThinkingBlock? = null,
    private val incompleteToolUse: BetaIncompleteToolUseBlock? = null,
    private val incompleteServerToolUse: BetaIncompleteServerToolUseBlock? = null,
    private val incompleteMcpToolUse: BetaIncompleteMcpToolUseBlock? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            incompleteText != null -> Type.INCOMPLETE_TEXT
            incompleteThinking != null -> Type.INCOMPLETE_THINKING
            incompleteToolUse != null -> Type.INCOMPLETE_TOOL_USE
            incompleteServerToolUse != null -> Type.INCOMPLETE_SERVER_TOOL_USE
            incompleteMcpToolUse != null -> Type.INCOMPLETE_MCP_TOOL_USE
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun name(): Optional<String> =
        when {
            incompleteText != null -> Optional.empty()
            incompleteThinking != null -> Optional.empty()
            incompleteToolUse != null -> Optional.of(incompleteToolUse.name())
            incompleteServerToolUse != null -> Optional.of(incompleteServerToolUse.name())
            incompleteMcpToolUse != null -> Optional.of(incompleteMcpToolUse.name())
            else -> _json.getProperty<String>("name").asKnown()
        }

    fun partialJson(): Optional<String> =
        when {
            incompleteText != null -> Optional.empty()
            incompleteThinking != null -> Optional.empty()
            incompleteToolUse != null -> Optional.of(incompleteToolUse.partialJson())
            incompleteServerToolUse != null -> Optional.of(incompleteServerToolUse.partialJson())
            incompleteMcpToolUse != null -> Optional.of(incompleteMcpToolUse.partialJson())
            else -> _json.getProperty<String>("partial_json").asKnown()
        }

    fun toolUseId(): Optional<String> =
        when {
            incompleteText != null -> Optional.empty()
            incompleteThinking != null -> Optional.empty()
            incompleteToolUse != null -> Optional.of(incompleteToolUse.toolUseId())
            incompleteServerToolUse != null -> Optional.of(incompleteServerToolUse.toolUseId())
            incompleteMcpToolUse != null -> Optional.of(incompleteMcpToolUse.toolUseId())
            else -> _json.getProperty<String>("tool_use_id").asKnown()
        }

    fun caller(): Optional<BetaToolUseCaller> =
        when {
            incompleteText != null -> Optional.empty()
            incompleteThinking != null -> Optional.empty()
            incompleteToolUse != null -> incompleteToolUse.caller()
            incompleteServerToolUse != null -> incompleteServerToolUse.caller()
            incompleteMcpToolUse != null -> Optional.empty()
            else -> _json.getProperty<BetaToolUseCaller>("caller").asKnown()
        }

    fun incompleteText(): Optional<BetaIncompleteTextBlock> = Optional.ofNullable(incompleteText)

    fun incompleteThinking(): Optional<BetaIncompleteThinkingBlock> =
        Optional.ofNullable(incompleteThinking)

    fun incompleteToolUse(): Optional<BetaIncompleteToolUseBlock> =
        Optional.ofNullable(incompleteToolUse)

    fun incompleteServerToolUse(): Optional<BetaIncompleteServerToolUseBlock> =
        Optional.ofNullable(incompleteServerToolUse)

    fun incompleteMcpToolUse(): Optional<BetaIncompleteMcpToolUseBlock> =
        Optional.ofNullable(incompleteMcpToolUse)

    fun isIncompleteText(): Boolean = incompleteText != null

    fun isIncompleteThinking(): Boolean = incompleteThinking != null

    fun isIncompleteToolUse(): Boolean = incompleteToolUse != null

    fun isIncompleteServerToolUse(): Boolean = incompleteServerToolUse != null

    fun isIncompleteMcpToolUse(): Boolean = incompleteMcpToolUse != null

    fun asIncompleteText(): BetaIncompleteTextBlock = incompleteText.getOrThrow("incompleteText")

    fun asIncompleteThinking(): BetaIncompleteThinkingBlock =
        incompleteThinking.getOrThrow("incompleteThinking")

    fun asIncompleteToolUse(): BetaIncompleteToolUseBlock =
        incompleteToolUse.getOrThrow("incompleteToolUse")

    fun asIncompleteServerToolUse(): BetaIncompleteServerToolUseBlock =
        incompleteServerToolUse.getOrThrow("incompleteServerToolUse")

    fun asIncompleteMcpToolUse(): BetaIncompleteMcpToolUseBlock =
        incompleteMcpToolUse.getOrThrow("incompleteMcpToolUse")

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
     * Optional<String> result = betaIncompleteContentBlock.accept(new BetaIncompleteContentBlock.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitIncompleteText(BetaIncompleteTextBlock incompleteText) {
     *         return Optional.of(incompleteText.toString());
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
            incompleteText != null -> visitor.visitIncompleteText(incompleteText)
            incompleteThinking != null -> visitor.visitIncompleteThinking(incompleteThinking)
            incompleteToolUse != null -> visitor.visitIncompleteToolUse(incompleteToolUse)
            incompleteServerToolUse != null ->
                visitor.visitIncompleteServerToolUse(incompleteServerToolUse)
            incompleteMcpToolUse != null -> visitor.visitIncompleteMcpToolUse(incompleteMcpToolUse)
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
    fun validate(): BetaIncompleteContentBlock = apply {
        if (validated) {
            return@apply
        }

        when {
            incompleteText != null -> incompleteText.validate()
            incompleteThinking != null -> incompleteThinking.validate()
            incompleteToolUse != null -> incompleteToolUse.validate()
            incompleteServerToolUse != null -> incompleteServerToolUse.validate()
            incompleteMcpToolUse != null -> incompleteMcpToolUse.validate()
            else ->
                throw AnthropicInvalidDataException("Unknown BetaIncompleteContentBlock: $_json")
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
            incompleteText != null -> incompleteText.validity()
            incompleteThinking != null -> incompleteThinking.validity()
            incompleteToolUse != null -> incompleteToolUse.validity()
            incompleteServerToolUse != null -> incompleteServerToolUse.validity()
            incompleteMcpToolUse != null -> incompleteMcpToolUse.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIncompleteContentBlock &&
            incompleteText == other.incompleteText &&
            incompleteThinking == other.incompleteThinking &&
            incompleteToolUse == other.incompleteToolUse &&
            incompleteServerToolUse == other.incompleteServerToolUse &&
            incompleteMcpToolUse == other.incompleteMcpToolUse
    }

    override fun hashCode(): Int =
        Objects.hash(
            incompleteText,
            incompleteThinking,
            incompleteToolUse,
            incompleteServerToolUse,
            incompleteMcpToolUse,
        )

    override fun toString(): String =
        when {
            incompleteText != null -> "BetaIncompleteContentBlock{incompleteText=$incompleteText}"
            incompleteThinking != null ->
                "BetaIncompleteContentBlock{incompleteThinking=$incompleteThinking}"
            incompleteToolUse != null ->
                "BetaIncompleteContentBlock{incompleteToolUse=$incompleteToolUse}"
            incompleteServerToolUse != null ->
                "BetaIncompleteContentBlock{incompleteServerToolUse=$incompleteServerToolUse}"
            incompleteMcpToolUse != null ->
                "BetaIncompleteContentBlock{incompleteMcpToolUse=$incompleteMcpToolUse}"
            _json != null -> "BetaIncompleteContentBlock{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaIncompleteContentBlock")
        }

    companion object {

        @JvmStatic
        fun ofIncompleteText(incompleteText: BetaIncompleteTextBlock) =
            BetaIncompleteContentBlock(incompleteText = incompleteText)

        @JvmStatic
        fun ofIncompleteThinking(incompleteThinking: BetaIncompleteThinkingBlock) =
            BetaIncompleteContentBlock(incompleteThinking = incompleteThinking)

        /**
         * Returns an immutable instance of [BetaIncompleteContentBlock] whose
         * [ofIncompleteThinking] variant is built from the given required [thinking].
         */
        @JvmStatic
        fun ofIncompleteThinking(thinking: String) =
            ofIncompleteThinking(BetaIncompleteThinkingBlock.of(thinking))

        @JvmStatic
        fun ofIncompleteToolUse(incompleteToolUse: BetaIncompleteToolUseBlock) =
            BetaIncompleteContentBlock(incompleteToolUse = incompleteToolUse)

        @JvmStatic
        fun ofIncompleteServerToolUse(incompleteServerToolUse: BetaIncompleteServerToolUseBlock) =
            BetaIncompleteContentBlock(incompleteServerToolUse = incompleteServerToolUse)

        @JvmStatic
        fun ofIncompleteMcpToolUse(incompleteMcpToolUse: BetaIncompleteMcpToolUseBlock) =
            BetaIncompleteContentBlock(incompleteMcpToolUse = incompleteMcpToolUse)
    }

    /**
     * An interface that defines how to map each variant of [BetaIncompleteContentBlock] to a value
     * of type [T].
     */
    interface Visitor<out T> {

        fun visitIncompleteText(incompleteText: BetaIncompleteTextBlock): T

        fun visitIncompleteThinking(incompleteThinking: BetaIncompleteThinkingBlock): T

        fun visitIncompleteToolUse(incompleteToolUse: BetaIncompleteToolUseBlock): T

        fun visitIncompleteServerToolUse(
            incompleteServerToolUse: BetaIncompleteServerToolUseBlock
        ): T

        fun visitIncompleteMcpToolUse(incompleteMcpToolUse: BetaIncompleteMcpToolUseBlock): T

        /**
         * Maps an unknown variant of [BetaIncompleteContentBlock] to a value of type [T].
         *
         * An instance of [BetaIncompleteContentBlock] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaIncompleteContentBlock: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaIncompleteContentBlock>(BetaIncompleteContentBlock::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaIncompleteContentBlock {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "incomplete_text" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaIncompleteTextBlock>())?.let {
                        BetaIncompleteContentBlock(incompleteText = it, _json = json)
                    } ?: BetaIncompleteContentBlock(_json = json)
                }
                "incomplete_thinking" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaIncompleteThinkingBlock>())
                        ?.let { BetaIncompleteContentBlock(incompleteThinking = it, _json = json) }
                        ?: BetaIncompleteContentBlock(_json = json)
                }
                "incomplete_tool_use" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaIncompleteToolUseBlock>())?.let {
                        BetaIncompleteContentBlock(incompleteToolUse = it, _json = json)
                    } ?: BetaIncompleteContentBlock(_json = json)
                }
                "incomplete_server_tool_use" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaIncompleteServerToolUseBlock>())
                        ?.let {
                            BetaIncompleteContentBlock(incompleteServerToolUse = it, _json = json)
                        } ?: BetaIncompleteContentBlock(_json = json)
                }
                "incomplete_mcp_tool_use" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaIncompleteMcpToolUseBlock>())
                        ?.let {
                            BetaIncompleteContentBlock(incompleteMcpToolUse = it, _json = json)
                        } ?: BetaIncompleteContentBlock(_json = json)
                }
            }

            return BetaIncompleteContentBlock(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaIncompleteContentBlock>(BetaIncompleteContentBlock::class) {

        override fun serialize(
            value: BetaIncompleteContentBlock,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.incompleteText != null -> generator.writeObject(value.incompleteText)
                value.incompleteThinking != null -> generator.writeObject(value.incompleteThinking)
                value.incompleteToolUse != null -> generator.writeObject(value.incompleteToolUse)
                value.incompleteServerToolUse != null ->
                    generator.writeObject(value.incompleteServerToolUse)
                value.incompleteMcpToolUse != null ->
                    generator.writeObject(value.incompleteMcpToolUse)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaIncompleteContentBlock")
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

            @JvmField val INCOMPLETE_TEXT = Type(JsonField.of("incomplete_text"))

            @JvmField val INCOMPLETE_THINKING = Type(JsonField.of("incomplete_thinking"))

            @JvmField val INCOMPLETE_TOOL_USE = Type(JsonField.of("incomplete_tool_use"))

            @JvmField
            val INCOMPLETE_SERVER_TOOL_USE = Type(JsonField.of("incomplete_server_tool_use"))

            @JvmField val INCOMPLETE_MCP_TOOL_USE = Type(JsonField.of("incomplete_mcp_tool_use"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "incomplete_text" -> INCOMPLETE_TEXT
                    "incomplete_thinking" -> INCOMPLETE_THINKING
                    "incomplete_tool_use" -> INCOMPLETE_TOOL_USE
                    "incomplete_server_tool_use" -> INCOMPLETE_SERVER_TOOL_USE
                    "incomplete_mcp_tool_use" -> INCOMPLETE_MCP_TOOL_USE
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            INCOMPLETE_TEXT,
            INCOMPLETE_THINKING,
            INCOMPLETE_TOOL_USE,
            INCOMPLETE_SERVER_TOOL_USE,
            INCOMPLETE_MCP_TOOL_USE,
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
            INCOMPLETE_TEXT,
            INCOMPLETE_THINKING,
            INCOMPLETE_TOOL_USE,
            INCOMPLETE_SERVER_TOOL_USE,
            INCOMPLETE_MCP_TOOL_USE,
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
                INCOMPLETE_TEXT -> Value.INCOMPLETE_TEXT
                INCOMPLETE_THINKING -> Value.INCOMPLETE_THINKING
                INCOMPLETE_TOOL_USE -> Value.INCOMPLETE_TOOL_USE
                INCOMPLETE_SERVER_TOOL_USE -> Value.INCOMPLETE_SERVER_TOOL_USE
                INCOMPLETE_MCP_TOOL_USE -> Value.INCOMPLETE_MCP_TOOL_USE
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
                INCOMPLETE_TEXT -> Known.INCOMPLETE_TEXT
                INCOMPLETE_THINKING -> Known.INCOMPLETE_THINKING
                INCOMPLETE_TOOL_USE -> Known.INCOMPLETE_TOOL_USE
                INCOMPLETE_SERVER_TOOL_USE -> Known.INCOMPLETE_SERVER_TOOL_USE
                INCOMPLETE_MCP_TOOL_USE -> Known.INCOMPLETE_MCP_TOOL_USE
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
