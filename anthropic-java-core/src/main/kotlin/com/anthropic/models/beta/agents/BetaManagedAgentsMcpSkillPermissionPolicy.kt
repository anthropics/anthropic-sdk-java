package com.anthropic.models.beta.agents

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

/** Permission policy for reading a skill from an MCP server. */
@JsonDeserialize(using = BetaManagedAgentsMcpSkillPermissionPolicy.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsMcpSkillPermissionPolicy.Serializer::class)
class BetaManagedAgentsMcpSkillPermissionPolicy
private constructor(
    private val alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy? = null,
    private val askOnce: BetaManagedAgentsAskOncePolicy? = null,
    private val auto: BetaManagedAgentsAutoPolicy? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            alwaysAllow != null -> Type.ALWAYS_ALLOW
            askOnce != null -> Type.ASK_ONCE
            auto != null -> Type.AUTO
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Tool calls are automatically approved without user confirmation. */
    fun alwaysAllow(): Optional<BetaManagedAgentsAlwaysAllowPolicy> =
        Optional.ofNullable(alwaysAllow)

    /** The agent asks for confirmation once for each version of a skill in a session. */
    fun askOnce(): Optional<BetaManagedAgentsAskOncePolicy> = Optional.ofNullable(askOnce)

    /**
     * The server decides each tool call individually: it judges, from the tool, its input, and the
     * session content so far, whether the call is safe to execute or high-risk, and evaluates it to
     * allow when judged safe and to deny when judged high-risk. A call the server cannot reach a
     * judgement on evaluates to ask, or for some causes to deny, for example when the organization
     * is out of credits or has reached a spend limit.
     */
    fun auto(): Optional<BetaManagedAgentsAutoPolicy> = Optional.ofNullable(auto)

    fun isAlwaysAllow(): Boolean = alwaysAllow != null

    fun isAskOnce(): Boolean = askOnce != null

    fun isAuto(): Boolean = auto != null

    /** Tool calls are automatically approved without user confirmation. */
    fun asAlwaysAllow(): BetaManagedAgentsAlwaysAllowPolicy = alwaysAllow.getOrThrow("alwaysAllow")

    /** The agent asks for confirmation once for each version of a skill in a session. */
    fun asAskOnce(): BetaManagedAgentsAskOncePolicy = askOnce.getOrThrow("askOnce")

    /**
     * The server decides each tool call individually: it judges, from the tool, its input, and the
     * session content so far, whether the call is safe to execute or high-risk, and evaluates it to
     * allow when judged safe and to deny when judged high-risk. A call the server cannot reach a
     * judgement on evaluates to ask, or for some causes to deny, for example when the organization
     * is out of credits or has reached a spend limit.
     */
    fun asAuto(): BetaManagedAgentsAutoPolicy = auto.getOrThrow("auto")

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
     * Optional<String> result = betaManagedAgentsMcpSkillPermissionPolicy.accept(new BetaManagedAgentsMcpSkillPermissionPolicy.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAlwaysAllow(BetaManagedAgentsAlwaysAllowPolicy alwaysAllow) {
     *         return Optional.of(alwaysAllow.toString());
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
            alwaysAllow != null -> visitor.visitAlwaysAllow(alwaysAllow)
            askOnce != null -> visitor.visitAskOnce(askOnce)
            auto != null -> visitor.visitAuto(auto)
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
    fun validate(): BetaManagedAgentsMcpSkillPermissionPolicy = apply {
        if (validated) {
            return@apply
        }

        when {
            alwaysAllow != null -> alwaysAllow.validate()
            askOnce != null -> askOnce.validate()
            auto != null -> auto.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsMcpSkillPermissionPolicy: $_json"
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
            alwaysAllow != null -> alwaysAllow.validity()
            askOnce != null -> askOnce.validity()
            auto != null -> auto.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsMcpSkillPermissionPolicy &&
            alwaysAllow == other.alwaysAllow &&
            askOnce == other.askOnce &&
            auto == other.auto
    }

    override fun hashCode(): Int = Objects.hash(alwaysAllow, askOnce, auto)

    override fun toString(): String =
        when {
            alwaysAllow != null ->
                "BetaManagedAgentsMcpSkillPermissionPolicy{alwaysAllow=$alwaysAllow}"
            askOnce != null -> "BetaManagedAgentsMcpSkillPermissionPolicy{askOnce=$askOnce}"
            auto != null -> "BetaManagedAgentsMcpSkillPermissionPolicy{auto=$auto}"
            _json != null -> "BetaManagedAgentsMcpSkillPermissionPolicy{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsMcpSkillPermissionPolicy")
        }

    companion object {

        /** Tool calls are automatically approved without user confirmation. */
        @JvmStatic
        fun ofAlwaysAllow(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy) =
            BetaManagedAgentsMcpSkillPermissionPolicy(alwaysAllow = alwaysAllow)

        /** The agent asks for confirmation once for each version of a skill in a session. */
        @JvmStatic
        fun ofAskOnce(askOnce: BetaManagedAgentsAskOncePolicy) =
            BetaManagedAgentsMcpSkillPermissionPolicy(askOnce = askOnce)

        /**
         * The server decides each tool call individually: it judges, from the tool, its input, and
         * the session content so far, whether the call is safe to execute or high-risk, and
         * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
         * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
         * example when the organization is out of credits or has reached a spend limit.
         */
        @JvmStatic
        fun ofAuto(auto: BetaManagedAgentsAutoPolicy) =
            BetaManagedAgentsMcpSkillPermissionPolicy(auto = auto)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsMcpSkillPermissionPolicy] to a value of type [T].
     */
    interface Visitor<out T> {

        /** Tool calls are automatically approved without user confirmation. */
        fun visitAlwaysAllow(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy): T

        /** The agent asks for confirmation once for each version of a skill in a session. */
        fun visitAskOnce(askOnce: BetaManagedAgentsAskOncePolicy): T

        /**
         * The server decides each tool call individually: it judges, from the tool, its input, and
         * the session content so far, whether the call is safe to execute or high-risk, and
         * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
         * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
         * example when the organization is out of credits or has reached a spend limit.
         */
        fun visitAuto(auto: BetaManagedAgentsAutoPolicy): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsMcpSkillPermissionPolicy] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsMcpSkillPermissionPolicy] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsMcpSkillPermissionPolicy: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsMcpSkillPermissionPolicy>(
            BetaManagedAgentsMcpSkillPermissionPolicy::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsMcpSkillPermissionPolicy {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "always_allow" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAlwaysAllowPolicy>(),
                        )
                        ?.let {
                            BetaManagedAgentsMcpSkillPermissionPolicy(
                                alwaysAllow = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsMcpSkillPermissionPolicy(_json = json)
                }
                "ask_once" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsAskOncePolicy>())
                        ?.let {
                            BetaManagedAgentsMcpSkillPermissionPolicy(askOnce = it, _json = json)
                        } ?: BetaManagedAgentsMcpSkillPermissionPolicy(_json = json)
                }
                "auto" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsAutoPolicy>())
                        ?.let { BetaManagedAgentsMcpSkillPermissionPolicy(auto = it, _json = json) }
                        ?: BetaManagedAgentsMcpSkillPermissionPolicy(_json = json)
                }
            }

            return BetaManagedAgentsMcpSkillPermissionPolicy(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsMcpSkillPermissionPolicy>(
            BetaManagedAgentsMcpSkillPermissionPolicy::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsMcpSkillPermissionPolicy,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.alwaysAllow != null -> generator.writeObject(value.alwaysAllow)
                value.askOnce != null -> generator.writeObject(value.askOnce)
                value.auto != null -> generator.writeObject(value.auto)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaManagedAgentsMcpSkillPermissionPolicy")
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

            @JvmField val ALWAYS_ALLOW = Type(JsonField.of("always_allow"))

            @JvmField val ASK_ONCE = Type(JsonField.of("ask_once"))

            @JvmField val AUTO = Type(JsonField.of("auto"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "always_allow" -> ALWAYS_ALLOW
                    "ask_once" -> ASK_ONCE
                    "auto" -> AUTO
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            ALWAYS_ALLOW,
            ASK_ONCE,
            AUTO,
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
            ALWAYS_ALLOW,
            ASK_ONCE,
            AUTO,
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
                ALWAYS_ALLOW -> Value.ALWAYS_ALLOW
                ASK_ONCE -> Value.ASK_ONCE
                AUTO -> Value.AUTO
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
                ALWAYS_ALLOW -> Known.ALWAYS_ALLOW
                ASK_ONCE -> Known.ASK_ONCE
                AUTO -> Known.AUTO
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
