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

/**
 * A folder of skills for the session's sandbox. If the folder holds a `SKILL.md` file, it is one
 * skill. Otherwise, each direct subfolder that holds a `SKILL.md` file is a skill. The model gets a
 * list of the skills only if the session's agent has the `bash` tool enabled. The service runs a
 * fixed command in the sandbox to make the list, and it never asks the client to confirm that
 * command. If the `bash` tool's permission policy is `auto`, the list can be missing. Only the
 * settings on the session's agent count, and they apply to every agent in that agent's `multiagent`
 * roster. The list can also be missing when the sandbox is slow to start, or when those settings
 * change to allow it only after the session's first model request. Without the list of skills, the
 * model gets only the folder's path, and it must find the skills itself.
 */
@JsonDeserialize(using = BetaManagedAgentsSandboxSkillParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsSandboxSkillParams.Serializer::class)
class BetaManagedAgentsSandboxSkillParams
private constructor(
    private val sandboxPath: BetaManagedAgentsSandboxPathSkillParams? = null,
    private val s3Mount: BetaManagedAgentsS3MountSkillParams? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            sandboxPath != null -> Type.SANDBOX_PATH
            s3Mount != null -> Type.S3_MOUNT
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /**
     * A folder in the session's sandbox that contains skills. The session's agent must have the
     * `read` tool enabled.
     */
    fun sandboxPath(): Optional<BetaManagedAgentsSandboxPathSkillParams> =
        Optional.ofNullable(sandboxPath)

    /**
     * An S3 folder that contains skills. It is mounted read-only at `mount_path` each time the
     * session's sandbox starts. S3 folders and files must be turned on for your account (ask your
     * AWS contact), or any request that names this entry fails with a 400 error. The session's
     * `environment_id` must name an AgentCore Runtime on platform version V2, or an endpoint of
     * one, and that runtime's image must be able to mount S3 folders (the Claude Managed Agents for
     * Amazon Bedrock guide shows how to build one). Otherwise the create-session request fails with
     * a 400 error, or every start of the sandbox fails with `s3_mount_error`. The session's agent
     * must have the `read` tool enabled. The runtime's execution role must be able to list and read
     * the folder. That role is not the one in `execution_identity`.
     */
    fun s3Mount(): Optional<BetaManagedAgentsS3MountSkillParams> = Optional.ofNullable(s3Mount)

    fun isSandboxPath(): Boolean = sandboxPath != null

    fun isS3Mount(): Boolean = s3Mount != null

    /**
     * A folder in the session's sandbox that contains skills. The session's agent must have the
     * `read` tool enabled.
     */
    fun asSandboxPath(): BetaManagedAgentsSandboxPathSkillParams =
        sandboxPath.getOrThrow("sandboxPath")

    /**
     * An S3 folder that contains skills. It is mounted read-only at `mount_path` each time the
     * session's sandbox starts. S3 folders and files must be turned on for your account (ask your
     * AWS contact), or any request that names this entry fails with a 400 error. The session's
     * `environment_id` must name an AgentCore Runtime on platform version V2, or an endpoint of
     * one, and that runtime's image must be able to mount S3 folders (the Claude Managed Agents for
     * Amazon Bedrock guide shows how to build one). Otherwise the create-session request fails with
     * a 400 error, or every start of the sandbox fails with `s3_mount_error`. The session's agent
     * must have the `read` tool enabled. The runtime's execution role must be able to list and read
     * the folder. That role is not the one in `execution_identity`.
     */
    fun asS3Mount(): BetaManagedAgentsS3MountSkillParams = s3Mount.getOrThrow("s3Mount")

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
     * Optional<String> result = betaManagedAgentsSandboxSkillParams.accept(new BetaManagedAgentsSandboxSkillParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitSandboxPath(BetaManagedAgentsSandboxPathSkillParams sandboxPath) {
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
    fun validate(): BetaManagedAgentsSandboxSkillParams = apply {
        if (validated) {
            return@apply
        }

        when {
            sandboxPath != null -> sandboxPath.validate()
            s3Mount != null -> s3Mount.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsSandboxSkillParams: $_json"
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
            sandboxPath != null -> sandboxPath.validity()
            s3Mount != null -> s3Mount.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsSandboxSkillParams &&
            sandboxPath == other.sandboxPath &&
            s3Mount == other.s3Mount
    }

    override fun hashCode(): Int = Objects.hash(sandboxPath, s3Mount)

    override fun toString(): String =
        when {
            sandboxPath != null -> "BetaManagedAgentsSandboxSkillParams{sandboxPath=$sandboxPath}"
            s3Mount != null -> "BetaManagedAgentsSandboxSkillParams{s3Mount=$s3Mount}"
            _json != null -> "BetaManagedAgentsSandboxSkillParams{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsSandboxSkillParams")
        }

    companion object {

        /**
         * A folder in the session's sandbox that contains skills. The session's agent must have the
         * `read` tool enabled.
         */
        @JvmStatic
        fun ofSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathSkillParams) =
            BetaManagedAgentsSandboxSkillParams(sandboxPath = sandboxPath)

        /**
         * Returns an immutable instance of [BetaManagedAgentsSandboxSkillParams] whose
         * [ofSandboxPath] variant is built from the given required [path].
         */
        @JvmStatic
        fun ofSandboxPath(path: String) =
            ofSandboxPath(BetaManagedAgentsSandboxPathSkillParams.of(path))

        /**
         * An S3 folder that contains skills. It is mounted read-only at `mount_path` each time the
         * session's sandbox starts. S3 folders and files must be turned on for your account (ask
         * your AWS contact), or any request that names this entry fails with a 400 error. The
         * session's `environment_id` must name an AgentCore Runtime on platform version V2, or an
         * endpoint of one, and that runtime's image must be able to mount S3 folders (the Claude
         * Managed Agents for Amazon Bedrock guide shows how to build one). Otherwise the
         * create-session request fails with a 400 error, or every start of the sandbox fails with
         * `s3_mount_error`. The session's agent must have the `read` tool enabled. The runtime's
         * execution role must be able to list and read the folder. That role is not the one in
         * `execution_identity`.
         */
        @JvmStatic
        fun ofS3Mount(s3Mount: BetaManagedAgentsS3MountSkillParams) =
            BetaManagedAgentsSandboxSkillParams(s3Mount = s3Mount)
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsSandboxSkillParams] to
     * a value of type [T].
     */
    interface Visitor<out T> {

        /**
         * A folder in the session's sandbox that contains skills. The session's agent must have the
         * `read` tool enabled.
         */
        fun visitSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathSkillParams): T

        /**
         * An S3 folder that contains skills. It is mounted read-only at `mount_path` each time the
         * session's sandbox starts. S3 folders and files must be turned on for your account (ask
         * your AWS contact), or any request that names this entry fails with a 400 error. The
         * session's `environment_id` must name an AgentCore Runtime on platform version V2, or an
         * endpoint of one, and that runtime's image must be able to mount S3 folders (the Claude
         * Managed Agents for Amazon Bedrock guide shows how to build one). Otherwise the
         * create-session request fails with a 400 error, or every start of the sandbox fails with
         * `s3_mount_error`. The session's agent must have the `read` tool enabled. The runtime's
         * execution role must be able to list and read the folder. That role is not the one in
         * `execution_identity`.
         */
        fun visitS3Mount(s3Mount: BetaManagedAgentsS3MountSkillParams): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsSandboxSkillParams] to a value of type [T].
         *
         * An instance of [BetaManagedAgentsSandboxSkillParams] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsSandboxSkillParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsSandboxSkillParams>(
            BetaManagedAgentsSandboxSkillParams::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaManagedAgentsSandboxSkillParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "sandbox_path" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSandboxPathSkillParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsSandboxSkillParams(sandboxPath = it, _json = json)
                        } ?: BetaManagedAgentsSandboxSkillParams(_json = json)
                }
                "s3_mount" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsS3MountSkillParams>(),
                        )
                        ?.let { BetaManagedAgentsSandboxSkillParams(s3Mount = it, _json = json) }
                        ?: BetaManagedAgentsSandboxSkillParams(_json = json)
                }
            }

            return BetaManagedAgentsSandboxSkillParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsSandboxSkillParams>(
            BetaManagedAgentsSandboxSkillParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsSandboxSkillParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.sandboxPath != null -> generator.writeObject(value.sandboxPath)
                value.s3Mount != null -> generator.writeObject(value.s3Mount)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaManagedAgentsSandboxSkillParams")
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
