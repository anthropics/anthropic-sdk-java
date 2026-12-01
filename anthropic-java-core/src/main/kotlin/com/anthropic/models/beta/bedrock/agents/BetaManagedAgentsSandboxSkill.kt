package com.anthropic.models.beta.bedrock.agents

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

/** A folder of skills for the session's sandbox, as returned in API responses. */
@JsonDeserialize(using = BetaManagedAgentsSandboxSkill.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsSandboxSkill.Serializer::class)
class BetaManagedAgentsSandboxSkill
private constructor(
    private val sandboxPath: BetaManagedAgentsSandboxPathSkill? = null,
    private val s3Mount: BetaManagedAgentsS3MountSkill? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            sandboxPath != null -> Type.SANDBOX_PATH
            s3Mount != null -> Type.S3_MOUNT
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** A folder in the session's sandbox that contains skills, as returned in API responses. */
    fun sandboxPath(): Optional<BetaManagedAgentsSandboxPathSkill> =
        Optional.ofNullable(sandboxPath)

    /** An S3 folder that contains skills, as returned in API responses. */
    fun s3Mount(): Optional<BetaManagedAgentsS3MountSkill> = Optional.ofNullable(s3Mount)

    fun isSandboxPath(): Boolean = sandboxPath != null

    fun isS3Mount(): Boolean = s3Mount != null

    /** A folder in the session's sandbox that contains skills, as returned in API responses. */
    fun asSandboxPath(): BetaManagedAgentsSandboxPathSkill = sandboxPath.getOrThrow("sandboxPath")

    /** An S3 folder that contains skills, as returned in API responses. */
    fun asS3Mount(): BetaManagedAgentsS3MountSkill = s3Mount.getOrThrow("s3Mount")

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
     * Optional<String> result = betaManagedAgentsSandboxSkill.accept(new BetaManagedAgentsSandboxSkill.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitSandboxPath(BetaManagedAgentsSandboxPathSkill sandboxPath) {
     *         return Optional.of(sandboxPath.toString());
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
            sandboxPath != null -> visitor.visitSandboxPath(sandboxPath)
            s3Mount != null -> visitor.visitS3Mount(s3Mount)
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
    fun validate(): BetaManagedAgentsSandboxSkill = apply {
        if (validated) {
            return@apply
        }

        when {
            sandboxPath != null -> sandboxPath.validate()
            s3Mount != null -> s3Mount.validate()
            else ->
                throw AnthropicInvalidDataException("Unknown BetaManagedAgentsSandboxSkill: $_json")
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
            sandboxPath != null -> sandboxPath.validity()
            s3Mount != null -> s3Mount.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsSandboxSkill &&
            sandboxPath == other.sandboxPath &&
            s3Mount == other.s3Mount
    }

    override fun hashCode(): Int = Objects.hash(sandboxPath, s3Mount)

    override fun toString(): String =
        when {
            sandboxPath != null -> "BetaManagedAgentsSandboxSkill{sandboxPath=$sandboxPath}"
            s3Mount != null -> "BetaManagedAgentsSandboxSkill{s3Mount=$s3Mount}"
            _json != null -> "BetaManagedAgentsSandboxSkill{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsSandboxSkill")
        }

    companion object {

        /** A folder in the session's sandbox that contains skills, as returned in API responses. */
        @JvmStatic
        fun ofSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathSkill) =
            BetaManagedAgentsSandboxSkill(sandboxPath = sandboxPath)

        /**
         * Returns an immutable instance of [BetaManagedAgentsSandboxSkill] whose [ofSandboxPath]
         * variant is built from the given required [path].
         */
        @JvmStatic
        fun ofSandboxPath(path: String) = ofSandboxPath(BetaManagedAgentsSandboxPathSkill.of(path))

        /** An S3 folder that contains skills, as returned in API responses. */
        @JvmStatic
        fun ofS3Mount(s3Mount: BetaManagedAgentsS3MountSkill) =
            BetaManagedAgentsSandboxSkill(s3Mount = s3Mount)
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsSandboxSkill] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** A folder in the session's sandbox that contains skills, as returned in API responses. */
        fun visitSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathSkill): T

        /** An S3 folder that contains skills, as returned in API responses. */
        fun visitS3Mount(s3Mount: BetaManagedAgentsS3MountSkill): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsSandboxSkill] to a value of type [T].
         *
         * An instance of [BetaManagedAgentsSandboxSkill] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaManagedAgentsSandboxSkill: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsSandboxSkill>(BetaManagedAgentsSandboxSkill::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaManagedAgentsSandboxSkill {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "sandbox_path" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsSandboxPathSkill>())
                        ?.let { BetaManagedAgentsSandboxSkill(sandboxPath = it, _json = json) }
                        ?: BetaManagedAgentsSandboxSkill(_json = json)
                }
                "s3_mount" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsS3MountSkill>())
                        ?.let { BetaManagedAgentsSandboxSkill(s3Mount = it, _json = json) }
                        ?: BetaManagedAgentsSandboxSkill(_json = json)
                }
            }

            return BetaManagedAgentsSandboxSkill(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsSandboxSkill>(BetaManagedAgentsSandboxSkill::class) {

        override fun serialize(
            value: BetaManagedAgentsSandboxSkill,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.sandboxPath != null -> generator.writeObject(value.sandboxPath)
                value.s3Mount != null -> generator.writeObject(value.s3Mount)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaManagedAgentsSandboxSkill")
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

            @JvmField val SANDBOX_PATH = Type(JsonField.of("sandbox_path"))

            @JvmField val S3_MOUNT = Type(JsonField.of("s3_mount"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "sandbox_path" -> SANDBOX_PATH
                    "s3_mount" -> S3_MOUNT
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            SANDBOX_PATH,
            S3_MOUNT,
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
            SANDBOX_PATH,
            S3_MOUNT,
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
                SANDBOX_PATH -> Value.SANDBOX_PATH
                S3_MOUNT -> Value.S3_MOUNT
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
                SANDBOX_PATH -> Known.SANDBOX_PATH
                S3_MOUNT -> Known.S3_MOUNT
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
