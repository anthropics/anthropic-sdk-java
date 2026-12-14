package com.anthropic.models.beta.organization.plugins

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

@JsonDeserialize(using = BetaPluginShareTarget.Deserializer::class)
@JsonSerialize(using = BetaPluginShareTarget.Serializer::class)
class BetaPluginShareTarget
private constructor(
    private val organization: BetaPluginTargetOrganization? = null,
    private val rbacGroup: BetaPluginTargetRbacGroup? = null,
    private val organizationMember: BetaPluginTargetOrganizationMember? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            organization != null -> Type.ORGANIZATION
            rbacGroup != null -> Type.RBAC_GROUP
            organizationMember != null -> Type.ORGANIZATION_MEMBER
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun organization(): Optional<BetaPluginTargetOrganization> = Optional.ofNullable(organization)

    fun rbacGroup(): Optional<BetaPluginTargetRbacGroup> = Optional.ofNullable(rbacGroup)

    fun organizationMember(): Optional<BetaPluginTargetOrganizationMember> =
        Optional.ofNullable(organizationMember)

    fun isOrganization(): Boolean = organization != null

    fun isRbacGroup(): Boolean = rbacGroup != null

    fun isOrganizationMember(): Boolean = organizationMember != null

    fun asOrganization(): BetaPluginTargetOrganization = organization.getOrThrow("organization")

    fun asRbacGroup(): BetaPluginTargetRbacGroup = rbacGroup.getOrThrow("rbacGroup")

    fun asOrganizationMember(): BetaPluginTargetOrganizationMember =
        organizationMember.getOrThrow("organizationMember")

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
     * Optional<String> result = betaPluginShareTarget.accept(new BetaPluginShareTarget.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitOrganization(BetaPluginTargetOrganization organization) {
     *         return Optional.of(organization.toString());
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
            organization != null -> visitor.visitOrganization(organization)
            rbacGroup != null -> visitor.visitRbacGroup(rbacGroup)
            organizationMember != null -> visitor.visitOrganizationMember(organizationMember)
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
    fun validate(): BetaPluginShareTarget = apply {
        if (validated) {
            return@apply
        }

        when {
            organization != null -> organization.validate()
            rbacGroup != null -> rbacGroup.validate()
            organizationMember != null -> organizationMember.validate()
            else -> throw AnthropicInvalidDataException("Unknown BetaPluginShareTarget: $_json")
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
            organization != null -> organization.validity()
            rbacGroup != null -> rbacGroup.validity()
            organizationMember != null -> organizationMember.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaPluginShareTarget &&
            organization == other.organization &&
            rbacGroup == other.rbacGroup &&
            organizationMember == other.organizationMember
    }

    override fun hashCode(): Int = Objects.hash(organization, rbacGroup, organizationMember)

    override fun toString(): String =
        when {
            organization != null -> "BetaPluginShareTarget{organization=$organization}"
            rbacGroup != null -> "BetaPluginShareTarget{rbacGroup=$rbacGroup}"
            organizationMember != null ->
                "BetaPluginShareTarget{organizationMember=$organizationMember}"
            _json != null -> "BetaPluginShareTarget{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaPluginShareTarget")
        }

    companion object {

        @JvmStatic
        fun ofOrganization(organization: BetaPluginTargetOrganization) =
            BetaPluginShareTarget(organization = organization)

        @JvmStatic
        fun ofRbacGroup(rbacGroup: BetaPluginTargetRbacGroup) =
            BetaPluginShareTarget(rbacGroup = rbacGroup)

        /**
         * Returns an immutable instance of [BetaPluginShareTarget] whose [ofRbacGroup] variant is
         * built from the given required [rbacGroupId].
         */
        @JvmStatic
        fun ofRbacGroup(rbacGroupId: String) =
            ofRbacGroup(BetaPluginTargetRbacGroup.of(rbacGroupId))

        @JvmStatic
        fun ofOrganizationMember(organizationMember: BetaPluginTargetOrganizationMember) =
            BetaPluginShareTarget(organizationMember = organizationMember)

        /**
         * Returns an immutable instance of [BetaPluginShareTarget] whose [ofOrganizationMember]
         * variant is built from the given required [userId].
         */
        @JvmStatic
        fun ofOrganizationMember(userId: String) =
            ofOrganizationMember(BetaPluginTargetOrganizationMember.of(userId))
    }

    /**
     * An interface that defines how to map each variant of [BetaPluginShareTarget] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        fun visitOrganization(organization: BetaPluginTargetOrganization): T

        fun visitRbacGroup(rbacGroup: BetaPluginTargetRbacGroup): T

        fun visitOrganizationMember(organizationMember: BetaPluginTargetOrganizationMember): T

        /**
         * Maps an unknown variant of [BetaPluginShareTarget] to a value of type [T].
         *
         * An instance of [BetaPluginShareTarget] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaPluginShareTarget: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaPluginShareTarget>(BetaPluginShareTarget::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaPluginShareTarget {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "organization" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaPluginTargetOrganization>())
                        ?.let { BetaPluginShareTarget(organization = it, _json = json) }
                        ?: BetaPluginShareTarget(_json = json)
                }
                "rbac_group" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaPluginTargetRbacGroup>())?.let {
                        BetaPluginShareTarget(rbacGroup = it, _json = json)
                    } ?: BetaPluginShareTarget(_json = json)
                }
                "organization_member" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaPluginTargetOrganizationMember>(),
                        )
                        ?.let { BetaPluginShareTarget(organizationMember = it, _json = json) }
                        ?: BetaPluginShareTarget(_json = json)
                }
            }

            return BetaPluginShareTarget(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaPluginShareTarget>(BetaPluginShareTarget::class) {

        override fun serialize(
            value: BetaPluginShareTarget,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.organization != null -> generator.writeObject(value.organization)
                value.rbacGroup != null -> generator.writeObject(value.rbacGroup)
                value.organizationMember != null -> generator.writeObject(value.organizationMember)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaPluginShareTarget")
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

            @JvmField val ORGANIZATION = Type(JsonField.of("organization"))

            @JvmField val RBAC_GROUP = Type(JsonField.of("rbac_group"))

            @JvmField val ORGANIZATION_MEMBER = Type(JsonField.of("organization_member"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "organization" -> ORGANIZATION
                    "rbac_group" -> RBAC_GROUP
                    "organization_member" -> ORGANIZATION_MEMBER
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            ORGANIZATION,
            RBAC_GROUP,
            ORGANIZATION_MEMBER,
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
            ORGANIZATION,
            RBAC_GROUP,
            ORGANIZATION_MEMBER,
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
                ORGANIZATION -> Value.ORGANIZATION
                RBAC_GROUP -> Value.RBAC_GROUP
                ORGANIZATION_MEMBER -> Value.ORGANIZATION_MEMBER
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
                ORGANIZATION -> Known.ORGANIZATION
                RBAC_GROUP -> Known.RBAC_GROUP
                ORGANIZATION_MEMBER -> Known.ORGANIZATION_MEMBER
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
