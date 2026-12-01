package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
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
 * Who wrote a memory version. A write through a memory tool is a `session_actor`. A write through
 * the API is the caller, with the fields `created_by` has on a memory store. Treat a `type` you
 * don't know as an unknown writer.
 */
@JsonDeserialize(using = BetaManagedAgentsBedrockMemoryActor.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockMemoryActor.Serializer::class)
class BetaManagedAgentsBedrockMemoryActor
private constructor(
    private val session: BetaManagedAgentsBedrockSessionActor? = null,
    private val person: BetaManagedAgentsPersonActor? = null,
    private val role: BetaManagedAgentsRoleActor? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            session != null -> Type.SESSION_ACTOR
            person != null -> Type.PERSON_ACTOR
            role != null -> Type.ROLE_ACTOR
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** A write that an agent made through a memory tool. */
    fun session(): Optional<BetaManagedAgentsBedrockSessionActor> = Optional.ofNullable(session)

    /** A person who signed in through an identity provider. */
    fun person(): Optional<BetaManagedAgentsPersonActor> = Optional.ofNullable(person)

    /** An IAM role. */
    fun role(): Optional<BetaManagedAgentsRoleActor> = Optional.ofNullable(role)

    fun isSession(): Boolean = session != null

    fun isPerson(): Boolean = person != null

    fun isRole(): Boolean = role != null

    /** A write that an agent made through a memory tool. */
    fun asSession(): BetaManagedAgentsBedrockSessionActor = session.getOrThrow("session")

    /** A person who signed in through an identity provider. */
    fun asPerson(): BetaManagedAgentsPersonActor = person.getOrThrow("person")

    /** An IAM role. */
    fun asRole(): BetaManagedAgentsRoleActor = role.getOrThrow("role")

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
     * Optional<String> result = betaManagedAgentsBedrockMemoryActor.accept(new BetaManagedAgentsBedrockMemoryActor.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitSession(BetaManagedAgentsBedrockSessionActor session) {
     *         return Optional.of(session.toString());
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
            session != null -> visitor.visitSession(session)
            person != null -> visitor.visitPerson(person)
            role != null -> visitor.visitRole(role)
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
    fun validate(): BetaManagedAgentsBedrockMemoryActor = apply {
        if (validated) {
            return@apply
        }

        when {
            session != null -> session.validate()
            person != null -> person.validate()
            role != null -> role.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockMemoryActor: $_json"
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
            session != null -> session.validity()
            person != null -> person.validity()
            role != null -> role.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockMemoryActor &&
            session == other.session &&
            person == other.person &&
            role == other.role
    }

    override fun hashCode(): Int = Objects.hash(session, person, role)

    override fun toString(): String =
        when {
            session != null -> "BetaManagedAgentsBedrockMemoryActor{session=$session}"
            person != null -> "BetaManagedAgentsBedrockMemoryActor{person=$person}"
            role != null -> "BetaManagedAgentsBedrockMemoryActor{role=$role}"
            _json != null -> "BetaManagedAgentsBedrockMemoryActor{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockMemoryActor")
        }

    companion object {

        /** A write that an agent made through a memory tool. */
        @JvmStatic
        fun ofSession(session: BetaManagedAgentsBedrockSessionActor) =
            BetaManagedAgentsBedrockMemoryActor(session = session)

        /** A person who signed in through an identity provider. */
        @JvmStatic
        fun ofPerson(person: BetaManagedAgentsPersonActor) =
            BetaManagedAgentsBedrockMemoryActor(person = person)

        /** An IAM role. */
        @JvmStatic
        fun ofRole(role: BetaManagedAgentsRoleActor) =
            BetaManagedAgentsBedrockMemoryActor(role = role)
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsBedrockMemoryActor] to
     * a value of type [T].
     */
    interface Visitor<out T> {

        /** A write that an agent made through a memory tool. */
        fun visitSession(session: BetaManagedAgentsBedrockSessionActor): T

        /** A person who signed in through an identity provider. */
        fun visitPerson(person: BetaManagedAgentsPersonActor): T

        /** An IAM role. */
        fun visitRole(role: BetaManagedAgentsRoleActor): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockMemoryActor] to a value of type [T].
         *
         * An instance of [BetaManagedAgentsBedrockMemoryActor] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockMemoryActor: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockMemoryActor>(
            BetaManagedAgentsBedrockMemoryActor::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaManagedAgentsBedrockMemoryActor {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "session_actor" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockSessionActor>(),
                        )
                        ?.let { BetaManagedAgentsBedrockMemoryActor(session = it, _json = json) }
                        ?: BetaManagedAgentsBedrockMemoryActor(_json = json)
                }
                "person_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsPersonActor>())
                        ?.let { BetaManagedAgentsBedrockMemoryActor(person = it, _json = json) }
                        ?: BetaManagedAgentsBedrockMemoryActor(_json = json)
                }
                "role_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsRoleActor>())?.let {
                        BetaManagedAgentsBedrockMemoryActor(role = it, _json = json)
                    } ?: BetaManagedAgentsBedrockMemoryActor(_json = json)
                }
            }

            return BetaManagedAgentsBedrockMemoryActor(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockMemoryActor>(
            BetaManagedAgentsBedrockMemoryActor::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockMemoryActor,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.session != null -> generator.writeObject(value.session)
                value.person != null -> generator.writeObject(value.person)
                value.role != null -> generator.writeObject(value.role)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockMemoryActor")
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

            @JvmField val SESSION_ACTOR = Type(JsonField.of("session_actor"))

            @JvmField val PERSON_ACTOR = Type(JsonField.of("person_actor"))

            @JvmField val ROLE_ACTOR = Type(JsonField.of("role_actor"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "session_actor" -> SESSION_ACTOR
                    "person_actor" -> PERSON_ACTOR
                    "role_actor" -> ROLE_ACTOR
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            SESSION_ACTOR,
            PERSON_ACTOR,
            ROLE_ACTOR,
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
            SESSION_ACTOR,
            PERSON_ACTOR,
            ROLE_ACTOR,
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
                SESSION_ACTOR -> Value.SESSION_ACTOR
                PERSON_ACTOR -> Value.PERSON_ACTOR
                ROLE_ACTOR -> Value.ROLE_ACTOR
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
                SESSION_ACTOR -> Known.SESSION_ACTOR
                PERSON_ACTOR -> Known.PERSON_ACTOR
                ROLE_ACTOR -> Known.ROLE_ACTOR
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
