package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
import com.anthropic.models.beta.memorystores.memoryversions.BetaManagedAgentsMemoryVersionOperation
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One entry in a memory's history on Amazon Bedrock, recording a single change and who made it.
 *
 * Every change to a memory adds one version, whether it came through the API or through a memory
 * tool. Retrieving a redacted version succeeds, with `content`, `path`, `content_size_bytes`, and
 * `content_sha256` set to `null`. Check `redacted_at` to find out whether a version was redacted.
 */
class BetaManagedAgentsBedrockMemoryVersion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val content: JsonField<String>,
    private val contentSha256: JsonField<String>,
    private val contentSizeBytes: JsonField<Int>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<BetaManagedAgentsBedrockMemoryActor>,
    private val memoryId: JsonField<String>,
    private val memoryStoreId: JsonField<String>,
    private val operation: JsonField<BetaManagedAgentsMemoryVersionOperation>,
    private val path: JsonField<String>,
    private val redactedAt: JsonField<OffsetDateTime>,
    private val redactedBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content") @ExcludeMissing content: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content_sha256")
        @ExcludeMissing
        contentSha256: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content_size_bytes")
        @ExcludeMissing
        contentSizeBytes: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<BetaManagedAgentsBedrockMemoryActor> = JsonMissing.of(),
        @JsonProperty("memory_id") @ExcludeMissing memoryId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("memory_store_id")
        @ExcludeMissing
        memoryStoreId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("operation")
        @ExcludeMissing
        operation: JsonField<BetaManagedAgentsMemoryVersionOperation> = JsonMissing.of(),
        @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
        @JsonProperty("redacted_at")
        @ExcludeMissing
        redactedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("redacted_by")
        @ExcludeMissing
        redactedBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        content,
        contentSha256,
        contentSizeBytes,
        createdAt,
        createdBy,
        memoryId,
        memoryStoreId,
        operation,
        path,
        redactedAt,
        redactedBy,
        type,
        mutableMapOf(),
    )

    /**
     * Unique identifier for this version (a `memver_...` value).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The memory's UTF-8 text content as of this version. `null` when `view=basic`, when
     * `operation` is `deleted`, or when redacted.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun content(): Optional<String> = content.getOptional("content")

    /**
     * Lowercase hex SHA-256 digest of `content` as of this version (64 characters). `null` when
     * `operation` is `deleted` or when redacted.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contentSha256(): Optional<String> = contentSha256.getOptional("content_sha256")

    /**
     * Size of `content` in bytes as of this version. `null` when `operation` is `deleted` or when
     * redacted.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contentSizeBytes(): Optional<Int> = contentSizeBytes.getOptional("content_size_bytes")

    /**
     * When this version was written.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Who made this change to the memory. Redacting the version doesn't change this field.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdBy(): BetaManagedAgentsBedrockMemoryActor = createdBy.getRequired("created_by")

    /**
     * The ID of the memory that this version belongs to (`mem_...`). It stays valid as a filter
     * after the memory is deleted.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun memoryId(): String = memoryId.getRequired("memory_id")

    /**
     * ID of the memory store this version belongs to (a `memstore_...` value).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun memoryStoreId(): String = memoryStoreId.getRequired("memory_store_id")

    /**
     * The kind of change this version records: `created`, `modified`, or `deleted`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun operation(): BetaManagedAgentsMemoryVersionOperation = operation.getRequired("operation")

    /**
     * The memory's path at the time of this write. `null` when redacted.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun path(): Optional<String> = path.getOptional("path")

    /**
     * When the version was redacted, or `null` if it hasn't been.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun redactedAt(): Optional<OffsetDateTime> = redactedAt.getOptional("redacted_at")

    /**
     * The caller that redacted this version, or `null` if it has not been redacted. Never a
     * session: no memory tool redacts.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun redactedBy(): Optional<BetaManagedAgentsCallerIdentity> =
        redactedBy.getOptional("redacted_by")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("memory_version")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<String> = content

    /**
     * Returns the raw JSON value of [contentSha256].
     *
     * Unlike [contentSha256], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_sha256")
    @ExcludeMissing
    fun _contentSha256(): JsonField<String> = contentSha256

    /**
     * Returns the raw JSON value of [contentSizeBytes].
     *
     * Unlike [contentSizeBytes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("content_size_bytes")
    @ExcludeMissing
    fun _contentSizeBytes(): JsonField<Int> = contentSizeBytes

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by")
    @ExcludeMissing
    fun _createdBy(): JsonField<BetaManagedAgentsBedrockMemoryActor> = createdBy

    /**
     * Returns the raw JSON value of [memoryId].
     *
     * Unlike [memoryId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("memory_id") @ExcludeMissing fun _memoryId(): JsonField<String> = memoryId

    /**
     * Returns the raw JSON value of [memoryStoreId].
     *
     * Unlike [memoryStoreId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("memory_store_id")
    @ExcludeMissing
    fun _memoryStoreId(): JsonField<String> = memoryStoreId

    /**
     * Returns the raw JSON value of [operation].
     *
     * Unlike [operation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("operation")
    @ExcludeMissing
    fun _operation(): JsonField<BetaManagedAgentsMemoryVersionOperation> = operation

    /**
     * Returns the raw JSON value of [path].
     *
     * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

    /**
     * Returns the raw JSON value of [redactedAt].
     *
     * Unlike [redactedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("redacted_at")
    @ExcludeMissing
    fun _redactedAt(): JsonField<OffsetDateTime> = redactedAt

    /**
     * Returns the raw JSON value of [redactedBy].
     *
     * Unlike [redactedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("redacted_by")
    @ExcludeMissing
    fun _redactedBy(): JsonField<BetaManagedAgentsCallerIdentity> = redactedBy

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
         * [BetaManagedAgentsBedrockMemoryVersion].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .content()
         * .contentSha256()
         * .contentSizeBytes()
         * .createdAt()
         * .createdBy()
         * .memoryId()
         * .memoryStoreId()
         * .operation()
         * .path()
         * .redactedAt()
         * .redactedBy()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockMemoryVersion]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var content: JsonField<String>? = null
        private var contentSha256: JsonField<String>? = null
        private var contentSizeBytes: JsonField<Int>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<BetaManagedAgentsBedrockMemoryActor>? = null
        private var memoryId: JsonField<String>? = null
        private var memoryStoreId: JsonField<String>? = null
        private var operation: JsonField<BetaManagedAgentsMemoryVersionOperation>? = null
        private var path: JsonField<String>? = null
        private var redactedAt: JsonField<OffsetDateTime>? = null
        private var redactedBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var type: JsonValue = JsonValue.from("memory_version")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockMemoryVersion: BetaManagedAgentsBedrockMemoryVersion
        ) = apply {
            id = betaManagedAgentsBedrockMemoryVersion.id
            content = betaManagedAgentsBedrockMemoryVersion.content
            contentSha256 = betaManagedAgentsBedrockMemoryVersion.contentSha256
            contentSizeBytes = betaManagedAgentsBedrockMemoryVersion.contentSizeBytes
            createdAt = betaManagedAgentsBedrockMemoryVersion.createdAt
            createdBy = betaManagedAgentsBedrockMemoryVersion.createdBy
            memoryId = betaManagedAgentsBedrockMemoryVersion.memoryId
            memoryStoreId = betaManagedAgentsBedrockMemoryVersion.memoryStoreId
            operation = betaManagedAgentsBedrockMemoryVersion.operation
            path = betaManagedAgentsBedrockMemoryVersion.path
            redactedAt = betaManagedAgentsBedrockMemoryVersion.redactedAt
            redactedBy = betaManagedAgentsBedrockMemoryVersion.redactedBy
            type = betaManagedAgentsBedrockMemoryVersion.type
            additionalProperties =
                betaManagedAgentsBedrockMemoryVersion.additionalProperties.toMutableMap()
        }

        /** Unique identifier for this version (a `memver_...` value). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The memory's UTF-8 text content as of this version. `null` when `view=basic`, when
         * `operation` is `deleted`, or when redacted.
         */
        fun content(content: String?) = content(JsonField.ofNullable(content))

        /** Alias for calling [Builder.content] with `content.orElse(null)`. */
        fun content(content: Optional<String>) = content(content.getOrNull())

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<String>) = apply { this.content = content }

        /**
         * Lowercase hex SHA-256 digest of `content` as of this version (64 characters). `null` when
         * `operation` is `deleted` or when redacted.
         */
        fun contentSha256(contentSha256: String?) =
            contentSha256(JsonField.ofNullable(contentSha256))

        /** Alias for calling [Builder.contentSha256] with `contentSha256.orElse(null)`. */
        fun contentSha256(contentSha256: Optional<String>) =
            contentSha256(contentSha256.getOrNull())

        /**
         * Sets [Builder.contentSha256] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentSha256] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentSha256(contentSha256: JsonField<String>) = apply {
            this.contentSha256 = contentSha256
        }

        /**
         * Size of `content` in bytes as of this version. `null` when `operation` is `deleted` or
         * when redacted.
         */
        fun contentSizeBytes(contentSizeBytes: Int?) =
            contentSizeBytes(JsonField.ofNullable(contentSizeBytes))

        /**
         * Alias for [Builder.contentSizeBytes].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun contentSizeBytes(contentSizeBytes: Int) = contentSizeBytes(contentSizeBytes as Int?)

        /** Alias for calling [Builder.contentSizeBytes] with `contentSizeBytes.orElse(null)`. */
        fun contentSizeBytes(contentSizeBytes: Optional<Int>) =
            contentSizeBytes(contentSizeBytes.getOrNull())

        /**
         * Sets [Builder.contentSizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentSizeBytes] with a well-typed [Int] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentSizeBytes(contentSizeBytes: JsonField<Int>) = apply {
            this.contentSizeBytes = contentSizeBytes
        }

        /** When this version was written. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Who made this change to the memory. Redacting the version doesn't change this field. */
        fun createdBy(createdBy: BetaManagedAgentsBedrockMemoryActor) =
            createdBy(JsonField.of(createdBy))

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed
         * [BetaManagedAgentsBedrockMemoryActor] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun createdBy(createdBy: JsonField<BetaManagedAgentsBedrockMemoryActor>) = apply {
            this.createdBy = createdBy
        }

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsBedrockMemoryActor.ofSession(session)`.
         */
        fun createdBy(session: BetaManagedAgentsBedrockSessionActor) =
            createdBy(BetaManagedAgentsBedrockMemoryActor.ofSession(session))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsBedrockMemoryActor.ofPerson(person)`.
         */
        fun createdBy(person: BetaManagedAgentsPersonActor) =
            createdBy(BetaManagedAgentsBedrockMemoryActor.ofPerson(person))

        /**
         * Alias for calling [createdBy] with `BetaManagedAgentsBedrockMemoryActor.ofRole(role)`.
         */
        fun createdBy(role: BetaManagedAgentsRoleActor) =
            createdBy(BetaManagedAgentsBedrockMemoryActor.ofRole(role))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsBedrockMemoryActor.ofIamUser(iamUser)`.
         */
        fun createdBy(iamUser: BetaManagedAgentsIamUserActor) =
            createdBy(BetaManagedAgentsBedrockMemoryActor.ofIamUser(iamUser))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsBedrockMemoryActor.ofRootUser(rootUser)`.
         */
        fun createdBy(rootUser: BetaManagedAgentsRootUserActor) =
            createdBy(BetaManagedAgentsBedrockMemoryActor.ofRootUser(rootUser))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserCreatedBy(arn: String) =
            createdBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /**
         * The ID of the memory that this version belongs to (`mem_...`). It stays valid as a filter
         * after the memory is deleted.
         */
        fun memoryId(memoryId: String) = memoryId(JsonField.of(memoryId))

        /**
         * Sets [Builder.memoryId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.memoryId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun memoryId(memoryId: JsonField<String>) = apply { this.memoryId = memoryId }

        /** ID of the memory store this version belongs to (a `memstore_...` value). */
        fun memoryStoreId(memoryStoreId: String) = memoryStoreId(JsonField.of(memoryStoreId))

        /**
         * Sets [Builder.memoryStoreId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.memoryStoreId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun memoryStoreId(memoryStoreId: JsonField<String>) = apply {
            this.memoryStoreId = memoryStoreId
        }

        /** The kind of change this version records: `created`, `modified`, or `deleted`. */
        fun operation(operation: BetaManagedAgentsMemoryVersionOperation) =
            operation(JsonField.of(operation))

        /**
         * Sets [Builder.operation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.operation] with a well-typed
         * [BetaManagedAgentsMemoryVersionOperation] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun operation(operation: JsonField<BetaManagedAgentsMemoryVersionOperation>) = apply {
            this.operation = operation
        }

        /** The memory's path at the time of this write. `null` when redacted. */
        fun path(path: String?) = path(JsonField.ofNullable(path))

        /** Alias for calling [Builder.path] with `path.orElse(null)`. */
        fun path(path: Optional<String>) = path(path.getOrNull())

        /**
         * Sets [Builder.path] to an arbitrary JSON value.
         *
         * You should usually call [Builder.path] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun path(path: JsonField<String>) = apply { this.path = path }

        /** When the version was redacted, or `null` if it hasn't been. */
        fun redactedAt(redactedAt: OffsetDateTime?) = redactedAt(JsonField.ofNullable(redactedAt))

        /** Alias for calling [Builder.redactedAt] with `redactedAt.orElse(null)`. */
        fun redactedAt(redactedAt: Optional<OffsetDateTime>) = redactedAt(redactedAt.getOrNull())

        /**
         * Sets [Builder.redactedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.redactedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun redactedAt(redactedAt: JsonField<OffsetDateTime>) = apply {
            this.redactedAt = redactedAt
        }

        /**
         * The caller that redacted this version, or `null` if it has not been redacted. Never a
         * session: no memory tool redacts.
         */
        fun redactedBy(redactedBy: BetaManagedAgentsCallerIdentity?) =
            redactedBy(JsonField.ofNullable(redactedBy))

        /** Alias for calling [Builder.redactedBy] with `redactedBy.orElse(null)`. */
        fun redactedBy(redactedBy: Optional<BetaManagedAgentsCallerIdentity>) =
            redactedBy(redactedBy.getOrNull())

        /**
         * Sets [Builder.redactedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.redactedBy] with a well-typed
         * [BetaManagedAgentsCallerIdentity] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun redactedBy(redactedBy: JsonField<BetaManagedAgentsCallerIdentity>) = apply {
            this.redactedBy = redactedBy
        }

        /**
         * Alias for calling [redactedBy] with
         * `BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)`.
         */
        fun redactedBy(personActor: BetaManagedAgentsPersonActor) =
            redactedBy(BetaManagedAgentsCallerIdentity.ofPersonActor(personActor))

        /**
         * Alias for calling [redactedBy] with
         * `BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)`.
         */
        fun redactedBy(roleActor: BetaManagedAgentsRoleActor) =
            redactedBy(BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor))

        /**
         * Alias for calling [redactedBy] with
         * `BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)`.
         */
        fun redactedBy(iamUserActor: BetaManagedAgentsIamUserActor) =
            redactedBy(BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor))

        /**
         * Alias for calling [redactedBy] with
         * `BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)`.
         */
        fun redactedBy(rootUserActor: BetaManagedAgentsRootUserActor) =
            redactedBy(BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor))

        /**
         * Alias for calling [redactedBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserActorRedactedBy(arn: String) =
            redactedBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("memory_version")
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockMemoryVersion].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .content()
         * .contentSha256()
         * .contentSizeBytes()
         * .createdAt()
         * .createdBy()
         * .memoryId()
         * .memoryStoreId()
         * .operation()
         * .path()
         * .redactedAt()
         * .redactedBy()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockMemoryVersion =
            BetaManagedAgentsBedrockMemoryVersion(
                checkRequired("id", id),
                checkRequired("content", content),
                checkRequired("contentSha256", contentSha256),
                checkRequired("contentSizeBytes", contentSizeBytes),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("memoryId", memoryId),
                checkRequired("memoryStoreId", memoryStoreId),
                checkRequired("operation", operation),
                checkRequired("path", path),
                checkRequired("redactedAt", redactedAt),
                checkRequired("redactedBy", redactedBy),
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
    fun validate(): BetaManagedAgentsBedrockMemoryVersion = apply {
        if (validated) {
            return@apply
        }

        id()
        content()
        contentSha256()
        contentSizeBytes()
        createdAt()
        createdBy().validate()
        memoryId()
        memoryStoreId()
        operation().validate()
        path()
        redactedAt()
        redactedBy().ifPresent { it.validate() }
        _type().let {
            if (it != JsonValue.from("memory_version")) {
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (content.asKnown().isPresent) 1 else 0) +
            (if (contentSha256.asKnown().isPresent) 1 else 0) +
            (if (contentSizeBytes.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (memoryId.asKnown().isPresent) 1 else 0) +
            (if (memoryStoreId.asKnown().isPresent) 1 else 0) +
            (operation.asKnown().getOrNull()?.validity() ?: 0) +
            (if (path.asKnown().isPresent) 1 else 0) +
            (if (redactedAt.asKnown().isPresent) 1 else 0) +
            (redactedBy.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("memory_version")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockMemoryVersion &&
            id == other.id &&
            content == other.content &&
            contentSha256 == other.contentSha256 &&
            contentSizeBytes == other.contentSizeBytes &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            memoryId == other.memoryId &&
            memoryStoreId == other.memoryStoreId &&
            operation == other.operation &&
            path == other.path &&
            redactedAt == other.redactedAt &&
            redactedBy == other.redactedBy &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            content,
            contentSha256,
            contentSizeBytes,
            createdAt,
            createdBy,
            memoryId,
            memoryStoreId,
            operation,
            path,
            redactedAt,
            redactedBy,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockMemoryVersion{id=$id, content=$content, contentSha256=$contentSha256, contentSizeBytes=$contentSizeBytes, createdAt=$createdAt, createdBy=$createdBy, memoryId=$memoryId, memoryStoreId=$memoryStoreId, operation=$operation, path=$path, redactedAt=$redactedAt, redactedBy=$redactedBy, type=$type, additionalProperties=$additionalProperties}"
}
