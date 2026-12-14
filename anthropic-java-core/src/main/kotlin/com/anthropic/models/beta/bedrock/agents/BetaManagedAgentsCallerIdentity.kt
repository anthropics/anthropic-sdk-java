package com.anthropic.models.beta.bedrock.agents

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

/**
 * The caller that made a request: a person, an IAM role, an IAM user or an AWS account's root user.
 * Treat a `type` you don't know as an unknown caller.
 */
@JsonDeserialize(using = BetaManagedAgentsCallerIdentity.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsCallerIdentity.Serializer::class)
class BetaManagedAgentsCallerIdentity
private constructor(
    private val personActor: BetaManagedAgentsPersonActor? = null,
    private val roleActor: BetaManagedAgentsRoleActor? = null,
    private val iamUserActor: BetaManagedAgentsIamUserActor? = null,
    private val rootUserActor: BetaManagedAgentsRootUserActor? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            personActor != null -> Type.PERSON_ACTOR
            roleActor != null -> Type.ROLE_ACTOR
            iamUserActor != null -> Type.IAM_USER_ACTOR
            rootUserActor != null -> Type.ROOT_USER_ACTOR
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun arn(): Optional<String> =
        when {
            personActor != null -> Optional.empty()
            roleActor != null -> Optional.of(roleActor.arn())
            iamUserActor != null -> Optional.of(iamUserActor.arn())
            rootUserActor != null -> Optional.of(rootUserActor.arn())
            else -> _json.getProperty<String>("arn").asKnown()
        }

    /** A person who signed in through an identity provider. */
    fun personActor(): Optional<BetaManagedAgentsPersonActor> = Optional.ofNullable(personActor)

    /** An IAM role. */
    fun roleActor(): Optional<BetaManagedAgentsRoleActor> = Optional.ofNullable(roleActor)

    /** An IAM user. */
    fun iamUserActor(): Optional<BetaManagedAgentsIamUserActor> = Optional.ofNullable(iamUserActor)

    /** The root user of an AWS account. */
    fun rootUserActor(): Optional<BetaManagedAgentsRootUserActor> =
        Optional.ofNullable(rootUserActor)

    fun isPersonActor(): Boolean = personActor != null

    fun isRoleActor(): Boolean = roleActor != null

    fun isIamUserActor(): Boolean = iamUserActor != null

    fun isRootUserActor(): Boolean = rootUserActor != null

    /** A person who signed in through an identity provider. */
    fun asPersonActor(): BetaManagedAgentsPersonActor = personActor.getOrThrow("personActor")

    /** An IAM role. */
    fun asRoleActor(): BetaManagedAgentsRoleActor = roleActor.getOrThrow("roleActor")

    /** An IAM user. */
    fun asIamUserActor(): BetaManagedAgentsIamUserActor = iamUserActor.getOrThrow("iamUserActor")

    /** The root user of an AWS account. */
    fun asRootUserActor(): BetaManagedAgentsRootUserActor =
        rootUserActor.getOrThrow("rootUserActor")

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
     * Optional<String> result = betaManagedAgentsCallerIdentity.accept(new BetaManagedAgentsCallerIdentity.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitPersonActor(BetaManagedAgentsPersonActor personActor) {
     *         return Optional.of(personActor.toString());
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
            personActor != null -> visitor.visitPersonActor(personActor)
            roleActor != null -> visitor.visitRoleActor(roleActor)
            iamUserActor != null -> visitor.visitIamUserActor(iamUserActor)
            rootUserActor != null -> visitor.visitRootUserActor(rootUserActor)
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
    fun validate(): BetaManagedAgentsCallerIdentity = apply {
        if (validated) {
            return@apply
        }

        when {
            personActor != null -> personActor.validate()
            roleActor != null -> roleActor.validate()
            iamUserActor != null -> iamUserActor.validate()
            rootUserActor != null -> rootUserActor.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsCallerIdentity: $_json"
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
            personActor != null -> personActor.validity()
            roleActor != null -> roleActor.validity()
            iamUserActor != null -> iamUserActor.validity()
            rootUserActor != null -> rootUserActor.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsCallerIdentity &&
            personActor == other.personActor &&
            roleActor == other.roleActor &&
            iamUserActor == other.iamUserActor &&
            rootUserActor == other.rootUserActor
    }

    override fun hashCode(): Int = Objects.hash(personActor, roleActor, iamUserActor, rootUserActor)

    override fun toString(): String =
        when {
            personActor != null -> "BetaManagedAgentsCallerIdentity{personActor=$personActor}"
            roleActor != null -> "BetaManagedAgentsCallerIdentity{roleActor=$roleActor}"
            iamUserActor != null -> "BetaManagedAgentsCallerIdentity{iamUserActor=$iamUserActor}"
            rootUserActor != null -> "BetaManagedAgentsCallerIdentity{rootUserActor=$rootUserActor}"
            _json != null -> "BetaManagedAgentsCallerIdentity{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsCallerIdentity")
        }

    companion object {

        /** A person who signed in through an identity provider. */
        @JvmStatic
        fun ofPersonActor(personActor: BetaManagedAgentsPersonActor) =
            BetaManagedAgentsCallerIdentity(personActor = personActor)

        /** An IAM role. */
        @JvmStatic
        fun ofRoleActor(roleActor: BetaManagedAgentsRoleActor) =
            BetaManagedAgentsCallerIdentity(roleActor = roleActor)

        /** An IAM user. */
        @JvmStatic
        fun ofIamUserActor(iamUserActor: BetaManagedAgentsIamUserActor) =
            BetaManagedAgentsCallerIdentity(iamUserActor = iamUserActor)

        /** The root user of an AWS account. */
        @JvmStatic
        fun ofRootUserActor(rootUserActor: BetaManagedAgentsRootUserActor) =
            BetaManagedAgentsCallerIdentity(rootUserActor = rootUserActor)

        /**
         * Returns an immutable instance of [BetaManagedAgentsCallerIdentity] whose
         * [ofRootUserActor] variant is built from the given required [arn].
         */
        @JvmStatic
        fun ofRootUserActor(arn: String) = ofRootUserActor(BetaManagedAgentsRootUserActor.of(arn))
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsCallerIdentity] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** A person who signed in through an identity provider. */
        fun visitPersonActor(personActor: BetaManagedAgentsPersonActor): T

        /** An IAM role. */
        fun visitRoleActor(roleActor: BetaManagedAgentsRoleActor): T

        /** An IAM user. */
        fun visitIamUserActor(iamUserActor: BetaManagedAgentsIamUserActor): T

        /** The root user of an AWS account. */
        fun visitRootUserActor(rootUserActor: BetaManagedAgentsRootUserActor): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsCallerIdentity] to a value of type [T].
         *
         * An instance of [BetaManagedAgentsCallerIdentity] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaManagedAgentsCallerIdentity: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsCallerIdentity>(BetaManagedAgentsCallerIdentity::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaManagedAgentsCallerIdentity {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "person_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsPersonActor>())
                        ?.let { BetaManagedAgentsCallerIdentity(personActor = it, _json = json) }
                        ?: BetaManagedAgentsCallerIdentity(_json = json)
                }
                "role_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsRoleActor>())?.let {
                        BetaManagedAgentsCallerIdentity(roleActor = it, _json = json)
                    } ?: BetaManagedAgentsCallerIdentity(_json = json)
                }
                "iam_user_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsIamUserActor>())
                        ?.let { BetaManagedAgentsCallerIdentity(iamUserActor = it, _json = json) }
                        ?: BetaManagedAgentsCallerIdentity(_json = json)
                }
                "root_user_actor" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsRootUserActor>())
                        ?.let { BetaManagedAgentsCallerIdentity(rootUserActor = it, _json = json) }
                        ?: BetaManagedAgentsCallerIdentity(_json = json)
                }
            }

            return BetaManagedAgentsCallerIdentity(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsCallerIdentity>(BetaManagedAgentsCallerIdentity::class) {

        override fun serialize(
            value: BetaManagedAgentsCallerIdentity,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.personActor != null -> generator.writeObject(value.personActor)
                value.roleActor != null -> generator.writeObject(value.roleActor)
                value.iamUserActor != null -> generator.writeObject(value.iamUserActor)
                value.rootUserActor != null -> generator.writeObject(value.rootUserActor)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaManagedAgentsCallerIdentity")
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

            @JvmField val PERSON_ACTOR = Type(JsonField.of("person_actor"))

            @JvmField val ROLE_ACTOR = Type(JsonField.of("role_actor"))

            @JvmField val IAM_USER_ACTOR = Type(JsonField.of("iam_user_actor"))

            @JvmField val ROOT_USER_ACTOR = Type(JsonField.of("root_user_actor"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "person_actor" -> PERSON_ACTOR
                    "role_actor" -> ROLE_ACTOR
                    "iam_user_actor" -> IAM_USER_ACTOR
                    "root_user_actor" -> ROOT_USER_ACTOR
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            PERSON_ACTOR,
            ROLE_ACTOR,
            IAM_USER_ACTOR,
            ROOT_USER_ACTOR,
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
            PERSON_ACTOR,
            ROLE_ACTOR,
            IAM_USER_ACTOR,
            ROOT_USER_ACTOR,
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
                PERSON_ACTOR -> Value.PERSON_ACTOR
                ROLE_ACTOR -> Value.ROLE_ACTOR
                IAM_USER_ACTOR -> Value.IAM_USER_ACTOR
                ROOT_USER_ACTOR -> Value.ROOT_USER_ACTOR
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
                PERSON_ACTOR -> Known.PERSON_ACTOR
                ROLE_ACTOR -> Known.ROLE_ACTOR
                IAM_USER_ACTOR -> Known.IAM_USER_ACTOR
                ROOT_USER_ACTOR -> Known.ROOT_USER_ACTOR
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
