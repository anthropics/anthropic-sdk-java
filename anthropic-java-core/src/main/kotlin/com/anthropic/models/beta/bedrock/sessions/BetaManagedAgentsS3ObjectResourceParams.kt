package com.anthropic.models.beta.bedrock.sessions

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
 * One S3 object to copy into the session's sandbox. It is copied when the sandbox first starts, and
 * again at a later start only if the copy is gone. To keep a changed file, have the agent save it
 * in an `s3_mount` folder mounted `read_write`. An object can be up to 100 MB, and the objects of
 * one session up to 250 MB in all, where 1 MB is 1,000,000 bytes. S3 folders and files must be
 * turned on for your account (ask your AWS contact), or the create-session request fails with a 400
 * error. The session's `environment_id` must name an AgentCore Runtime on platform version V2, or
 * an endpoint of one, and that runtime's image must be able to mount S3 folders (the Claude Managed
 * Agents for Amazon Bedrock guide shows how to build one). Otherwise the create-session request
 * fails with a 400 error, or every start of the sandbox fails with `s3_copy_error`. The session's
 * agent must have the `read` tool enabled. The runtime's execution role must be able to read the
 * object. That role is not the one in `execution_identity`.
 */
class BetaManagedAgentsS3ObjectResourceParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val mountPath: JsonField<String>,
    private val region: JsonField<String>,
    private val s3Uri: JsonField<String>,
    private val type: JsonValue,
    private val description: JsonField<String>,
    private val instructions: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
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
    ) : this(mountPath, region, s3Uri, type, description, instructions, mutableMapOf())

    /**
     * Full path of the copied file, its name included: a path under `/mnt/` of letters, digits,
     * `.`, `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
     * characters, and up to 255 characters in each segment. A segment is the text between two `/`,
     * or the text after the last `/`. Not `/mnt/workspace` itself; a path under it is accepted. The
     * copy fails with `s3_copy_error` if the session's tools cannot write there, so use a path they
     * can write to, such as one under `/mnt/workspace`. It fails with `mount_path_conflict_error`
     * if the path is on storage shared between sessions.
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
     * The S3 object, as `s3://bucket/name` or `s3://bucket/folder/name`, with no trailing `/`. Up
     * to 1024 bytes in total, with any `{session_id}` filled in, and up to 255 bytes in each name
     * after the bucket. The bucket must be a general purpose bucket. Use the bucket's name, not an
     * access point alias.
     *
     * Each folder name must begin with an ASCII letter or digit and hold only ASCII letters,
     * digits, `.`, `_` and `-`.
     *
     * The object's own name can hold spaces and letters of any script, as in `Q3 report.xlsx`. It
     * cannot hold a control character, a double quote, a backtick, a backslash, braces, square or
     * angle brackets, or any of `#`, `$`, `%`, `*`, `?`, `^`, `|` and `~`. It cannot begin with
     * `-`, begin or end with a space, or be `.` or `..`. Some invisible or unassigned characters
     * also fail with a 400 error. Write the name as S3 stores it: a space stays a space, not `%20`.
     *
     * If the service does not support spaces or other such characters in the object's name, the
     * request fails with a 400 error, and a retry does not help. Copy the object to a name that
     * begins with an ASCII letter or digit and holds only ASCII letters, digits, `.`, `_` and `-`,
     * and send that name.
     *
     * Any name after the bucket can be exactly the template variable `{session_id}`, with no other
     * text in that name. Send those characters as written: the service replaces them with the
     * session's ID when the session is created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun s3Uri(): String = s3Uri.getRequired("s3_uri")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("s3_object")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * What the file holds. Given to the model as context. Up to 1024 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * How the agent should use the file. Given to the model as context. Up to 4096 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = instructions.getOptional("instructions")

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
         * [BetaManagedAgentsS3ObjectResourceParams].
         *
         * The following fields are required:
         * ```java
         * .mountPath()
         * .region()
         * .s3Uri()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsS3ObjectResourceParams]. */
    class Builder internal constructor() {

        private var mountPath: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var s3Uri: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("s3_object")
        private var description: JsonField<String> = JsonMissing.of()
        private var instructions: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsS3ObjectResourceParams: BetaManagedAgentsS3ObjectResourceParams
        ) = apply {
            mountPath = betaManagedAgentsS3ObjectResourceParams.mountPath
            region = betaManagedAgentsS3ObjectResourceParams.region
            s3Uri = betaManagedAgentsS3ObjectResourceParams.s3Uri
            type = betaManagedAgentsS3ObjectResourceParams.type
            description = betaManagedAgentsS3ObjectResourceParams.description
            instructions = betaManagedAgentsS3ObjectResourceParams.instructions
            additionalProperties =
                betaManagedAgentsS3ObjectResourceParams.additionalProperties.toMutableMap()
        }

        /**
         * Full path of the copied file, its name included: a path under `/mnt/` of letters, digits,
         * `.`, `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
         * characters, and up to 255 characters in each segment. A segment is the text between two
         * `/`, or the text after the last `/`. Not `/mnt/workspace` itself; a path under it is
         * accepted. The copy fails with `s3_copy_error` if the session's tools cannot write there,
         * so use a path they can write to, such as one under `/mnt/workspace`. It fails with
         * `mount_path_conflict_error` if the path is on storage shared between sessions.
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
         * The S3 object, as `s3://bucket/name` or `s3://bucket/folder/name`, with no trailing `/`.
         * Up to 1024 bytes in total, with any `{session_id}` filled in, and up to 255 bytes in each
         * name after the bucket. The bucket must be a general purpose bucket. Use the bucket's
         * name, not an access point alias.
         *
         * Each folder name must begin with an ASCII letter or digit and hold only ASCII letters,
         * digits, `.`, `_` and `-`.
         *
         * The object's own name can hold spaces and letters of any script, as in `Q3 report.xlsx`.
         * It cannot hold a control character, a double quote, a backtick, a backslash, braces,
         * square or angle brackets, or any of `#`, `$`, `%`, `*`, `?`, `^`, `|` and `~`. It cannot
         * begin with `-`, begin or end with a space, or be `.` or `..`. Some invisible or
         * unassigned characters also fail with a 400 error. Write the name as S3 stores it: a space
         * stays a space, not `%20`.
         *
         * If the service does not support spaces or other such characters in the object's name, the
         * request fails with a 400 error, and a retry does not help. Copy the object to a name that
         * begins with an ASCII letter or digit and holds only ASCII letters, digits, `.`, `_` and
         * `-`, and send that name.
         *
         * Any name after the bucket can be exactly the template variable `{session_id}`, with no
         * other text in that name. Send those characters as written: the service replaces them with
         * the session's ID when the session is created.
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
         * JsonValue.from("s3_object")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** What the file holds. Given to the model as context. Up to 1024 characters. */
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
         * How the agent should use the file. Given to the model as context. Up to 4096 characters.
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
         * Returns an immutable instance of [BetaManagedAgentsS3ObjectResourceParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .mountPath()
         * .region()
         * .s3Uri()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsS3ObjectResourceParams =
            BetaManagedAgentsS3ObjectResourceParams(
                checkRequired("mountPath", mountPath),
                checkRequired("region", region),
                checkRequired("s3Uri", s3Uri),
                type,
                description,
                instructions,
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
    fun validate(): BetaManagedAgentsS3ObjectResourceParams = apply {
        if (validated) {
            return@apply
        }

        mountPath()
        region()
        s3Uri()
        _type().let {
            if (it != JsonValue.from("s3_object")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        description()
        instructions()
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
        (if (mountPath.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (s3Uri.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("s3_object")) 1 else 0 } +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (instructions.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsS3ObjectResourceParams &&
            mountPath == other.mountPath &&
            region == other.region &&
            s3Uri == other.s3Uri &&
            type == other.type &&
            description == other.description &&
            instructions == other.instructions &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            mountPath,
            region,
            s3Uri,
            type,
            description,
            instructions,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsS3ObjectResourceParams{mountPath=$mountPath, region=$region, s3Uri=$s3Uri, type=$type, description=$description, instructions=$instructions, additionalProperties=$additionalProperties}"
}
