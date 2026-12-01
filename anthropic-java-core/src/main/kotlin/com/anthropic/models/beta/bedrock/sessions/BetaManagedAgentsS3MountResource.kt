package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** An S3 folder mounted into the session's sandbox. */
class BetaManagedAgentsS3MountResource
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val instructions: JsonField<String>,
    private val isOutput: JsonField<Boolean>,
    private val mountAs: JsonField<MountAs>,
    private val mountPath: JsonField<String>,
    private val region: JsonField<String>,
    private val s3Uri: JsonField<String>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_output") @ExcludeMissing isOutput: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("mount_as") @ExcludeMissing mountAs: JsonField<MountAs> = JsonMissing.of(),
        @JsonProperty("mount_path") @ExcludeMissing mountPath: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("s3_uri") @ExcludeMissing s3Uri: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        description,
        instructions,
        isOutput,
        mountAs,
        mountPath,
        region,
        s3Uri,
        type,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * Unique identifier of the resource.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * When the resource was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * What the folder holds. Null if unset.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * How the agent should use the folder. Null if unset.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = instructions.getOptional("instructions")

    /**
     * Whether the agent writes finished work here.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isOutput(): Boolean = isOutput.getRequired("is_output")

    /**
     * The mode the folder is mounted in each time the sandbox starts, as set when the session was
     * created. It does not report the folder's current mode.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mountAs(): MountAs = mountAs.getRequired("mount_as")

    /**
     * Where the folder is mounted in the sandbox.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mountPath(): String = mountPath.getRequired("mount_path")

    /**
     * AWS Region of the bucket.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun region(): String = region.getRequired("region")

    /**
     * The S3 folder, with `{session_id}` filled in and exactly one trailing `/`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun s3Uri(): String = s3Uri.getRequired("s3_uri")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("s3_mount")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When the resource was last updated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [isOutput].
     *
     * Unlike [isOutput], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_output") @ExcludeMissing fun _isOutput(): JsonField<Boolean> = isOutput

    /**
     * Returns the raw JSON value of [mountAs].
     *
     * Unlike [mountAs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mount_as") @ExcludeMissing fun _mountAs(): JsonField<MountAs> = mountAs

    /**
     * Returns the raw JSON value of [mountPath].
     *
     * Unlike [mountPath], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mount_path") @ExcludeMissing fun _mountPath(): JsonField<String> = mountPath

    /**
     * Returns the raw JSON value of [region].
     *
     * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

    /**
     * Returns the raw JSON value of [s3Uri].
     *
     * Unlike [s3Uri], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("s3_uri") @ExcludeMissing fun _s3Uri(): JsonField<String> = s3Uri

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaManagedAgentsS3MountResource].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .description()
         * .instructions()
         * .isOutput()
         * .mountAs()
         * .mountPath()
         * .region()
         * .s3Uri()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsS3MountResource]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var description: JsonField<String>? = null
        private var instructions: JsonField<String>? = null
        private var isOutput: JsonField<Boolean>? = null
        private var mountAs: JsonField<MountAs>? = null
        private var mountPath: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var s3Uri: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("s3_mount")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsS3MountResource: BetaManagedAgentsS3MountResource) =
            apply {
                id = betaManagedAgentsS3MountResource.id
                createdAt = betaManagedAgentsS3MountResource.createdAt
                description = betaManagedAgentsS3MountResource.description
                instructions = betaManagedAgentsS3MountResource.instructions
                isOutput = betaManagedAgentsS3MountResource.isOutput
                mountAs = betaManagedAgentsS3MountResource.mountAs
                mountPath = betaManagedAgentsS3MountResource.mountPath
                region = betaManagedAgentsS3MountResource.region
                s3Uri = betaManagedAgentsS3MountResource.s3Uri
                type = betaManagedAgentsS3MountResource.type
                updatedAt = betaManagedAgentsS3MountResource.updatedAt
                additionalProperties =
                    betaManagedAgentsS3MountResource.additionalProperties.toMutableMap()
            }

        /** Unique identifier of the resource. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** When the resource was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** What the folder holds. Null if unset. */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** How the agent should use the folder. Null if unset. */
        fun instructions(instructions: String?) = instructions(JsonField.ofNullable(instructions))

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /** Whether the agent writes finished work here. */
        fun isOutput(isOutput: Boolean) = isOutput(JsonField.of(isOutput))

        /**
         * Sets [Builder.isOutput] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOutput] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isOutput(isOutput: JsonField<Boolean>) = apply { this.isOutput = isOutput }

        /**
         * The mode the folder is mounted in each time the sandbox starts, as set when the session
         * was created. It does not report the folder's current mode.
         */
        fun mountAs(mountAs: MountAs) = mountAs(JsonField.of(mountAs))

        /**
         * Sets [Builder.mountAs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mountAs] with a well-typed [MountAs] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun mountAs(mountAs: JsonField<MountAs>) = apply { this.mountAs = mountAs }

        /** Where the folder is mounted in the sandbox. */
        fun mountPath(mountPath: String) = mountPath(JsonField.of(mountPath))

        /**
         * Sets [Builder.mountPath] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mountPath] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mountPath(mountPath: JsonField<String>) = apply { this.mountPath = mountPath }

        /** AWS Region of the bucket. */
        fun region(region: String) = region(JsonField.of(region))

        /**
         * Sets [Builder.region] to an arbitrary JSON value.
         *
         * You should usually call [Builder.region] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun region(region: JsonField<String>) = apply { this.region = region }

        /** The S3 folder, with `{session_id}` filled in and exactly one trailing `/`. */
        fun s3Uri(s3Uri: String) = s3Uri(JsonField.of(s3Uri))

        /**
         * Sets [Builder.s3Uri] to an arbitrary JSON value.
         *
         * You should usually call [Builder.s3Uri] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun s3Uri(s3Uri: JsonField<String>) = apply { this.s3Uri = s3Uri }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("s3_mount")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** When the resource was last updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [BetaManagedAgentsS3MountResource].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .description()
         * .instructions()
         * .isOutput()
         * .mountAs()
         * .mountPath()
         * .region()
         * .s3Uri()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsS3MountResource =
            BetaManagedAgentsS3MountResource(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("description", description),
                checkRequired("instructions", instructions),
                checkRequired("isOutput", isOutput),
                checkRequired("mountAs", mountAs),
                checkRequired("mountPath", mountPath),
                checkRequired("region", region),
                checkRequired("s3Uri", s3Uri),
                type,
                checkRequired("updatedAt", updatedAt),
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): BetaManagedAgentsS3MountResource = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        description()
        instructions()
        isOutput()
        mountAs().validate()
        mountPath()
        region()
        s3Uri()
        _type().let {
            if (it != JsonValue.from("s3_mount")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (if (isOutput.asKnown().isPresent) 1 else 0) +
            (mountAs.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mountPath.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (s3Uri.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("s3_mount")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /**
     * The mode the folder is mounted in each time the sandbox starts, as set when the session was
     * created. It does not report the folder's current mode.
     */
    class MountAs private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val READ_WRITE = MountAs(JsonField.of("read_write"))

            @JvmField val READ_ONLY = MountAs(JsonField.of("read_only"))

            @JvmStatic
            fun of(value: String): MountAs =
                // Intern known values so `==` works
                when (value) {
                    "read_write" -> READ_WRITE
                    "read_only" -> READ_ONLY
                    else -> MountAs(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): MountAs =
                value.asString().getOrNull()?.let { of(it) } ?: MountAs(value)
        }

        /** An enum containing [MountAs]'s known values. */
        enum class Known {
            READ_WRITE,
            READ_ONLY,
        }

        /**
         * An enum containing [MountAs]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [MountAs] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            READ_WRITE,
            READ_ONLY,
            /** An enum member indicating that [MountAs] was instantiated with an unknown value. */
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
                READ_WRITE -> Value.READ_WRITE
                READ_ONLY -> Value.READ_ONLY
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
                READ_WRITE -> Known.READ_WRITE
                READ_ONLY -> Known.READ_ONLY
                else -> throw AnthropicInvalidDataException("Unknown MountAs: $value")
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
        fun validate(): MountAs = apply {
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

            return other is MountAs && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsS3MountResource &&
            id == other.id &&
            createdAt == other.createdAt &&
            description == other.description &&
            instructions == other.instructions &&
            isOutput == other.isOutput &&
            mountAs == other.mountAs &&
            mountPath == other.mountPath &&
            region == other.region &&
            s3Uri == other.s3Uri &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            description,
            instructions,
            isOutput,
            mountAs,
            mountPath,
            region,
            s3Uri,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsS3MountResource{id=$id, createdAt=$createdAt, description=$description, instructions=$instructions, isOutput=$isOutput, mountAs=$mountAs, mountPath=$mountPath, region=$region, s3Uri=$s3Uri, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
