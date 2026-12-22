package com.anthropic.models.beta.organization.claudetag.bundles.domains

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
import kotlin.jvm.optionals.getOrNull

/**
 * A network rule of a Bundle. It allows or blocks requests in the sessions that can use the Bundle.
 */
class BetaClaudeTagBundleDomain
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val action: JsonField<BetaClaudeTagBundleDomainAction>,
    private val bundleId: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val match: JsonField<BetaClaudeTagBundleDomainMatch>,
    private val readOnly: JsonField<Boolean>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("action")
        @ExcludeMissing
        action: JsonField<BetaClaudeTagBundleDomainAction> = JsonMissing.of(),
        @JsonProperty("bundle_id") @ExcludeMissing bundleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("match")
        @ExcludeMissing
        match: JsonField<BetaClaudeTagBundleDomainMatch> = JsonMissing.of(),
        @JsonProperty("read_only") @ExcludeMissing readOnly: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(id, action, bundleId, createdAt, match, readOnly, type, updatedAt, mutableMapOf())

    /**
     * The Bundle Domain's identifier. Starts with `apr_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * What happens to those requests.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun action(): BetaClaudeTagBundleDomainAction = action.getRequired("action")

    /**
     * The Bundle's identifier. Starts with `capp_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleId(): String = bundleId.getRequired("bundle_id")

    /**
     * Time the Bundle Domain was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The requests it covers.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun match(): BetaClaudeTagBundleDomainMatch = match.getRequired("match")

    /**
     * True when this API cannot update or delete the Bundle Domain.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun readOnly(): Boolean = readOnly.getRequired("read_only")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_domain")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Time of the last change to the Bundle Domain.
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
     * Returns the raw JSON value of [action].
     *
     * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("action")
    @ExcludeMissing
    fun _action(): JsonField<BetaClaudeTagBundleDomainAction> = action

    /**
     * Returns the raw JSON value of [bundleId].
     *
     * Unlike [bundleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_id") @ExcludeMissing fun _bundleId(): JsonField<String> = bundleId

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [match].
     *
     * Unlike [match], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("match")
    @ExcludeMissing
    fun _match(): JsonField<BetaClaudeTagBundleDomainMatch> = match

    /**
     * Returns the raw JSON value of [readOnly].
     *
     * Unlike [readOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("read_only") @ExcludeMissing fun _readOnly(): JsonField<Boolean> = readOnly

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
         * Returns a mutable builder for constructing an instance of [BetaClaudeTagBundleDomain].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .action()
         * .bundleId()
         * .createdAt()
         * .match()
         * .readOnly()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundleDomain]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var action: JsonField<BetaClaudeTagBundleDomainAction>? = null
        private var bundleId: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var match: JsonField<BetaClaudeTagBundleDomainMatch>? = null
        private var readOnly: JsonField<Boolean>? = null
        private var type: JsonValue = JsonValue.from("bundle_domain")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagBundleDomain: BetaClaudeTagBundleDomain) = apply {
            id = betaClaudeTagBundleDomain.id
            action = betaClaudeTagBundleDomain.action
            bundleId = betaClaudeTagBundleDomain.bundleId
            createdAt = betaClaudeTagBundleDomain.createdAt
            match = betaClaudeTagBundleDomain.match
            readOnly = betaClaudeTagBundleDomain.readOnly
            type = betaClaudeTagBundleDomain.type
            updatedAt = betaClaudeTagBundleDomain.updatedAt
            additionalProperties = betaClaudeTagBundleDomain.additionalProperties.toMutableMap()
        }

        /** The Bundle Domain's identifier. Starts with `apr_`. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** What happens to those requests. */
        fun action(action: BetaClaudeTagBundleDomainAction) = action(JsonField.of(action))

        /**
         * Sets [Builder.action] to an arbitrary JSON value.
         *
         * You should usually call [Builder.action] with a well-typed
         * [BetaClaudeTagBundleDomainAction] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun action(action: JsonField<BetaClaudeTagBundleDomainAction>) = apply {
            this.action = action
        }

        /** Alias for calling [action] with `BetaClaudeTagBundleDomainAction.ofAllow(allow)`. */
        fun action(allow: BetaClaudeTagBundleDomainAllow) =
            action(BetaClaudeTagBundleDomainAction.ofAllow(allow))

        /** Alias for calling [action] with `BetaClaudeTagBundleDomainAction.ofBlock(block)`. */
        fun action(block: BetaClaudeTagBundleDomainBlock) =
            action(BetaClaudeTagBundleDomainAction.ofBlock(block))

        /** The Bundle's identifier. Starts with `capp_`. */
        fun bundleId(bundleId: String) = bundleId(JsonField.of(bundleId))

        /**
         * Sets [Builder.bundleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bundleId(bundleId: JsonField<String>) = apply { this.bundleId = bundleId }

        /** Time the Bundle Domain was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The requests it covers. */
        fun match(match: BetaClaudeTagBundleDomainMatch) = match(JsonField.of(match))

        /**
         * Sets [Builder.match] to an arbitrary JSON value.
         *
         * You should usually call [Builder.match] with a well-typed
         * [BetaClaudeTagBundleDomainMatch] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun match(match: JsonField<BetaClaudeTagBundleDomainMatch>) = apply { this.match = match }

        /** True when this API cannot update or delete the Bundle Domain. */
        fun readOnly(readOnly: Boolean) = readOnly(JsonField.of(readOnly))

        /**
         * Sets [Builder.readOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun readOnly(readOnly: JsonField<Boolean>) = apply { this.readOnly = readOnly }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_domain")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Time of the last change to the Bundle Domain. */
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
         * Returns an immutable instance of [BetaClaudeTagBundleDomain].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .action()
         * .bundleId()
         * .createdAt()
         * .match()
         * .readOnly()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleDomain =
            BetaClaudeTagBundleDomain(
                checkRequired("id", id),
                checkRequired("action", action),
                checkRequired("bundleId", bundleId),
                checkRequired("createdAt", createdAt),
                checkRequired("match", match),
                checkRequired("readOnly", readOnly),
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
    fun validate(): BetaClaudeTagBundleDomain = apply {
        if (validated) {
            return@apply
        }

        id()
        action().validate()
        bundleId()
        createdAt()
        match().validate()
        readOnly()
        _type().let {
            if (it != JsonValue.from("bundle_domain")) {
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
            (action.asKnown().getOrNull()?.validity() ?: 0) +
            (if (bundleId.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (match.asKnown().getOrNull()?.validity() ?: 0) +
            (if (readOnly.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("bundle_domain")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleDomain &&
            id == other.id &&
            action == other.action &&
            bundleId == other.bundleId &&
            createdAt == other.createdAt &&
            match == other.match &&
            readOnly == other.readOnly &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            action,
            bundleId,
            createdAt,
            match,
            readOnly,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleDomain{id=$id, action=$action, bundleId=$bundleId, createdAt=$createdAt, match=$match, readOnly=$readOnly, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
