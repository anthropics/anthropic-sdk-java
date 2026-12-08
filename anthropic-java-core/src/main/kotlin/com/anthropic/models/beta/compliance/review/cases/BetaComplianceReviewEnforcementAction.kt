package com.anthropic.models.beta.compliance.review.cases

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
 * An action that Anthropic took on the flagged traffic. New types can appear, so accept a type that
 * you don't know.
 */
@JsonDeserialize(using = BetaComplianceReviewEnforcementAction.Deserializer::class)
@JsonSerialize(using = BetaComplianceReviewEnforcementAction.Serializer::class)
class BetaComplianceReviewEnforcementAction
private constructor(
    private val refusal: BetaComplianceReviewRefusalAction? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            refusal != null -> Type.REFUSAL
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** At least one listed message ended in a refusal. */
    fun refusal(): Optional<BetaComplianceReviewRefusalAction> = Optional.ofNullable(refusal)

    fun isRefusal(): Boolean = refusal != null

    /** At least one listed message ended in a refusal. */
    fun asRefusal(): BetaComplianceReviewRefusalAction = refusal.getOrThrow("refusal")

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
     * Optional<String> result = betaComplianceReviewEnforcementAction.accept(new BetaComplianceReviewEnforcementAction.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitRefusal(BetaComplianceReviewRefusalAction refusal) {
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
    fun validate(): BetaComplianceReviewEnforcementAction = apply {
        if (validated) {
            return@apply
        }

        when {
            refusal != null -> refusal.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaComplianceReviewEnforcementAction: $_json"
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
            refusal != null -> refusal.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaComplianceReviewEnforcementAction && refusal == other.refusal
    }

    override fun hashCode(): Int = Objects.hash(refusal)

    override fun toString(): String =
        when {
            refusal != null -> "BetaComplianceReviewEnforcementAction{refusal=$refusal}"
            _json != null -> "BetaComplianceReviewEnforcementAction{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaComplianceReviewEnforcementAction")
        }

    companion object {

        /** At least one listed message ended in a refusal. */
        @JvmStatic
        fun ofRefusal(refusal: BetaComplianceReviewRefusalAction) =
            BetaComplianceReviewEnforcementAction(refusal = refusal)
    }

    /**
     * An interface that defines how to map each variant of [BetaComplianceReviewEnforcementAction]
     * to a value of type [T].
     */
    interface Visitor<out T> {

        /** At least one listed message ended in a refusal. */
        fun visitRefusal(refusal: BetaComplianceReviewRefusalAction): T

        /**
         * Maps an unknown variant of [BetaComplianceReviewEnforcementAction] to a value of type
         * [T].
         *
         * An instance of [BetaComplianceReviewEnforcementAction] can contain an unknown variant if
         * it was deserialized from data that doesn't match any known variant. For example, if the
         * SDK is on an older version than the API, then the API may respond with new variants that
         * the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaComplianceReviewEnforcementAction: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaComplianceReviewEnforcementAction>(
            BetaComplianceReviewEnforcementAction::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaComplianceReviewEnforcementAction {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            if (type == "refusal") {
                return tryDeserialize(node, jacksonTypeRef<BetaComplianceReviewRefusalAction>())
                    ?.let { BetaComplianceReviewEnforcementAction(refusal = it, _json = json) }
                    ?: BetaComplianceReviewEnforcementAction(_json = json)
            }

            return BetaComplianceReviewEnforcementAction(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaComplianceReviewEnforcementAction>(
            BetaComplianceReviewEnforcementAction::class
        ) {

        override fun serialize(
            value: BetaComplianceReviewEnforcementAction,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.refusal != null -> generator.writeObject(value.refusal)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaComplianceReviewEnforcementAction")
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

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "refusal" -> REFUSAL
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            REFUSAL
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
