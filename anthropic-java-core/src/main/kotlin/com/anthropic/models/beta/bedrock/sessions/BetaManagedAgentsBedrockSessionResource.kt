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
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A resource of a session's sandbox on Amazon Bedrock, as returned in API responses. */
@JsonDeserialize(using = BetaManagedAgentsBedrockSessionResource.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockSessionResource.Serializer::class)
class BetaManagedAgentsBedrockSessionResource
private constructor(
    private val memoryStore: BetaManagedAgentsBedrockMemoryStoreResource? = null,
    private val s3Mount: BetaManagedAgentsS3MountResource? = null,
    private val s3Object: BetaManagedAgentsS3ObjectResource? = null,
    private val sandboxPath: BetaManagedAgentsSandboxPathResource? = null,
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

    fun id(): String =
        when {
            memoryStore != null -> memoryStore.id()
            s3Mount != null -> s3Mount.id()
            s3Object != null -> s3Object.id()
            sandboxPath != null -> sandboxPath.id()
            else -> _json.getProperty<String>("id").getRequired("id")
        }

    fun createdAt(): OffsetDateTime =
        when {
            memoryStore != null -> memoryStore.createdAt()
            s3Mount != null -> s3Mount.createdAt()
            s3Object != null -> s3Object.createdAt()
            sandboxPath != null -> sandboxPath.createdAt()
            else -> _json.getProperty<OffsetDateTime>("created_at").getRequired("created_at")
        }

    fun description(): Optional<String> =
        when {
            memoryStore != null -> Optional.of(memoryStore.description())
            s3Mount != null -> s3Mount.description()
            s3Object != null -> s3Object.description()
            sandboxPath != null -> sandboxPath.description()
            else -> _json.getProperty<String>("description").asKnown()
        }

    fun instructions(): Optional<String> =
        when {
            memoryStore != null -> memoryStore.instructions()
            s3Mount != null -> s3Mount.instructions()
            s3Object != null -> s3Object.instructions()
            sandboxPath != null -> sandboxPath.instructions()
            else -> _json.getProperty<String>("instructions").asKnown()
        }

    fun updatedAt(): OffsetDateTime =
        when {
            memoryStore != null -> memoryStore.updatedAt()
            s3Mount != null -> s3Mount.updatedAt()
            s3Object != null -> s3Object.updatedAt()
            sandboxPath != null -> sandboxPath.updatedAt()
            else -> _json.getProperty<OffsetDateTime>("updated_at").getRequired("updated_at")
        }

    fun isOutput(): Optional<Boolean> =
        when {
            memoryStore != null -> Optional.empty()
            s3Mount != null -> Optional.of(s3Mount.isOutput())
            s3Object != null -> Optional.empty()
            sandboxPath != null -> Optional.of(sandboxPath.isOutput())
            else -> _json.getProperty<Boolean>("is_output").asKnown()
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

    /**
     * A memory store attached to an agent session on Amazon Bedrock. `name` and `description` are
     * copied from the memory store when the session is created.
     */
    fun memoryStore(): Optional<BetaManagedAgentsBedrockMemoryStoreResource> =
        Optional.ofNullable(memoryStore)

    /** An S3 folder mounted into the session's sandbox. */
    fun s3Mount(): Optional<BetaManagedAgentsS3MountResource> = Optional.ofNullable(s3Mount)

    /** One S3 object copied into the session's sandbox. */
    fun s3Object(): Optional<BetaManagedAgentsS3ObjectResource> = Optional.ofNullable(s3Object)

    /** A folder or file that the session's sandbox already holds. */
    fun sandboxPath(): Optional<BetaManagedAgentsSandboxPathResource> =
        Optional.ofNullable(sandboxPath)

    fun isMemoryStore(): Boolean = memoryStore != null

    fun isS3Mount(): Boolean = s3Mount != null

    fun isS3Object(): Boolean = s3Object != null

    fun isSandboxPath(): Boolean = sandboxPath != null

    /**
     * A memory store attached to an agent session on Amazon Bedrock. `name` and `description` are
     * copied from the memory store when the session is created.
     */
    fun asMemoryStore(): BetaManagedAgentsBedrockMemoryStoreResource =
        memoryStore.getOrThrow("memoryStore")

    /** An S3 folder mounted into the session's sandbox. */
    fun asS3Mount(): BetaManagedAgentsS3MountResource = s3Mount.getOrThrow("s3Mount")

    /** One S3 object copied into the session's sandbox. */
    fun asS3Object(): BetaManagedAgentsS3ObjectResource = s3Object.getOrThrow("s3Object")

    /** A folder or file that the session's sandbox already holds. */
    fun asSandboxPath(): BetaManagedAgentsSandboxPathResource =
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
     * Optional<String> result = betaManagedAgentsBedrockSessionResource.accept(new BetaManagedAgentsBedrockSessionResource.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitMemoryStore(BetaManagedAgentsBedrockMemoryStoreResource memoryStore) {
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
    fun validate(): BetaManagedAgentsBedrockSessionResource = apply {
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
                    "Unknown BetaManagedAgentsBedrockSessionResource: $_json"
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

        return other is BetaManagedAgentsBedrockSessionResource &&
            memoryStore == other.memoryStore &&
            s3Mount == other.s3Mount &&
            s3Object == other.s3Object &&
            sandboxPath == other.sandboxPath
    }

    override fun hashCode(): Int = Objects.hash(memoryStore, s3Mount, s3Object, sandboxPath)

    override fun toString(): String =
        when {
            memoryStore != null ->
                "BetaManagedAgentsBedrockSessionResource{memoryStore=$memoryStore}"
            s3Mount != null -> "BetaManagedAgentsBedrockSessionResource{s3Mount=$s3Mount}"
            s3Object != null -> "BetaManagedAgentsBedrockSessionResource{s3Object=$s3Object}"
            sandboxPath != null ->
                "BetaManagedAgentsBedrockSessionResource{sandboxPath=$sandboxPath}"
            _json != null -> "BetaManagedAgentsBedrockSessionResource{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockSessionResource")
        }

    companion object {

        /**
         * A memory store attached to an agent session on Amazon Bedrock. `name` and `description`
         * are copied from the memory store when the session is created.
         */
        @JvmStatic
        fun ofMemoryStore(memoryStore: BetaManagedAgentsBedrockMemoryStoreResource) =
            BetaManagedAgentsBedrockSessionResource(memoryStore = memoryStore)

        /** An S3 folder mounted into the session's sandbox. */
        @JvmStatic
        fun ofS3Mount(s3Mount: BetaManagedAgentsS3MountResource) =
            BetaManagedAgentsBedrockSessionResource(s3Mount = s3Mount)

        /** One S3 object copied into the session's sandbox. */
        @JvmStatic
        fun ofS3Object(s3Object: BetaManagedAgentsS3ObjectResource) =
            BetaManagedAgentsBedrockSessionResource(s3Object = s3Object)

        /** A folder or file that the session's sandbox already holds. */
        @JvmStatic
        fun ofSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathResource) =
            BetaManagedAgentsBedrockSessionResource(sandboxPath = sandboxPath)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsBedrockSessionResource] to a value of type [T].
     */
    interface Visitor<out T> {

        /**
         * A memory store attached to an agent session on Amazon Bedrock. `name` and `description`
         * are copied from the memory store when the session is created.
         */
        fun visitMemoryStore(memoryStore: BetaManagedAgentsBedrockMemoryStoreResource): T

        /** An S3 folder mounted into the session's sandbox. */
        fun visitS3Mount(s3Mount: BetaManagedAgentsS3MountResource): T

        /** One S3 object copied into the session's sandbox. */
        fun visitS3Object(s3Object: BetaManagedAgentsS3ObjectResource): T

        /** A folder or file that the session's sandbox already holds. */
        fun visitSandboxPath(sandboxPath: BetaManagedAgentsSandboxPathResource): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockSessionResource] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsBedrockSessionResource] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockSessionResource: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockSessionResource>(
            BetaManagedAgentsBedrockSessionResource::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockSessionResource {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "memory_store" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockMemoryStoreResource>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResource(memoryStore = it, _json = json)
                        } ?: BetaManagedAgentsBedrockSessionResource(_json = json)
                }
                "s3_mount" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsS3MountResource>())
                        ?.let {
                            BetaManagedAgentsBedrockSessionResource(s3Mount = it, _json = json)
                        } ?: BetaManagedAgentsBedrockSessionResource(_json = json)
                }
                "s3_object" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsS3ObjectResource>())
                        ?.let {
                            BetaManagedAgentsBedrockSessionResource(s3Object = it, _json = json)
                        } ?: BetaManagedAgentsBedrockSessionResource(_json = json)
                }
                "sandbox_path" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSandboxPathResource>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockSessionResource(sandboxPath = it, _json = json)
                        } ?: BetaManagedAgentsBedrockSessionResource(_json = json)
                }
            }

            return BetaManagedAgentsBedrockSessionResource(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockSessionResource>(
            BetaManagedAgentsBedrockSessionResource::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockSessionResource,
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
                    throw IllegalStateException("Invalid BetaManagedAgentsBedrockSessionResource")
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
