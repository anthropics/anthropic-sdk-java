package com.anthropic.models.beta.userprofiles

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
 * A recorded policy attestation and how the platform established it, discriminated by `type`:
 * `list`, `policy` or `unspecified`. Treat a `type` you do not recognize as `unspecified`; more may
 * be added.
 */
@JsonDeserialize(using = BetaUserProfilePolicyAttestation.Deserializer::class)
@JsonSerialize(using = BetaUserProfilePolicyAttestation.Serializer::class)
class BetaUserProfilePolicyAttestation
private constructor(
    private val list: BetaUserProfilePolicyAttestationListMatch? = null,
    private val policy: BetaUserProfilePolicyAttestationDefinition? = null,
    private val unspecified: BetaUserProfilePolicyAttestationUnspecified? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            list != null -> Type.LIST
            policy != null -> Type.POLICY
            unspecified != null -> Type.UNSPECIFIED
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /**
     * The platform found the end customer in a version of the attestation key's eligibility list.
     */
    fun list(): Optional<BetaUserProfilePolicyAttestationListMatch> = Optional.ofNullable(list)

    /**
     * The platform itself applied the definition in the attestation key's policy. Only platforms
     * that Anthropic has approved to apply the definition themselves may use this type. Others use
     * `list`.
     */
    fun policy(): Optional<BetaUserProfilePolicyAttestationDefinition> = Optional.ofNullable(policy)

    /** The attestation was recorded without saying how it was established. */
    fun unspecified(): Optional<BetaUserProfilePolicyAttestationUnspecified> =
        Optional.ofNullable(unspecified)

    fun isList(): Boolean = list != null

    fun isPolicy(): Boolean = policy != null

    fun isUnspecified(): Boolean = unspecified != null

    /**
     * The platform found the end customer in a version of the attestation key's eligibility list.
     */
    fun asList(): BetaUserProfilePolicyAttestationListMatch = list.getOrThrow("list")

    /**
     * The platform itself applied the definition in the attestation key's policy. Only platforms
     * that Anthropic has approved to apply the definition themselves may use this type. Others use
     * `list`.
     */
    fun asPolicy(): BetaUserProfilePolicyAttestationDefinition = policy.getOrThrow("policy")

    /** The attestation was recorded without saying how it was established. */
    fun asUnspecified(): BetaUserProfilePolicyAttestationUnspecified =
        unspecified.getOrThrow("unspecified")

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
     * Optional<String> result = betaUserProfilePolicyAttestation.accept(new BetaUserProfilePolicyAttestation.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitList(BetaUserProfilePolicyAttestationListMatch list) {
     *         return Optional.of(list.toString());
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
            list != null -> visitor.visitList(list)
            policy != null -> visitor.visitPolicy(policy)
            unspecified != null -> visitor.visitUnspecified(unspecified)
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
    fun validate(): BetaUserProfilePolicyAttestation = apply {
        if (validated) {
            return@apply
        }

        when {
            list != null -> list.validate()
            policy != null -> policy.validate()
            unspecified != null -> unspecified.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaUserProfilePolicyAttestation: $_json"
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
            list != null -> list.validity()
            policy != null -> policy.validity()
            unspecified != null -> unspecified.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaUserProfilePolicyAttestation &&
            list == other.list &&
            policy == other.policy &&
            unspecified == other.unspecified
    }

    override fun hashCode(): Int = Objects.hash(list, policy, unspecified)

    override fun toString(): String =
        when {
            list != null -> "BetaUserProfilePolicyAttestation{list=$list}"
            policy != null -> "BetaUserProfilePolicyAttestation{policy=$policy}"
            unspecified != null -> "BetaUserProfilePolicyAttestation{unspecified=$unspecified}"
            _json != null -> "BetaUserProfilePolicyAttestation{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaUserProfilePolicyAttestation")
        }

    companion object {

        /**
         * The platform found the end customer in a version of the attestation key's eligibility
         * list.
         */
        @JvmStatic
        fun ofList(list: BetaUserProfilePolicyAttestationListMatch) =
            BetaUserProfilePolicyAttestation(list = list)

        /**
         * Returns an immutable instance of [BetaUserProfilePolicyAttestation] whose [ofList]
         * variant is built from the given required [eligibilityListId].
         */
        @JvmStatic
        fun ofList(eligibilityListId: String) =
            ofList(BetaUserProfilePolicyAttestationListMatch.of(eligibilityListId))

        /**
         * The platform itself applied the definition in the attestation key's policy. Only
         * platforms that Anthropic has approved to apply the definition themselves may use this
         * type. Others use `list`.
         */
        @JvmStatic
        fun ofPolicy(policy: BetaUserProfilePolicyAttestationDefinition) =
            BetaUserProfilePolicyAttestation(policy = policy)

        /** The attestation was recorded without saying how it was established. */
        @JvmStatic
        fun ofUnspecified(unspecified: BetaUserProfilePolicyAttestationUnspecified) =
            BetaUserProfilePolicyAttestation(unspecified = unspecified)
    }

    /**
     * An interface that defines how to map each variant of [BetaUserProfilePolicyAttestation] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /**
         * The platform found the end customer in a version of the attestation key's eligibility
         * list.
         */
        fun visitList(list: BetaUserProfilePolicyAttestationListMatch): T

        /**
         * The platform itself applied the definition in the attestation key's policy. Only
         * platforms that Anthropic has approved to apply the definition themselves may use this
         * type. Others use `list`.
         */
        fun visitPolicy(policy: BetaUserProfilePolicyAttestationDefinition): T

        /** The attestation was recorded without saying how it was established. */
        fun visitUnspecified(unspecified: BetaUserProfilePolicyAttestationUnspecified): T

        /**
         * Maps an unknown variant of [BetaUserProfilePolicyAttestation] to a value of type [T].
         *
         * An instance of [BetaUserProfilePolicyAttestation] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaUserProfilePolicyAttestation: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaUserProfilePolicyAttestation>(
            BetaUserProfilePolicyAttestation::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaUserProfilePolicyAttestation {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "list" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaUserProfilePolicyAttestationListMatch>(),
                        )
                        ?.let { BetaUserProfilePolicyAttestation(list = it, _json = json) }
                        ?: BetaUserProfilePolicyAttestation(_json = json)
                }
                "policy" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaUserProfilePolicyAttestationDefinition>(),
                        )
                        ?.let { BetaUserProfilePolicyAttestation(policy = it, _json = json) }
                        ?: BetaUserProfilePolicyAttestation(_json = json)
                }
                "unspecified" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaUserProfilePolicyAttestationUnspecified>(),
                        )
                        ?.let { BetaUserProfilePolicyAttestation(unspecified = it, _json = json) }
                        ?: BetaUserProfilePolicyAttestation(_json = json)
                }
            }

            return BetaUserProfilePolicyAttestation(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaUserProfilePolicyAttestation>(BetaUserProfilePolicyAttestation::class) {

        override fun serialize(
            value: BetaUserProfilePolicyAttestation,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.list != null -> generator.writeObject(value.list)
                value.policy != null -> generator.writeObject(value.policy)
                value.unspecified != null -> generator.writeObject(value.unspecified)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaUserProfilePolicyAttestation")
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

            @JvmField val LIST = Type(JsonField.of("list"))

            @JvmField val POLICY = Type(JsonField.of("policy"))

            @JvmField val UNSPECIFIED = Type(JsonField.of("unspecified"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "list" -> LIST
                    "policy" -> POLICY
                    "unspecified" -> UNSPECIFIED
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            LIST,
            POLICY,
            UNSPECIFIED,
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
            LIST,
            POLICY,
            UNSPECIFIED,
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
                LIST -> Value.LIST
                POLICY -> Value.POLICY
                UNSPECIFIED -> Value.UNSPECIFIED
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
                LIST -> Known.LIST
                POLICY -> Known.POLICY
                UNSPECIFIED -> Known.UNSPECIFIED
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
