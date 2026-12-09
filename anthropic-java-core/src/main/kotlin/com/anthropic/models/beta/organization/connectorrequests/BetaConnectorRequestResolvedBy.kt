package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.connectors.BetaConnectorApiActor
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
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

@JsonDeserialize(using = BetaConnectorRequestResolvedBy.Deserializer::class)
@JsonSerialize(using = BetaConnectorRequestResolvedBy.Serializer::class)
class BetaConnectorRequestResolvedBy
private constructor(
    private val userActor: BetaConnectorUserActor? = null,
    private val apiActor: BetaConnectorApiActor? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            userActor != null -> Type.USER_ACTOR
            apiActor != null -> Type.API_ACTOR
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** A member of the organization, by identity only: their user ID, name and email address. */
    fun userActor(): Optional<BetaConnectorUserActor> = Optional.ofNullable(userActor)

    /** The Admin API key that acted, identified by its ID. */
    fun apiActor(): Optional<BetaConnectorApiActor> = Optional.ofNullable(apiActor)

    fun isUserActor(): Boolean = userActor != null

    fun isApiActor(): Boolean = apiActor != null

    /** A member of the organization, by identity only: their user ID, name and email address. */
    fun asUserActor(): BetaConnectorUserActor = userActor.getOrThrow("userActor")

    /** The Admin API key that acted, identified by its ID. */
    fun asApiActor(): BetaConnectorApiActor = apiActor.getOrThrow("apiActor")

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
     * Optional<String> result = betaConnectorRequestResolvedBy.accept(new BetaConnectorRequestResolvedBy.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitUserActor(BetaConnectorUserActor userActor) {
     *         return Optional.of(userActor.toString());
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
            userActor != null -> visitor.visitUserActor(userActor)
            apiActor != null -> visitor.visitApiActor(apiActor)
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
    fun validate(): BetaConnectorRequestResolvedBy = apply {
        if (validated) {
            return@apply
        }

        when {
            userActor != null -> userActor.validate()
            apiActor != null -> apiActor.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaConnectorRequestResolvedBy: $_json"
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
            userActor != null -> userActor.validity()
            apiActor != null -> apiActor.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRequestResolvedBy &&
            userActor == other.userActor &&
            apiActor == other.apiActor
    }

    override fun hashCode(): Int = Objects.hash(userActor, apiActor)

    override fun toString(): String =
        when {
            userActor != null -> "BetaConnectorRequestResolvedBy{userActor=$userActor}"
            apiActor != null -> "BetaConnectorRequestResolvedBy{apiActor=$apiActor}"
            _json != null -> "BetaConnectorRequestResolvedBy{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaConnectorRequestResolvedBy")
        }

    companion object {

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        @JvmStatic
        fun ofUserActor(userActor: BetaConnectorUserActor) =
            BetaConnectorRequestResolvedBy(userActor = userActor)

        /** The Admin API key that acted, identified by its ID. */
        @JvmStatic
        fun ofApiActor(apiActor: BetaConnectorApiActor) =
            BetaConnectorRequestResolvedBy(apiActor = apiActor)

        /**
         * Returns an immutable instance of [BetaConnectorRequestResolvedBy] whose [ofApiActor]
         * variant is built from the given required [apiKeyId].
         */
        @JvmStatic fun ofApiActor(apiKeyId: String) = ofApiActor(BetaConnectorApiActor.of(apiKeyId))
    }

    /**
     * An interface that defines how to map each variant of [BetaConnectorRequestResolvedBy] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun visitUserActor(userActor: BetaConnectorUserActor): T

        /** The Admin API key that acted, identified by its ID. */
        fun visitApiActor(apiActor: BetaConnectorApiActor): T

        /**
         * Maps an unknown variant of [BetaConnectorRequestResolvedBy] to a value of type [T].
         *
         * An instance of [BetaConnectorRequestResolvedBy] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaConnectorRequestResolvedBy: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaConnectorRequestResolvedBy>(BetaConnectorRequestResolvedBy::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaConnectorRequestResolvedBy {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "user_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaConnectorUserActor>())?.let {
                        BetaConnectorRequestResolvedBy(userActor = it, _json = json)
                    } ?: BetaConnectorRequestResolvedBy(_json = json)
                }
                "api_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaConnectorApiActor>())?.let {
                        BetaConnectorRequestResolvedBy(apiActor = it, _json = json)
                    } ?: BetaConnectorRequestResolvedBy(_json = json)
                }
            }

            return BetaConnectorRequestResolvedBy(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaConnectorRequestResolvedBy>(BetaConnectorRequestResolvedBy::class) {

        override fun serialize(
            value: BetaConnectorRequestResolvedBy,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.userActor != null -> generator.writeObject(value.userActor)
                value.apiActor != null -> generator.writeObject(value.apiActor)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaConnectorRequestResolvedBy")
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

            @JvmField val USER_ACTOR = Type(JsonField.of("user_actor"))

            @JvmField val API_ACTOR = Type(JsonField.of("api_actor"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "user_actor" -> USER_ACTOR
                    "api_actor" -> API_ACTOR
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            USER_ACTOR,
            API_ACTOR,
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
            USER_ACTOR,
            API_ACTOR,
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
                USER_ACTOR -> Value.USER_ACTOR
                API_ACTOR -> Value.API_ACTOR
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
                USER_ACTOR -> Known.USER_ACTOR
                API_ACTOR -> Known.API_ACTOR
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
