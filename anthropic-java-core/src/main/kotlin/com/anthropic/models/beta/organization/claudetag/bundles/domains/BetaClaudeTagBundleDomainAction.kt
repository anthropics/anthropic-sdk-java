package com.anthropic.models.beta.organization.claudetag.bundles.domains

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

/** What happens to the requests. More types can be added. */
@JsonDeserialize(using = BetaClaudeTagBundleDomainAction.Deserializer::class)
@JsonSerialize(using = BetaClaudeTagBundleDomainAction.Serializer::class)
class BetaClaudeTagBundleDomainAction
private constructor(
    private val allow: BetaClaudeTagBundleDomainAllow? = null,
    private val block: BetaClaudeTagBundleDomainBlock? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            allow != null -> Type.ALLOW
            block != null -> Type.BLOCK
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Let the requests through. */
    fun allow(): Optional<BetaClaudeTagBundleDomainAllow> = Optional.ofNullable(allow)

    /** Refuse the requests. */
    fun block(): Optional<BetaClaudeTagBundleDomainBlock> = Optional.ofNullable(block)

    fun isAllow(): Boolean = allow != null

    fun isBlock(): Boolean = block != null

    /** Let the requests through. */
    fun asAllow(): BetaClaudeTagBundleDomainAllow = allow.getOrThrow("allow")

    /** Refuse the requests. */
    fun asBlock(): BetaClaudeTagBundleDomainBlock = block.getOrThrow("block")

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
     * Optional<String> result = betaClaudeTagBundleDomainAction.accept(new BetaClaudeTagBundleDomainAction.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAllow(BetaClaudeTagBundleDomainAllow allow) {
     *         return Optional.of(allow.toString());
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
            allow != null -> visitor.visitAllow(allow)
            block != null -> visitor.visitBlock(block)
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
    fun validate(): BetaClaudeTagBundleDomainAction = apply {
        if (validated) {
            return@apply
        }

        when {
            allow != null -> allow.validate()
            block != null -> block.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaClaudeTagBundleDomainAction: $_json"
                )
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
            allow != null -> allow.validity()
            block != null -> block.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleDomainAction &&
            allow == other.allow &&
            block == other.block
    }

    override fun hashCode(): Int = Objects.hash(allow, block)

    override fun toString(): String =
        when {
            allow != null -> "BetaClaudeTagBundleDomainAction{allow=$allow}"
            block != null -> "BetaClaudeTagBundleDomainAction{block=$block}"
            _json != null -> "BetaClaudeTagBundleDomainAction{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaClaudeTagBundleDomainAction")
        }

    companion object {

        /** Let the requests through. */
        @JvmStatic
        fun ofAllow(allow: BetaClaudeTagBundleDomainAllow) =
            BetaClaudeTagBundleDomainAction(allow = allow)

        /** Refuse the requests. */
        @JvmStatic
        fun ofBlock(block: BetaClaudeTagBundleDomainBlock) =
            BetaClaudeTagBundleDomainAction(block = block)
    }

    /**
     * An interface that defines how to map each variant of [BetaClaudeTagBundleDomainAction] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** Let the requests through. */
        fun visitAllow(allow: BetaClaudeTagBundleDomainAllow): T

        /** Refuse the requests. */
        fun visitBlock(block: BetaClaudeTagBundleDomainBlock): T

        /**
         * Maps an unknown variant of [BetaClaudeTagBundleDomainAction] to a value of type [T].
         *
         * An instance of [BetaClaudeTagBundleDomainAction] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaClaudeTagBundleDomainAction: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaClaudeTagBundleDomainAction>(BetaClaudeTagBundleDomainAction::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaClaudeTagBundleDomainAction {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "allow" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaClaudeTagBundleDomainAllow>())
                        ?.let { BetaClaudeTagBundleDomainAction(allow = it, _json = json) }
                        ?: BetaClaudeTagBundleDomainAction(_json = json)
                }
                "block" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaClaudeTagBundleDomainBlock>())
                        ?.let { BetaClaudeTagBundleDomainAction(block = it, _json = json) }
                        ?: BetaClaudeTagBundleDomainAction(_json = json)
                }
            }

            return BetaClaudeTagBundleDomainAction(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaClaudeTagBundleDomainAction>(BetaClaudeTagBundleDomainAction::class) {

        override fun serialize(
            value: BetaClaudeTagBundleDomainAction,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.allow != null -> generator.writeObject(value.allow)
                value.block != null -> generator.writeObject(value.block)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaClaudeTagBundleDomainAction")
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

            @JvmField val ALLOW = Type(JsonField.of("allow"))

            @JvmField val BLOCK = Type(JsonField.of("block"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "allow" -> ALLOW
                    "block" -> BLOCK
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            ALLOW,
            BLOCK,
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
            ALLOW,
            BLOCK,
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
                ALLOW -> Value.ALLOW
                BLOCK -> Value.BLOCK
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
                ALLOW -> Known.ALLOW
                BLOCK -> Known.BLOCK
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
