package com.anthropic.models.beta.organization.apps.projecttagkeys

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

/** One tag key the organization defined in claude.ai. */
class BetaProjectTagKey
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val allowAnyValue: JsonField<Boolean>,
    private val allowOnChatsAndSessions: JsonField<Boolean>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val key: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("allow_any_value")
        @ExcludeMissing
        allowAnyValue: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("allow_on_chats_and_sessions")
        @ExcludeMissing
        allowOnChatsAndSessions: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        allowAnyValue,
        allowOnChatsAndSessions,
        archivedAt,
        createdAt,
        key,
        type,
        mutableMapOf(),
    )

    /**
     * ID of the tag key (prefixed `tkey_`).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Whether a project can be given a value that is not on the key's list. If `true`, it can be
     * given any valid value except the key's archived listed values. If `false`, it can be given
     * only the key's active listed values.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun allowAnyValue(): Boolean = allowAnyValue.getRequired("allow_any_value")

    /**
     * Whether the tag key is also allowed on chats and sessions. Always `false` while the key is
     * archived.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun allowOnChatsAndSessions(): Boolean =
        allowOnChatsAndSessions.getRequired("allow_on_chats_and_sessions")

    /**
     * RFC 3339 datetime at which the tag key was archived, or `null` while it is active.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * RFC 3339 datetime at which the tag key was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The key's name, as it appears in a project's `tags`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun key(): String = key.getRequired("key")

    /**
     * Object type. Always `project_tag_key`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("project_tag_key")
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
     * Returns the raw JSON value of [allowAnyValue].
     *
     * Unlike [allowAnyValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allow_any_value")
    @ExcludeMissing
    fun _allowAnyValue(): JsonField<Boolean> = allowAnyValue

    /**
     * Returns the raw JSON value of [allowOnChatsAndSessions].
     *
     * Unlike [allowOnChatsAndSessions], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("allow_on_chats_and_sessions")
    @ExcludeMissing
    fun _allowOnChatsAndSessions(): JsonField<Boolean> = allowOnChatsAndSessions

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [key].
     *
     * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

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
         * Returns a mutable builder for constructing an instance of [BetaProjectTagKey].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .allowAnyValue()
         * .allowOnChatsAndSessions()
         * .archivedAt()
         * .createdAt()
         * .key()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaProjectTagKey]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var allowAnyValue: JsonField<Boolean>? = null
        private var allowOnChatsAndSessions: JsonField<Boolean>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var key: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("project_tag_key")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaProjectTagKey: BetaProjectTagKey) = apply {
            id = betaProjectTagKey.id
            allowAnyValue = betaProjectTagKey.allowAnyValue
            allowOnChatsAndSessions = betaProjectTagKey.allowOnChatsAndSessions
            archivedAt = betaProjectTagKey.archivedAt
            createdAt = betaProjectTagKey.createdAt
            key = betaProjectTagKey.key
            type = betaProjectTagKey.type
            additionalProperties = betaProjectTagKey.additionalProperties.toMutableMap()
        }

        /** ID of the tag key (prefixed `tkey_`). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Whether a project can be given a value that is not on the key's list. If `true`, it can
         * be given any valid value except the key's archived listed values. If `false`, it can be
         * given only the key's active listed values.
         */
        fun allowAnyValue(allowAnyValue: Boolean) = allowAnyValue(JsonField.of(allowAnyValue))

        /**
         * Sets [Builder.allowAnyValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowAnyValue] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowAnyValue(allowAnyValue: JsonField<Boolean>) = apply {
            this.allowAnyValue = allowAnyValue
        }

        /**
         * Whether the tag key is also allowed on chats and sessions. Always `false` while the key
         * is archived.
         */
        fun allowOnChatsAndSessions(allowOnChatsAndSessions: Boolean) =
            allowOnChatsAndSessions(JsonField.of(allowOnChatsAndSessions))

        /**
         * Sets [Builder.allowOnChatsAndSessions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowOnChatsAndSessions] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun allowOnChatsAndSessions(allowOnChatsAndSessions: JsonField<Boolean>) = apply {
            this.allowOnChatsAndSessions = allowOnChatsAndSessions
        }

        /** RFC 3339 datetime at which the tag key was archived, or `null` while it is active. */
        fun archivedAt(archivedAt: OffsetDateTime?) = archivedAt(JsonField.ofNullable(archivedAt))

        /** Alias for calling [Builder.archivedAt] with `archivedAt.orElse(null)`. */
        fun archivedAt(archivedAt: Optional<OffsetDateTime>) = archivedAt(archivedAt.getOrNull())

        /**
         * Sets [Builder.archivedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.archivedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun archivedAt(archivedAt: JsonField<OffsetDateTime>) = apply {
            this.archivedAt = archivedAt
        }

        /** RFC 3339 datetime at which the tag key was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The key's name, as it appears in a project's `tags`. */
        fun key(key: String) = key(JsonField.of(key))

        /**
         * Sets [Builder.key] to an arbitrary JSON value.
         *
         * You should usually call [Builder.key] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun key(key: JsonField<String>) = apply { this.key = key }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("project_tag_key")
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
         * Returns an immutable instance of [BetaProjectTagKey].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .allowAnyValue()
         * .allowOnChatsAndSessions()
         * .archivedAt()
         * .createdAt()
         * .key()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaProjectTagKey =
            BetaProjectTagKey(
                checkRequired("id", id),
                checkRequired("allowAnyValue", allowAnyValue),
                checkRequired("allowOnChatsAndSessions", allowOnChatsAndSessions),
                checkRequired("archivedAt", archivedAt),
                checkRequired("createdAt", createdAt),
                checkRequired("key", key),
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
    fun validate(): BetaProjectTagKey = apply {
        if (validated) {
            return@apply
        }

        id()
        allowAnyValue()
        allowOnChatsAndSessions()
        archivedAt()
        createdAt()
        key()
        _type().let {
            if (it != JsonValue.from("project_tag_key")) {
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
            (if (allowAnyValue.asKnown().isPresent) 1 else 0) +
            (if (allowOnChatsAndSessions.asKnown().isPresent) 1 else 0) +
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (key.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("project_tag_key")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaProjectTagKey &&
            id == other.id &&
            allowAnyValue == other.allowAnyValue &&
            allowOnChatsAndSessions == other.allowOnChatsAndSessions &&
            archivedAt == other.archivedAt &&
            createdAt == other.createdAt &&
            key == other.key &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            allowAnyValue,
            allowOnChatsAndSessions,
            archivedAt,
            createdAt,
            key,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaProjectTagKey{id=$id, allowAnyValue=$allowAnyValue, allowOnChatsAndSessions=$allowOnChatsAndSessions, archivedAt=$archivedAt, createdAt=$createdAt, key=$key, type=$type, additionalProperties=$additionalProperties}"
}
