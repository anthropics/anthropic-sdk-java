package com.anthropic.models.beta.bedrock.agents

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

/**
 * An S3 folder that contains skills. It is mounted read-only at `mount_path` each time the
 * session's sandbox starts. S3 folders and files must be turned on for your account (ask your AWS
 * contact), or any request that names this entry fails with a 400 error. The session's
 * `environment_id` must name an AgentCore Runtime on platform version V2, or an endpoint of one,
 * and that runtime's image must be able to mount S3 folders (the Claude Managed Agents for Amazon
 * Bedrock guide shows how to build one). Otherwise the create-session request fails with a 400
 * error, or every start of the sandbox fails with `s3_mount_error`. The session's agent must have
 * the `read` tool enabled. The runtime's execution role must be able to list and read the folder.
 * That role is not the one in `execution_identity`.
 */
class BetaManagedAgentsS3MountSkillParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val mountPath: JsonField<String>,
    private val region: JsonField<String>,
    private val s3Uri: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("mount_path") @ExcludeMissing mountPath: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("s3_uri") @ExcludeMissing s3Uri: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(mountPath, region, s3Uri, type, mutableMapOf())

    /**
     * Where the folder is mounted in the sandbox: a path under `/mnt/` of letters, digits, `.`,
     * `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
     * characters, and up to 255 characters in each segment. A segment is the text between two `/`,
     * or the text after the last `/`. Not `/mnt/workspace`, `/mnt/memory`, or anything under
     * either.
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
     * `{session_id}`. Send those characters as written: the service replaces them with each
     * session's own ID when that session is created.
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
         * [BetaManagedAgentsS3MountSkillParams].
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

    /** A builder for [BetaManagedAgentsS3MountSkillParams]. */
    class Builder internal constructor() {

        private var mountPath: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var s3Uri: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("s3_mount")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsS3MountSkillParams: BetaManagedAgentsS3MountSkillParams
        ) = apply {
            mountPath = betaManagedAgentsS3MountSkillParams.mountPath
            region = betaManagedAgentsS3MountSkillParams.region
            s3Uri = betaManagedAgentsS3MountSkillParams.s3Uri
            type = betaManagedAgentsS3MountSkillParams.type
            additionalProperties =
                betaManagedAgentsS3MountSkillParams.additionalProperties.toMutableMap()
        }

        /**
         * Where the folder is mounted in the sandbox: a path under `/mnt/` of letters, digits, `.`,
         * `_`, `-` and `/`, with no empty, "." or ".." segment and no trailing `/`. Up to 1024
         * characters, and up to 255 characters in each segment. A segment is the text between two
         * `/`, or the text after the last `/`. Not `/mnt/workspace`, `/mnt/memory`, or anything
         * under either.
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
         * them with each session's own ID when that session is created.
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
         * Returns an immutable instance of [BetaManagedAgentsS3MountSkillParams].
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
        fun build(): BetaManagedAgentsS3MountSkillParams =
            BetaManagedAgentsS3MountSkillParams(
                checkRequired("mountPath", mountPath),
                checkRequired("region", region),
                checkRequired("s3Uri", s3Uri),
                type,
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
    fun validate(): BetaManagedAgentsS3MountSkillParams = apply {
        if (validated) {
            return@apply
        }

        mountPath()
        region()
        s3Uri()
        _type().let {
            if (it != JsonValue.from("s3_mount")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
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
        (if (mountPath.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (s3Uri.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("s3_mount")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsS3MountSkillParams &&
            mountPath == other.mountPath &&
            region == other.region &&
            s3Uri == other.s3Uri &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(mountPath, region, s3Uri, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsS3MountSkillParams{mountPath=$mountPath, region=$region, s3Uri=$s3Uri, type=$type, additionalProperties=$additionalProperties}"
}
