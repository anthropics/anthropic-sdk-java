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

@JsonDeserialize(using = BetaStopDetailsResumption.Deserializer::class)
@JsonSerialize(using = BetaStopDetailsResumption.Serializer::class)
class BetaStopDetailsResumption
private constructor(
    private val available: BetaResumptionAvailable? = null,
    private val unavailable: BetaResumptionUnavailable? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            available != null -> Type.AVAILABLE
            unavailable != null -> Type.UNAVAILABLE
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** This stop has a token. */
    fun available(): Optional<BetaResumptionAvailable> = Optional.ofNullable(available)

    /** This stop has no token. */
    fun unavailable(): Optional<BetaResumptionUnavailable> = Optional.ofNullable(unavailable)

    fun isAvailable(): Boolean = available != null

    fun isUnavailable(): Boolean = unavailable != null

    /** This stop has a token. */
    fun asAvailable(): BetaResumptionAvailable = available.getOrThrow("available")

    /** This stop has no token. */
    fun asUnavailable(): BetaResumptionUnavailable = unavailable.getOrThrow("unavailable")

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
     * Optional<String> result = betaStopDetailsResumption.accept(new BetaStopDetailsResumption.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAvailable(BetaResumptionAvailable available) {
     *         return Optional.of(available.toString());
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
            available != null -> visitor.visitAvailable(available)
            unavailable != null -> visitor.visitUnavailable(unavailable)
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
    fun validate(): BetaStopDetailsResumption = apply {
        if (validated) {
            return@apply
        }

        when {
            available != null -> available.validate()
            unavailable != null -> unavailable.validate()
            else -> throw AnthropicInvalidDataException("Unknown BetaStopDetailsResumption: $_json")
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
            available != null -> available.validity()
            unavailable != null -> unavailable.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaStopDetailsResumption &&
            available == other.available &&
            unavailable == other.unavailable
    }

    override fun hashCode(): Int = Objects.hash(available, unavailable)

    override fun toString(): String =
        when {
            available != null -> "BetaStopDetailsResumption{available=$available}"
            unavailable != null -> "BetaStopDetailsResumption{unavailable=$unavailable}"
            _json != null -> "BetaStopDetailsResumption{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaStopDetailsResumption")
        }

    companion object {

        /** This stop has a token. */
        @JvmStatic
        fun ofAvailable(available: BetaResumptionAvailable) =
            BetaStopDetailsResumption(available = available)

        /**
         * Returns an immutable instance of [BetaStopDetailsResumption] whose [ofAvailable] variant
         * is built from the given required [token].
         */
        @JvmStatic fun ofAvailable(token: String) = ofAvailable(BetaResumptionAvailable.of(token))

        /** This stop has no token. */
        @JvmStatic
        fun ofUnavailable(unavailable: BetaResumptionUnavailable) =
            BetaStopDetailsResumption(unavailable = unavailable)
    }

    /**
     * An interface that defines how to map each variant of [BetaStopDetailsResumption] to a value
     * of type [T].
     */
    interface Visitor<out T> {

        /** This stop has a token. */
        fun visitAvailable(available: BetaResumptionAvailable): T

        /** This stop has no token. */
        fun visitUnavailable(unavailable: BetaResumptionUnavailable): T

        /**
         * Maps an unknown variant of [BetaStopDetailsResumption] to a value of type [T].
         *
         * An instance of [BetaStopDetailsResumption] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaStopDetailsResumption: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaStopDetailsResumption>(BetaStopDetailsResumption::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaStopDetailsResumption {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "available" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResumptionAvailable>())?.let {
                        BetaStopDetailsResumption(available = it, _json = json)
                    } ?: BetaStopDetailsResumption(_json = json)
                }
                "unavailable" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaResumptionUnavailable>())?.let {
                        BetaStopDetailsResumption(unavailable = it, _json = json)
                    } ?: BetaStopDetailsResumption(_json = json)
                }
            }

            return BetaStopDetailsResumption(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaStopDetailsResumption>(BetaStopDetailsResumption::class) {

        override fun serialize(
            value: BetaStopDetailsResumption,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.available != null -> generator.writeObject(value.available)
                value.unavailable != null -> generator.writeObject(value.unavailable)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaStopDetailsResumption")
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

            @JvmField val AVAILABLE = Type(JsonField.of("available"))

            @JvmField val UNAVAILABLE = Type(JsonField.of("unavailable"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "available" -> AVAILABLE
                    "unavailable" -> UNAVAILABLE
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            AVAILABLE,
            UNAVAILABLE,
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
            AVAILABLE,
            UNAVAILABLE,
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
                AVAILABLE -> Value.AVAILABLE
                UNAVAILABLE -> Value.UNAVAILABLE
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
                AVAILABLE -> Known.AVAILABLE
                UNAVAILABLE -> Known.UNAVAILABLE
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
