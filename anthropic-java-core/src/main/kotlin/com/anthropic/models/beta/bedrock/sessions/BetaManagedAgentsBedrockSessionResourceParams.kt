package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.BetaManagedAgentsMemoryStoreResourceParam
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
 * A resource for a session's sandbox on Amazon Bedrock. With any type but `memory_store`, the
 * session's agent must have the `read` tool enabled, or the create-session request fails with a 400
 * error.
 */
@JsonDeserialize(using = BetaManagedAgentsBedrockSessionResourceParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockSessionResourceParams.Serializer::class)
class BetaManagedAgentsBedrockSessionResourceParams
private constructor(
    private val memoryStore: BetaManagedAgentsMemoryStoreResourceParam? = null,
    private val s3Mount: BetaManagedAgentsS3MountResourceParams? = null,
    private val s3Object: BetaManagedAgentsS3ObjectResourceParams? = null,
    private val sandboxPath: BetaManagedAgentsSandboxPathResourceParams? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            memoryStore != null -> Type.MEMORY_STORE
            s3Mount != null -> Type.S3_MOUNT
            s3Object != null -> Type.S3_OBJECT
            sandboxPath != null -> Type.SANDBOX_PATH
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun instructions(): Optional<String> =
        when {
            memoryStore != null -> memoryStore.instructions()
            s3Mount != null -> s3Mount.instructions()
            s3Object != null -> s3Object.instructions()
            sandboxPath != null -> sandboxPath.instructions()
            else -> _json.getProperty<String>("instructions").asKnown()
        }

    fun mountPath(): Optional<String> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> Optional.of(s3Mount.mountPath())
            s3Object != null -> Optional.of(s3Object.mountPath())
            sandboxPath != null -> Optional.empty()
            else -> _json.getProperty<String>("mount_path").asKnown()
        }

    fun region(): Optional<String> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> Optional.of(s3Mount.region())
            s3Object != null -> Optional.of(s3Object.region())
            sandboxPath != null -> Optional.empty()
            else -> _json.getProperty<String>("region").asKnown()
        }

    fun s3Uri(): Optional<String> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> Optional.of(s3Mount.s3Uri())
            s3Object != null -> Optional.of(s3Object.s3Uri())
            sandboxPath != null -> Optional.empty()
            else -> _json.getProperty<String>("s3_uri").asKnown()
        }

    fun description(): Optional<String> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> s3Mount.description()
            s3Object != null -> s3Object.description()
            sandboxPath != null -> sandboxPath.description()
            else -> _json.getProperty<String>("description").asKnown()
        }

    fun isOutput(): Optional<Boolean> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> s3Mount.isOutput()
            s3Object != null -> Optional.empty()
            sandboxPath != null -> sandboxPath.isOutput()
            else -> _json.getProperty<Boolean>("is_output").asKnown()
        }

    /** Parameters for attaching a memory store to an agent session. */
    fun memoryStore(): Optional<BetaManagedAgentsMemoryStoreResourceParam> =
        Optional.ofNullable(memoryStore)

    /**
     * An S3 folder to mount into the session's sandbox. It is mounted each time the sandbox starts.
     * S3 folders and files must be turned on for your account (ask your AWS contact), or the
     * create-session request fails with a 400 error. The session's `environment_id` must name an
     * AgentCore Runtime on platform version V2, or an endpoint of one, and that runtime's image
     * must be able to mount S3 folders (the Claude Managed Agents for Amazon Bedrock guide shows
     * how to build one). Otherwise the create-session request fails with a 400 error, or every
     * start of the sandbox fails with `s3_mount_error`. The session's agent must have the `read`
     * tool enabled.
     */
    fun s3Mount(): Optional<BetaManagedAgentsS3MountResourceParams> = Optional.ofNullable(s3Mount)

    /**
     * One S3 object to copy into the session's sandbox. It is copied when the sandbox first starts,
     * and again at a later start only if the copy is gone. To keep a changed file, have the agent
     * save it in an `s3_mount` folder mounted `read_write`. An object can be up to 100 MB, and the
     * objects of one session up to 250 MB in all, where 1 MB is 1,000,000 bytes. S3 folders and
     * files must be turned on for your account (ask your AWS contact), or the create-session
     * request fails with a 400 error. The session's `environment_id` must name an AgentCore Runtime
     * on platform version V2, or an endpoint of one, and that runtime's image must be able to mount
     * S3 folders (the Claude Managed Agents for Amazon Bedrock guide shows how to build one).
     * Otherwise the create-session request fails with a 400 error, or every start of the sandbox
     * fails with `s3_copy_error`. The session's agent must have the `read` tool enabled. The
     * runtime's execution role must be able to read the object. That role is not the one in
     * `execution_identity`.
     */
    fun s3Object(): Optional<BetaManagedAgentsS3ObjectResourceParams> =
        Optional.ofNullable(s3Object)

    /**
     * A folder or file that the session's sandbox already holds. Nothing is mounted, and the path
     * is not checked to exist. The session's agent must have the `read` tool enabled.
     */
    fun sandboxPath(): Optional<BetaManagedAgentsSandboxPathResourceParams> =
        Optional.ofNullable(sandboxPath)

    fun isMemoryStore(): Boolean = memoryStore != null

    fun isS3Mount(): Boolean = s3Mount != null

    fun isS3Object(): Boolean = s3Object != null

    fun isSandboxPath(): Boolean = sandboxPath != null

    /** Parameters for attaching a memory store to an agent session. */
    fun asMemoryStore(): BetaManagedAgentsMemoryStoreResourceParam =
        memoryStore.getOrThrow("memoryStore")

    /**
     * An S3 folder to mount into the session's sandbox. It is mounted each time the sandbox starts.
     * S3 folders and files must be turned on for your account (ask your AWS contact), or the
     * create-session request fails with a 400 error. The session's `environment_id` must name an
     * AgentCore Runtime on platform version V2, or an endpoint of one, and that runtime's image
     * must be able to mount S3 folders (the Claude Managed Agents for Amazon Bedrock guide shows
     * how to build one). Otherwise the create-session request fails with a 400 error, or every
     * start of the sandbox fails with `s3_mount_error`. The session's agent must have the `read`
     * tool enabled.
     */
    fun asS3Mount(): BetaManagedAgentsS3MountResourceParams = s3Mount.getOrThrow("s3Mount")

    /**
     * One S3 object to copy into the session's sandbox. It is copied when the sandbox first starts,
     * and again at a later start only if the copy is gone. To keep a changed file, have the agent
     * save it in an `s3_mount` folder mounted `read_write`. An object can be up to 100 MB, and the
     * objects of one session up to 250 MB in all, where 1 MB is 1,000,000 bytes. S3 folders and
     * files must be turned on for your account (ask your AWS contact), or the create-session
     * request fails with a 400 error. The session's `environment_id` must name an AgentCore Runtime
     * on platform version V2, or an endpoint of one, and that runtime's image must be able to mount
     * S3 folders (the Claude Managed Agents for Amazon Bedrock guide shows how to build one).
     * Otherwise the create-session request fails with a 400 error, or every start of the sandbox
     * fails with `s3_copy_error`. The session's agent must have the `read` tool enabled. The
     * runtime's execution role must be able to read the object. That role is not the one in
     * `execution_identity`.
     */
    fun asS3Object(): BetaManagedAgentsS3ObjectResourceParams = s3Object.getOrThrow("s3Object")

    /**
     * A folder or file that the session's sandbox already holds. Nothing is mounted, and the path
     * is not checked to exist. The session's agent must have the `read` tool enabled.
     */
    fun asSandboxPath(): BetaManagedAgentsSandboxPathResourceParams =
        sandboxPath.getOrThrow("sandboxPath")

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
     * Optional<String> result = betaManagedAgentsBedrockSessionResourceParams.accept(new BetaManagedAgentsBedrockSessionResourceParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitMemoryStore(BetaManagedAgentsMemoryStoreResourceParam memoryStore) {
     *         return Optional.of(memoryStore.toString());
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
            memoryStore != null -> visitor.visitMemoryStore(memoryStore)
            s3Mount != null -> visitor.visitS3Mount(s3Mount)
            s3Object != null -> visitor.visitS3Object(s3Object)
            sandboxPath != null -> visitor.visitSandboxPath(sandboxPath)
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
    fun validate(): BetaManagedAgentsBedrockSessionResourceParams = apply {
        if (validated) {
            return@apply
        }

        when {
            memoryStore != null -> memoryStore.validate()
            s3Mount != null -> s3Mount.validate()
            s3Object != null -> s3Object.validate()
            sandboxPath != null -> sandboxPath.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockSessionResourceParams: $_json"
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
            memoryStore != null -> memoryStore.validity()
            s3Mount != null -> s3Mount.validity()
            s3Object != null -> s3Object.validity()
            sandboxPath != null -> sandboxPath.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSessionResourceParams &&
            memoryStore == other.memoryStore &&
            s3Mount == other.s3Mount &&
            s3Object == other.s3Object &&
            sandboxPath == other.sandboxPath
    }

    override fun hashCode(): Int = Objects.hash(memoryStore, s3Mount, s3Object, sandboxPath)

    override fun toString(): String =
        when {
            memoryStore != null ->
                "BetaManagedAgentsBedrockSessionResourceParams{memoryStore=$memoryStore}"
            s3Mount != null -> "BetaManagedAgentsBedrockSessionResourceParams{s3Mount=$s3Mount}"
            s3Object != null -> "BetaManagedAgentsBedrockSessionResourceParams{s3Object=$s3Object}"
            sandboxPath != null ->
                "BetaManagedAgentsBedrockSessionResourceParams{sandboxPath=$sandboxPath}"
            _json != null -> "BetaManagedAgentsBedrockSessionResourceParams{_unknown=$_json}"
            else ->
                throw IllegalStateException("Invalid BetaManagedAgentsBedrockSessionResourceParams")
        }

    companion object {

        /** Parameters for attaching a memory store to an agent session. */
        @JvmStatic
        fun ofMemoryStore(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) =
            BetaManagedAgentsBedrockSessionResourceParams(memoryStore = memoryStore)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionResourceParams] whose
         * [ofMemoryStore] variant is built from the given required [memoryStoreId].
         */
        @JvmStatic
        fun ofMemoryStore(memoryStoreId: String) =
            ofMemoryStore(BetaManagedAgentsMemoryStoreResourceParam.of(memoryStoreId))

        /**
         * An S3 folder to mount into the session's sandbox. It is mounted each time the sandbox
         * starts. S3 folders and files must be turned on for your account (ask your AWS contact),
         * or the create-session request fails with a 400 error. The session's `environment_id` must
         * name an AgentCore Runtime on platform version V2, or an endpoint of one, and that
         * runtime's image must be able to mount S3 folders (the Claude Managed Agents for Amazon
         * Bedrock guide shows how to build one). Otherwise the create-session request fails with a
         * 400 error, or every start of the sandbox fails with `s3_mount_error`. The session's agent
         * must have the `read` tool enabled.
         */
        @JvmStatic
        fun ofS3Mount(s3Mount: BetaManagedAgentsS3MountResourceParams) =
            BetaManagedAgentsBedrockSessionResourceParams(s3Mount = s3Mount)

        /**
         * One S3 object to copy into the session's sandbox. It is copied when the sandbox first
         * starts, and again at a later start only if the copy is gone. To keep a changed file, have
         * the agent save it in an `s3_mount` folder mounted `read_write`. An object can be up to
         * 100 MB, and the objects of one session up to 250 MB in all, where 1 MB is 1,000,000
         * bytes. S3 folders and files must be turned on for your account (ask your AWS contact), or
         * the create-session request fails with a 400 error. The session's `environment_id` must
         * name an AgentCore Runtime on platform version V2, or an endpoint of one, and that
         * runtime's image must be able to mount S3 folders (the Claude Managed Agents for Amazon
         * Bedrock guide shows how to build one). Otherwise the create-session request fails with a
         * 400 error, or every start of the sandbox fails with `s3_copy_error`. The session's agent
         * must have the `read` tool enabled. The runtime's execution role must be able to read the
         * object. That role is not the one in `execution_identity`.
         */
        @JvmStatic
        fun ofS3Object(s3Object: BetaManagedAgentsS3ObjectResourceParams) =
            BetaManagedAgentsBedrockSessionResourceParams(s3Object = s3Object)

        /**
         * A folder or file that the session's sandbox already holds. Nothing is mounted, and the
         * path is not checked to exist. The session's agent must have the `read` tool enabled.
         */
        @JvmStatic
        fun ofSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathResourceParams) =
            BetaManagedAgentsBedrockSessionResourceParams(sandboxPath = sandboxPath)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionResourceParams] whose
         * [ofSandboxPath] variant is built from the given required [path].
         */
        @JvmStatic
        fun ofSandboxPath(path: String) =
            ofSandboxPath(BetaManagedAgentsSandboxPathResourceParams.of(path))
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsBedrockSessionResourceParams] to a value of type [T].
     */
    interface Visitor<out T> {

        /** Parameters for attaching a memory store to an agent session. */
        fun visitMemoryStore(memoryStore: BetaManagedAgentsMemoryStoreResourceParam): T

        /**
         * An S3 folder to mount into the session's sandbox. It is mounted each time the sandbox
         * starts. S3 folders and files must be turned on for your account (ask your AWS contact),
         * or the create-session request fails with a 400 error. The session's `environment_id` must
         * name an AgentCore Runtime on platform version V2, or an endpoint of one, and that
         * runtime's image must be able to mount S3 folders (the Claude Managed Agents for Amazon
         * Bedrock guide shows how to build one). Otherwise the create-session request fails with a
         * 400 error, or every start of the sandbox fails with `s3_mount_error`. The session's agent
         * must have the `read` tool enabled.
         */
        fun visitS3Mount(s3Mount: BetaManagedAgentsS3MountResourceParams): T

        /**
         * One S3 object to copy into the session's sandbox. It is copied when the sandbox first
         * starts, and again at a later start only if the copy is gone. To keep a changed file, have
         * the agent save it in an `s3_mount` folder mounted `read_write`. An object can be up to
         * 100 MB, and the objects of one session up to 250 MB in all, where 1 MB is 1,000,000
         * bytes. S3 folders and files must be turned on for your account (ask your AWS contact), or
         * the create-session request fails with a 400 error. The session's `environment_id` must
         * name an AgentCore Runtime on platform version V2, or an endpoint of one, and that
         * runtime's image must be able to mount S3 folders (the Claude Managed Agents for Amazon
         * Bedrock guide shows how to build one). Otherwise the create-session request fails with a
         * 400 error, or every start of the sandbox fails with `s3_copy_error`. The session's agent
         * must have the `read` tool enabled. The runtime's execution role must be able to read the
         * object. That role is not the one in `execution_identity`.
         */
        fun visitS3Object(s3Object: BetaManagedAgentsS3ObjectResourceParams): T

        /**
         * A folder or file that the session's sandbox already holds. Nothing is mounted, and the
         * path is not checked to exist. The session's agent must have the `read` tool enabled.
         */
        fun visitSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathResourceParams): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockSessionResourceParams] to a value of
         * type [T].
         *
         * An instance of [BetaManagedAgentsBedrockSessionResourceParams] can contain an unknown
         * variant if it was deserialized from data that doesn't match any known variant. For
         * example, if the SDK is on an older version than the API, then the API may respond with
         * new variants that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockSessionResourceParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockSessionResourceParams>(
            BetaManagedAgentsBedrockSessionResourceParams::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockSessionResourceParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "memory_store" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsMemoryStoreResourceParam>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResourceParams(
                                memoryStore = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockSessionResourceParams(_json = json)
                }
                "s3_mount" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsS3MountResourceParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResourceParams(
                                s3Mount = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockSessionResourceParams(_json = json)
                }
                "s3_object" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsS3ObjectResourceParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResourceParams(
                                s3Object = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockSessionResourceParams(_json = json)
                }
                "sandbox_path" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSandboxPathResourceParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResourceParams(
                                sandboxPath = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockSessionResourceParams(_json = json)
                }
            }

            return BetaManagedAgentsBedrockSessionResourceParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockSessionResourceParams>(
            BetaManagedAgentsBedrockSessionResourceParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockSessionResourceParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.memoryStore != null -> generator.writeObject(value.memoryStore)
                value.s3Mount != null -> generator.writeObject(value.s3Mount)
                value.s3Object != null -> generator.writeObject(value.s3Object)
                value.sandboxPath != null -> generator.writeObject(value.sandboxPath)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException(
                        "Invalid BetaManagedAgentsBedrockSessionResourceParams"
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

            @JvmField val MEMORY_STORE = Type(JsonField.of("memory_store"))

            @JvmField val S3_MOUNT = Type(JsonField.of("s3_mount"))

            @JvmField val S3_OBJECT = Type(JsonField.of("s3_object"))

            @JvmField val SANDBOX_PATH = Type(JsonField.of("sandbox_path"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "memory_store" -> MEMORY_STORE
                    "s3_mount" -> S3_MOUNT
                    "s3_object" -> S3_OBJECT
                    "sandbox_path" -> SANDBOX_PATH
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            MEMORY_STORE,
            S3_MOUNT,
            S3_OBJECT,
            SANDBOX_PATH,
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
            MEMORY_STORE,
            S3_MOUNT,
            S3_OBJECT,
            SANDBOX_PATH,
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
                MEMORY_STORE -> Value.MEMORY_STORE
                S3_MOUNT -> Value.S3_MOUNT
                S3_OBJECT -> Value.S3_OBJECT
                SANDBOX_PATH -> Value.SANDBOX_PATH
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
                MEMORY_STORE -> Known.MEMORY_STORE
                S3_MOUNT -> Known.S3_MOUNT
                S3_OBJECT -> Known.S3_OBJECT
                SANDBOX_PATH -> Known.SANDBOX_PATH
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
