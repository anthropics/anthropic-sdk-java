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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * An S3 folder to mount into the session's sandbox. It is mounted each time the sandbox starts. S3
 * folders and files must be turned on for your account (ask your AWS contact), or the
 * create-session request fails with a 400 error. The session's `environment_id` must name an
 * AgentCore Runtime on platform version V2, or an endpoint of one, and that runtime's image must be
 * able to mount S3 folders (the Claude Managed Agents for Amazon Bedrock guide shows how to build
 * one). Otherwise the create-session request fails with a 400 error, or every start of the sandbox
 * fails with `s3_mount_error`. The session's agent must have the `read` tool enabled.
 */
class BetaManagedAgentsS3MountResourceParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val mountAs: JsonField<MountAs>,
    private val mountPath: JsonField<String>,
    private val region: JsonField<String>,
    private val s3Uri: JsonField<String>,
    private val type: JsonValue,
    private val description: JsonField<String>,
    private val instructions: JsonField<String>,
    private val isOutput: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("mount_as") @ExcludeMissing mountAs: JsonField<MountAs> = JsonMissing.of(),
        @JsonProperty("mount_path") @ExcludeMissing mountPath: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("s3_uri") @ExcludeMissing s3Uri: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_output") @ExcludeMissing isOutput: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        mountAs,
        mountPath,
        region,
        s3Uri,
        type,
        description,
        instructions,
        isOutput,
        mutableMapOf(),
    )

    /**
     * The mode the folder is mounted in each time the sandbox starts. Required, so no folder starts
     * writable unless you ask for it. In a `read_write` folder a tool can create, replace and
     * delete files, but cannot append to or rename them. A save that appends, renames or changes a
     * file in place fails and can leave the file empty, so a tool should build the file elsewhere
     * and copy it in.
     *
     * This is only the starting mode. Code in the sandbox may be able to mount the folder again in
     * the other mode, and can call S3 directly as the execution role of the sandbox that
     * `environment_id` names. That role is not the one in `execution_identity`. To keep a folder
     * read-only, give the sandbox's execution role no write access to it.
     *
     * In either mode, the sandbox's execution role must be able to list and read the folder. A
     * folder that it can write but not read can mount while it is empty, and then fail at every
     * start with `s3_access_denied_error` once it holds a file.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mountAs(): MountAs = mountAs.getRequired("mount_as")

    /**
     * Where the folder is mounted in the sandbox: a path under `/mnt/` of letters, digits, `.`,
     * `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
     * characters, and up to 255 characters in each segment. A segment is the text between two `/`,
     * or the text after the last `/`. Not `/mnt/workspace` or anything under it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mountPath(): String = mountPath.getRequired("mount_path")

    /**
     * AWS Region of the bucket, such as `us-east-1`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun region(): String = region.getRequired("region")

    /**
     * The S3 folder, as `s3://bucket/folder/` with one or more folder names. Up to 1024 characters,
     * with any `{session_id}` filled in. The bucket must be a general purpose bucket. Use the
     * bucket's name, not an access point alias. A folder name can be the template variable
     * `{session_id}`. Send those characters as written: the service replaces them with the
     * session's ID when the session is created.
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
     * What the folder holds. Given to the model as context. Up to 1024 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * How the agent should use the folder. Given to the model as context. Up to 4096 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = instructions.getOptional("instructions")

    /**
     * Whether the agent writes finished work here. If true, the model is told to put finished work
     * there. Defaults to false, which null also selects. Needs `mount_as` to be `read_write`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isOutput(): Optional<Boolean> = isOutput.getOptional("is_output")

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
         * [BetaManagedAgentsS3MountResourceParams].
         *
         * The following fields are required:
         * ```java
         * .mountAs()
         * .mountPath()
         * .region()
         * .s3Uri()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsS3MountResourceParams]. */
    class Builder internal constructor() {

        private var mountAs: JsonField<MountAs>? = null
        private var mountPath: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var s3Uri: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("s3_mount")
        private var description: JsonField<String> = JsonMissing.of()
        private var instructions: JsonField<String> = JsonMissing.of()
        private var isOutput: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsS3MountResourceParams: BetaManagedAgentsS3MountResourceParams
        ) = apply {
            mountAs = betaManagedAgentsS3MountResourceParams.mountAs
            mountPath = betaManagedAgentsS3MountResourceParams.mountPath
            region = betaManagedAgentsS3MountResourceParams.region
            s3Uri = betaManagedAgentsS3MountResourceParams.s3Uri
            type = betaManagedAgentsS3MountResourceParams.type
            description = betaManagedAgentsS3MountResourceParams.description
            instructions = betaManagedAgentsS3MountResourceParams.instructions
            isOutput = betaManagedAgentsS3MountResourceParams.isOutput
            additionalProperties =
                betaManagedAgentsS3MountResourceParams.additionalProperties.toMutableMap()
        }

        /**
         * The mode the folder is mounted in each time the sandbox starts. Required, so no folder
         * starts writable unless you ask for it. In a `read_write` folder a tool can create,
         * replace and delete files, but cannot append to or rename them. A save that appends,
         * renames or changes a file in place fails and can leave the file empty, so a tool should
         * build the file elsewhere and copy it in.
         *
         * This is only the starting mode. Code in the sandbox may be able to mount the folder again
         * in the other mode, and can call S3 directly as the execution role of the sandbox that
         * `environment_id` names. That role is not the one in `execution_identity`. To keep a
         * folder read-only, give the sandbox's execution role no write access to it.
         *
         * In either mode, the sandbox's execution role must be able to list and read the folder. A
         * folder that it can write but not read can mount while it is empty, and then fail at every
         * start with `s3_access_denied_error` once it holds a file.
         */
        fun mountAs(mountAs: MountAs) = mountAs(JsonField.of(mountAs))

        /**
         * Sets [Builder.mountAs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mountAs] with a well-typed [MountAs] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun mountAs(mountAs: JsonField<MountAs>) = apply { this.mountAs = mountAs }

        /**
         * Where the folder is mounted in the sandbox: a path under `/mnt/` of letters, digits, `.`,
         * `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
         * characters, and up to 255 characters in each segment. A segment is the text between two
         * `/`, or the text after the last `/`. Not `/mnt/workspace` or anything under it.
         */
        fun mountPath(mountPath: String) = mountPath(JsonField.of(mountPath))

        /**
         * Sets [Builder.mountPath] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mountPath] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mountPath(mountPath: JsonField<String>) = apply { this.mountPath = mountPath }

        /** AWS Region of the bucket, such as `us-east-1`. */
        fun region(region: String) = region(JsonField.of(region))

        /**
         * Sets [Builder.region] to an arbitrary JSON value.
         *
         * You should usually call [Builder.region] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun region(region: JsonField<String>) = apply { this.region = region }

        /**
         * The S3 folder, as `s3://bucket/folder/` with one or more folder names. Up to 1024
         * characters, with any `{session_id}` filled in. The bucket must be a general purpose
         * bucket. Use the bucket's name, not an access point alias. A folder name can be the
         * template variable `{session_id}`. Send those characters as written: the service replaces
         * them with the session's ID when the session is created.
         */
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

        /** What the folder holds. Given to the model as context. Up to 1024 characters. */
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

        /**
         * How the agent should use the folder. Given to the model as context. Up to 4096
         * characters.
         */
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

        /**
         * Whether the agent writes finished work here. If true, the model is told to put finished
         * work there. Defaults to false, which null also selects. Needs `mount_as` to be
         * `read_write`.
         */
        fun isOutput(isOutput: Boolean?) = isOutput(JsonField.ofNullable(isOutput))

        /**
         * Alias for [Builder.isOutput].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isOutput(isOutput: Boolean) = isOutput(isOutput as Boolean?)

        /** Alias for calling [Builder.isOutput] with `isOutput.orElse(null)`. */
        fun isOutput(isOutput: Optional<Boolean>) = isOutput(isOutput.getOrNull())

        /**
         * Sets [Builder.isOutput] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOutput] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isOutput(isOutput: JsonField<Boolean>) = apply { this.isOutput = isOutput }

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
         * Returns an immutable instance of [BetaManagedAgentsS3MountResourceParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .mountAs()
         * .mountPath()
         * .region()
         * .s3Uri()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsS3MountResourceParams =
            BetaManagedAgentsS3MountResourceParams(
                checkRequired("mountAs", mountAs),
                checkRequired("mountPath", mountPath),
                checkRequired("region", region),
                checkRequired("s3Uri", s3Uri),
                type,
                description,
                instructions,
                isOutput,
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
    fun validate(): BetaManagedAgentsS3MountResourceParams = apply {
        if (validated) {
            return@apply
        }

        mountAs().validate()
        mountPath()
        region()
        s3Uri()
        _type().let {
            if (it != JsonValue.from("s3_mount")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        description()
        instructions()
        isOutput()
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
        (mountAs.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mountPath.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (s3Uri.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("s3_mount")) 1 else 0 } +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (if (isOutput.asKnown().isPresent) 1 else 0)

    /**
     * The mode the folder is mounted in each time the sandbox starts. Required, so no folder starts
     * writable unless you ask for it. In a `read_write` folder a tool can create, replace and
     * delete files, but cannot append to or rename them. A save that appends, renames or changes a
     * file in place fails and can leave the file empty, so a tool should build the file elsewhere
     * and copy it in.
     *
     * This is only the starting mode. Code in the sandbox may be able to mount the folder again in
     * the other mode, and can call S3 directly as the execution role of the sandbox that
     * `environment_id` names. That role is not the one in `execution_identity`. To keep a folder
     * read-only, give the sandbox's execution role no write access to it.
     *
     * In either mode, the sandbox's execution role must be able to list and read the folder. A
     * folder that it can write but not read can mount while it is empty, and then fail at every
     * start with `s3_access_denied_error` once it holds a file.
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

        return other is BetaManagedAgentsS3MountResourceParams &&
            mountAs == other.mountAs &&
            mountPath == other.mountPath &&
            region == other.region &&
            s3Uri == other.s3Uri &&
            type == other.type &&
            description == other.description &&
            instructions == other.instructions &&
            isOutput == other.isOutput &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            mountAs,
            mountPath,
            region,
            s3Uri,
            type,
            description,
            instructions,
            isOutput,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsS3MountResourceParams{mountAs=$mountAs, mountPath=$mountPath, region=$region, s3Uri=$s3Uri, type=$type, description=$description, instructions=$instructions, isOutput=$isOutput, additionalProperties=$additionalProperties}"
}
