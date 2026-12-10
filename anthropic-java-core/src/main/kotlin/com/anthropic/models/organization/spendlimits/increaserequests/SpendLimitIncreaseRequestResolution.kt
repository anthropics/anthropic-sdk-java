package com.anthropic.models.organization.spendlimits.increaserequests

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
 * How the request was resolved: `auto_approval` when it was approved automatically under the
 * organization's auto-approval setting, and `decision` for every other resolution (an approve or
 * deny call to this API, an admin's action in claude.ai, or an action by Anthropic).
 */
@JsonDeserialize(using = SpendLimitIncreaseRequestResolution.Deserializer::class)
@JsonSerialize(using = SpendLimitIncreaseRequestResolution.Serializer::class)
class SpendLimitIncreaseRequestResolution
private constructor(
    private val decision: SpendLimitIncreaseRequestDecisionResolution? = null,
    private val autoApproval: SpendLimitIncreaseRequestAutoApprovalResolution? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            decision != null -> Type.DECISION
            autoApproval != null -> Type.AUTO_APPROVAL
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /**
     * The request was resolved in some way other than automatic approval: an approve or deny call
     * to this API, an admin's action in claude.ai, or an action by Anthropic.
     */
    fun decision(): Optional<SpendLimitIncreaseRequestDecisionResolution> =
        Optional.ofNullable(decision)

    /**
     * The request was approved automatically under the organization's auto-approval setting. The
     * member's per-user limit for the request's `period` was raised by a fixed amount for the rest
     * of that period. While the raise is in place, that limit's `auto_raise` field says when it
     * expires.
     */
    fun autoApproval(): Optional<SpendLimitIncreaseRequestAutoApprovalResolution> =
        Optional.ofNullable(autoApproval)

    fun isDecision(): Boolean = decision != null

    fun isAutoApproval(): Boolean = autoApproval != null

    /**
     * The request was resolved in some way other than automatic approval: an approve or deny call
     * to this API, an admin's action in claude.ai, or an action by Anthropic.
     */
    fun asDecision(): SpendLimitIncreaseRequestDecisionResolution = decision.getOrThrow("decision")

    /**
     * The request was approved automatically under the organization's auto-approval setting. The
     * member's per-user limit for the request's `period` was raised by a fixed amount for the rest
     * of that period. While the raise is in place, that limit's `auto_raise` field says when it
     * expires.
     */
    fun asAutoApproval(): SpendLimitIncreaseRequestAutoApprovalResolution =
        autoApproval.getOrThrow("autoApproval")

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
     * Optional<String> result = spendLimitIncreaseRequestResolution.accept(new SpendLimitIncreaseRequestResolution.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitDecision(SpendLimitIncreaseRequestDecisionResolution decision) {
     *         return Optional.of(decision.toString());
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
            decision != null -> visitor.visitDecision(decision)
            autoApproval != null -> visitor.visitAutoApproval(autoApproval)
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
    fun validate(): SpendLimitIncreaseRequestResolution = apply {
        if (validated) {
            return@apply
        }

        when {
            decision != null -> decision.validate()
            autoApproval != null -> autoApproval.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown SpendLimitIncreaseRequestResolution: $_json"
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
            decision != null -> decision.validity()
            autoApproval != null -> autoApproval.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SpendLimitIncreaseRequestResolution &&
            decision == other.decision &&
            autoApproval == other.autoApproval
    }

    override fun hashCode(): Int = Objects.hash(decision, autoApproval)

    override fun toString(): String =
        when {
            decision != null -> "SpendLimitIncreaseRequestResolution{decision=$decision}"
            autoApproval != null ->
                "SpendLimitIncreaseRequestResolution{autoApproval=$autoApproval}"
            _json != null -> "SpendLimitIncreaseRequestResolution{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid SpendLimitIncreaseRequestResolution")
        }

    companion object {

        /**
         * The request was resolved in some way other than automatic approval: an approve or deny
         * call to this API, an admin's action in claude.ai, or an action by Anthropic.
         */
        @JvmStatic
        fun ofDecision(decision: SpendLimitIncreaseRequestDecisionResolution) =
            SpendLimitIncreaseRequestResolution(decision = decision)

        /**
         * The request was approved automatically under the organization's auto-approval setting.
         * The member's per-user limit for the request's `period` was raised by a fixed amount for
         * the rest of that period. While the raise is in place, that limit's `auto_raise` field
         * says when it expires.
         */
        @JvmStatic
        fun ofAutoApproval(autoApproval: SpendLimitIncreaseRequestAutoApprovalResolution) =
            SpendLimitIncreaseRequestResolution(autoApproval = autoApproval)
    }

    /**
     * An interface that defines how to map each variant of [SpendLimitIncreaseRequestResolution] to
     * a value of type [T].
     */
    interface Visitor<out T> {

        /**
         * The request was resolved in some way other than automatic approval: an approve or deny
         * call to this API, an admin's action in claude.ai, or an action by Anthropic.
         */
        fun visitDecision(decision: SpendLimitIncreaseRequestDecisionResolution): T

        /**
         * The request was approved automatically under the organization's auto-approval setting.
         * The member's per-user limit for the request's `period` was raised by a fixed amount for
         * the rest of that period. While the raise is in place, that limit's `auto_raise` field
         * says when it expires.
         */
        fun visitAutoApproval(autoApproval: SpendLimitIncreaseRequestAutoApprovalResolution): T

        /**
         * Maps an unknown variant of [SpendLimitIncreaseRequestResolution] to a value of type [T].
         *
         * An instance of [SpendLimitIncreaseRequestResolution] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown SpendLimitIncreaseRequestResolution: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<SpendLimitIncreaseRequestResolution>(
            SpendLimitIncreaseRequestResolution::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): SpendLimitIncreaseRequestResolution {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "decision" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SpendLimitIncreaseRequestDecisionResolution>(),
                        )
                        ?.let { SpendLimitIncreaseRequestResolution(decision = it, _json = json) }
                        ?: SpendLimitIncreaseRequestResolution(_json = json)
                }
                "auto_approval" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<SpendLimitIncreaseRequestAutoApprovalResolution>(),
                        )
                        ?.let {
                            SpendLimitIncreaseRequestResolution(autoApproval = it, _json = json)
                        } ?: SpendLimitIncreaseRequestResolution(_json = json)
                }
            }

            return SpendLimitIncreaseRequestResolution(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<SpendLimitIncreaseRequestResolution>(
            SpendLimitIncreaseRequestResolution::class
        ) {

        override fun serialize(
            value: SpendLimitIncreaseRequestResolution,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.decision != null -> generator.writeObject(value.decision)
                value.autoApproval != null -> generator.writeObject(value.autoApproval)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid SpendLimitIncreaseRequestResolution")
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

            @JvmField val DECISION = Type(JsonField.of("decision"))

            @JvmField val AUTO_APPROVAL = Type(JsonField.of("auto_approval"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "decision" -> DECISION
                    "auto_approval" -> AUTO_APPROVAL
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            DECISION,
            AUTO_APPROVAL,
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
            DECISION,
            AUTO_APPROVAL,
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
                DECISION -> Value.DECISION
                AUTO_APPROVAL -> Value.AUTO_APPROVAL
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
                DECISION -> Known.DECISION
                AUTO_APPROVAL -> Known.AUTO_APPROVAL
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
