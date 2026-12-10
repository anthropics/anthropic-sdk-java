package com.anthropic.models.beta.organization.spendlimits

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
 * What the revert does: restore the member's earlier per-user amount, or remove this limit so an
 * inherited one applies again.
 */
@JsonDeserialize(using = BetaSpendLimitAutoRaiseRevertsTo.Deserializer::class)
@JsonSerialize(using = BetaSpendLimitAutoRaiseRevertsTo.Serializer::class)
class BetaSpendLimitAutoRaiseRevertsTo
private constructor(
    private val amount: BetaSpendLimitAutoRaiseRevertsToAmount? = null,
    private val inherited: BetaSpendLimitAutoRaiseRevertsToInherited? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            amount != null -> Type.AMOUNT
            inherited != null -> Type.INHERITED
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** The member had a per-user limit before the raise. The revert restores this amount. */
    fun amount(): Optional<BetaSpendLimitAutoRaiseRevertsToAmount> = Optional.ofNullable(amount)

    /**
     * The member had no per-user limit for this period before the raise. The revert removes this
     * limit, and any inherited limit applies again.
     */
    fun inherited(): Optional<BetaSpendLimitAutoRaiseRevertsToInherited> =
        Optional.ofNullable(inherited)

    fun isAmount(): Boolean = amount != null

    fun isInherited(): Boolean = inherited != null

    /** The member had a per-user limit before the raise. The revert restores this amount. */
    fun asAmount(): BetaSpendLimitAutoRaiseRevertsToAmount = amount.getOrThrow("amount")

    /**
     * The member had no per-user limit for this period before the raise. The revert removes this
     * limit, and any inherited limit applies again.
     */
    fun asInherited(): BetaSpendLimitAutoRaiseRevertsToInherited = inherited.getOrThrow("inherited")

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
     * Optional<String> result = betaSpendLimitAutoRaiseRevertsTo.accept(new BetaSpendLimitAutoRaiseRevertsTo.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAmount(BetaSpendLimitAutoRaiseRevertsToAmount amount) {
     *         return Optional.of(amount.toString());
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
            amount != null -> visitor.visitAmount(amount)
            inherited != null -> visitor.visitInherited(inherited)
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
    fun validate(): BetaSpendLimitAutoRaiseRevertsTo = apply {
        if (validated) {
            return@apply
        }

        when {
            amount != null -> amount.validate()
            inherited != null -> inherited.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaSpendLimitAutoRaiseRevertsTo: $_json"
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
            amount != null -> amount.validity()
            inherited != null -> inherited.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaSpendLimitAutoRaiseRevertsTo &&
            amount == other.amount &&
            inherited == other.inherited
    }

    override fun hashCode(): Int = Objects.hash(amount, inherited)

    override fun toString(): String =
        when {
            amount != null -> "BetaSpendLimitAutoRaiseRevertsTo{amount=$amount}"
            inherited != null -> "BetaSpendLimitAutoRaiseRevertsTo{inherited=$inherited}"
            _json != null -> "BetaSpendLimitAutoRaiseRevertsTo{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaSpendLimitAutoRaiseRevertsTo")
        }

    companion object {

        /** The member had a per-user limit before the raise. The revert restores this amount. */
        @JvmStatic
        fun ofAmount(amount: BetaSpendLimitAutoRaiseRevertsToAmount) =
            BetaSpendLimitAutoRaiseRevertsTo(amount = amount)

        /**
         * Returns an immutable instance of [BetaSpendLimitAutoRaiseRevertsTo] whose [ofAmount]
         * variant is built from the given required [amount].
         */
        @JvmStatic
        fun ofAmount(amount: String) = ofAmount(BetaSpendLimitAutoRaiseRevertsToAmount.of(amount))

        /**
         * The member had no per-user limit for this period before the raise. The revert removes
         * this limit, and any inherited limit applies again.
         */
        @JvmStatic
        fun ofInherited(inherited: BetaSpendLimitAutoRaiseRevertsToInherited) =
            BetaSpendLimitAutoRaiseRevertsTo(inherited = inherited)
    }

    /**
     * An interface that defines how to map each variant of [BetaSpendLimitAutoRaiseRevertsTo] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** The member had a per-user limit before the raise. The revert restores this amount. */
        fun visitAmount(amount: BetaSpendLimitAutoRaiseRevertsToAmount): T

        /**
         * The member had no per-user limit for this period before the raise. The revert removes
         * this limit, and any inherited limit applies again.
         */
        fun visitInherited(inherited: BetaSpendLimitAutoRaiseRevertsToInherited): T

        /**
         * Maps an unknown variant of [BetaSpendLimitAutoRaiseRevertsTo] to a value of type [T].
         *
         * An instance of [BetaSpendLimitAutoRaiseRevertsTo] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaSpendLimitAutoRaiseRevertsTo: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaSpendLimitAutoRaiseRevertsTo>(
            BetaSpendLimitAutoRaiseRevertsTo::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaSpendLimitAutoRaiseRevertsTo {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "amount" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsToAmount>(),
                        )
                        ?.let { BetaSpendLimitAutoRaiseRevertsTo(amount = it, _json = json) }
                        ?: BetaSpendLimitAutoRaiseRevertsTo(_json = json)
                }
                "inherited" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsToInherited>(),
                        )
                        ?.let { BetaSpendLimitAutoRaiseRevertsTo(inherited = it, _json = json) }
                        ?: BetaSpendLimitAutoRaiseRevertsTo(_json = json)
                }
            }

            return BetaSpendLimitAutoRaiseRevertsTo(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaSpendLimitAutoRaiseRevertsTo>(BetaSpendLimitAutoRaiseRevertsTo::class) {

        override fun serialize(
            value: BetaSpendLimitAutoRaiseRevertsTo,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.amount != null -> generator.writeObject(value.amount)
                value.inherited != null -> generator.writeObject(value.inherited)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaSpendLimitAutoRaiseRevertsTo")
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

            @JvmField val AMOUNT = Type(JsonField.of("amount"))

            @JvmField val INHERITED = Type(JsonField.of("inherited"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "amount" -> AMOUNT
                    "inherited" -> INHERITED
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            AMOUNT,
            INHERITED,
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
            AMOUNT,
            INHERITED,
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
                AMOUNT -> Value.AMOUNT
                INHERITED -> Value.INHERITED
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
                AMOUNT -> Known.AMOUNT
                INHERITED -> Known.INHERITED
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
