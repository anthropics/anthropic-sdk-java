package com.anthropic.models.beta.sessions.events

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

/**
 * Allows or denies the agent's request to read an MCP skill when that request needs confirmation.
 */
@JsonDeserialize(using = BetaManagedAgentsMcpSkillDecisionParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsMcpSkillDecisionParams.Serializer::class)
class BetaManagedAgentsMcpSkillDecisionParams
private constructor(
    private val allow: BetaManagedAgentsMcpSkillDecisionAllowParams? = null,
    private val deny: BetaManagedAgentsMcpSkillDecisionDenyParams? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            allow != null -> Type.ALLOW
            deny != null -> Type.DENY
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Allows the read. */
    fun allow(): Optional<BetaManagedAgentsMcpSkillDecisionAllowParams> = Optional.ofNullable(allow)

    /** Denies the read. The agent receives an error result instead. */
    fun deny(): Optional<BetaManagedAgentsMcpSkillDecisionDenyParams> = Optional.ofNullable(deny)

    fun isAllow(): Boolean = allow != null

    fun isDeny(): Boolean = deny != null

    /** Allows the read. */
    fun asAllow(): BetaManagedAgentsMcpSkillDecisionAllowParams = allow.getOrThrow("allow")

    /** Denies the read. The agent receives an error result instead. */
    fun asDeny(): BetaManagedAgentsMcpSkillDecisionDenyParams = deny.getOrThrow("deny")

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
     * Optional<String> result = betaManagedAgentsMcpSkillDecisionParams.accept(new BetaManagedAgentsMcpSkillDecisionParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAllow(BetaManagedAgentsMcpSkillDecisionAllowParams allow) {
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
            deny != null -> visitor.visitDeny(deny)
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
    fun validate(): BetaManagedAgentsMcpSkillDecisionParams = apply {
        if (validated) {
            return@apply
        }

        when {
            allow != null -> allow.validate()
            deny != null -> deny.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsMcpSkillDecisionParams: $_json"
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
            deny != null -> deny.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsMcpSkillDecisionParams &&
            allow == other.allow &&
            deny == other.deny
    }

    override fun hashCode(): Int = Objects.hash(allow, deny)

    override fun toString(): String =
        when {
            allow != null -> "BetaManagedAgentsMcpSkillDecisionParams{allow=$allow}"
            deny != null -> "BetaManagedAgentsMcpSkillDecisionParams{deny=$deny}"
            _json != null -> "BetaManagedAgentsMcpSkillDecisionParams{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsMcpSkillDecisionParams")
        }

    companion object {

        /** Allows the read. */
        @JvmStatic
        fun ofAllow(allow: BetaManagedAgentsMcpSkillDecisionAllowParams) =
            BetaManagedAgentsMcpSkillDecisionParams(allow = allow)

        /** Denies the read. The agent receives an error result instead. */
        @JvmStatic
        fun ofDeny(deny: BetaManagedAgentsMcpSkillDecisionDenyParams) =
            BetaManagedAgentsMcpSkillDecisionParams(deny = deny)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsMcpSkillDecisionParams] to a value of type [T].
     */
    interface Visitor<out T> {

        /** Allows the read. */
        fun visitAllow(allow: BetaManagedAgentsMcpSkillDecisionAllowParams): T

        /** Denies the read. The agent receives an error result instead. */
        fun visitDeny(deny: BetaManagedAgentsMcpSkillDecisionDenyParams): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsMcpSkillDecisionParams] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsMcpSkillDecisionParams] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsMcpSkillDecisionParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsMcpSkillDecisionParams>(
            BetaManagedAgentsMcpSkillDecisionParams::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsMcpSkillDecisionParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "allow" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionAllowParams>(),
                        )
                        ?.let { BetaManagedAgentsMcpSkillDecisionParams(allow = it, _json = json) }
                        ?: BetaManagedAgentsMcpSkillDecisionParams(_json = json)
                }
                "deny" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionDenyParams>(),
                        )
                        ?.let { BetaManagedAgentsMcpSkillDecisionParams(deny = it, _json = json) }
                        ?: BetaManagedAgentsMcpSkillDecisionParams(_json = json)
                }
            }

            return BetaManagedAgentsMcpSkillDecisionParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsMcpSkillDecisionParams>(
            BetaManagedAgentsMcpSkillDecisionParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsMcpSkillDecisionParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.allow != null -> generator.writeObject(value.allow)
                value.deny != null -> generator.writeObject(value.deny)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaManagedAgentsMcpSkillDecisionParams")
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

            @JvmField val DENY = Type(JsonField.of("deny"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "allow" -> ALLOW
                    "deny" -> DENY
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
            DENY,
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
            DENY,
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
                DENY -> Value.DENY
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
                DENY -> Known.DENY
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
