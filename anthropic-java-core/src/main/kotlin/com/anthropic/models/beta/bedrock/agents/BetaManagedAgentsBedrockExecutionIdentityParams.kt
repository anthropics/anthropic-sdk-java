package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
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

/** An IAM role that a session runs as on Amazon Bedrock. */
@JsonDeserialize(using = BetaManagedAgentsBedrockExecutionIdentityParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockExecutionIdentityParams.Serializer::class)
class BetaManagedAgentsBedrockExecutionIdentityParams
private constructor(
    private val awsRole: BetaManagedAgentsAwsRoleExecutionIdentityParams? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            awsRole != null -> Type.AWS_ROLE
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** An AWS IAM role principal. */
    fun awsRole(): Optional<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
        Optional.ofNullable(awsRole)

    fun isAwsRole(): Boolean = awsRole != null

    /** An AWS IAM role principal. */
    fun asAwsRole(): BetaManagedAgentsAwsRoleExecutionIdentityParams = awsRole.getOrThrow("awsRole")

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
     * Optional<String> result = betaManagedAgentsBedrockExecutionIdentityParams.accept(new BetaManagedAgentsBedrockExecutionIdentityParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAwsRole(BetaManagedAgentsAwsRoleExecutionIdentityParams awsRole) {
     *         return Optional.of(awsRole.toString());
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
            awsRole != null -> visitor.visitAwsRole(awsRole)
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
    fun validate(): BetaManagedAgentsBedrockExecutionIdentityParams = apply {
        if (validated) {
            return@apply
        }

        when {
            awsRole != null -> awsRole.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockExecutionIdentityParams: $_json"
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
            awsRole != null -> awsRole.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockExecutionIdentityParams && awsRole == other.awsRole
    }

    override fun hashCode(): Int = Objects.hash(awsRole)

    override fun toString(): String =
        when {
            awsRole != null -> "BetaManagedAgentsBedrockExecutionIdentityParams{awsRole=$awsRole}"
            _json != null -> "BetaManagedAgentsBedrockExecutionIdentityParams{_unknown=$_json}"
            else ->
                throw IllegalStateException(
                    "Invalid BetaManagedAgentsBedrockExecutionIdentityParams"
                )
        }

    companion object {

        /** An AWS IAM role principal. */
        @JvmStatic
        fun ofAwsRole(awsRole: BetaManagedAgentsAwsRoleExecutionIdentityParams) =
            BetaManagedAgentsBedrockExecutionIdentityParams(awsRole = awsRole)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockExecutionIdentityParams] whose
         * [ofAwsRole] variant is built from the given required [roleArn].
         */
        @JvmStatic
        fun ofAwsRole(roleArn: String) =
            ofAwsRole(BetaManagedAgentsAwsRoleExecutionIdentityParams.of(roleArn))
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsBedrockExecutionIdentityParams] to a value of type [T].
     */
    interface Visitor<out T> {

        /** An AWS IAM role principal. */
        fun visitAwsRole(awsRole: BetaManagedAgentsAwsRoleExecutionIdentityParams): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockExecutionIdentityParams] to a value
         * of type [T].
         *
         * An instance of [BetaManagedAgentsBedrockExecutionIdentityParams] can contain an unknown
         * variant if it was deserialized from data that doesn't match any known variant. For
         * example, if the SDK is on an older version than the API, then the API may respond with
         * new variants that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockExecutionIdentityParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockExecutionIdentityParams>(
            BetaManagedAgentsBedrockExecutionIdentityParams::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockExecutionIdentityParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            if (type == "aws_role") {
                return tryDeserialize(
                        node,
                        jacksonTypeRef<BetaManagedAgentsAwsRoleExecutionIdentityParams>(),
                    )
                    ?.let {
                        BetaManagedAgentsBedrockExecutionIdentityParams(awsRole = it, _json = json)
                    } ?: BetaManagedAgentsBedrockExecutionIdentityParams(_json = json)
            }

            return BetaManagedAgentsBedrockExecutionIdentityParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockExecutionIdentityParams>(
            BetaManagedAgentsBedrockExecutionIdentityParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockExecutionIdentityParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.awsRole != null -> generator.writeObject(value.awsRole)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException(
                        "Invalid BetaManagedAgentsBedrockExecutionIdentityParams"
                    )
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

            @JvmField val AWS_ROLE = Type(JsonField.of("aws_role"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "aws_role" -> AWS_ROLE
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            AWS_ROLE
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
            AWS_ROLE,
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
                AWS_ROLE -> Value.AWS_ROLE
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
                AWS_ROLE -> Known.AWS_ROLE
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
