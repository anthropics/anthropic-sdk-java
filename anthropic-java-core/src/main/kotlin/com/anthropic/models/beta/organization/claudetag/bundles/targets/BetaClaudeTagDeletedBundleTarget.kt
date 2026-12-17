package com.anthropic.models.beta.organization.claudetag.bundles.targets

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

/** Confirms that a Bundle was detached. */
class BetaClaudeTagDeletedBundleTarget
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val bundleTargetId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("bundle_target_id")
        @ExcludeMissing
        bundleTargetId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, bundleTargetId, type, mutableMapOf())

    /**
     * The identifier the Bundle Target had.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("Use `bundle_target_id` instead. It always has the same value as `id`.")
    fun id(): String = id.getRequired("id")

    /**
     * The identifier the Bundle Target had.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleTargetId(): String = bundleTargetId.getRequired("bundle_target_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_target_deleted")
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
    @Deprecated("Use `bundle_target_id` instead. It always has the same value as `id`.")
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [bundleTargetId].
     *
     * Unlike [bundleTargetId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_target_id")
    @ExcludeMissing
    fun _bundleTargetId(): JsonField<String> = bundleTargetId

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
         * [BetaClaudeTagDeletedBundleTarget].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .bundleTargetId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagDeletedBundleTarget]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var bundleTargetId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("bundle_target_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagDeletedBundleTarget: BetaClaudeTagDeletedBundleTarget) =
            apply {
                id = betaClaudeTagDeletedBundleTarget.id
                bundleTargetId = betaClaudeTagDeletedBundleTarget.bundleTargetId
                type = betaClaudeTagDeletedBundleTarget.type
                additionalProperties =
                    betaClaudeTagDeletedBundleTarget.additionalProperties.toMutableMap()
            }

        /** The identifier the Bundle Target had. */
        @Deprecated("Use `bundle_target_id` instead. It always has the same value as `id`.")
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("Use `bundle_target_id` instead. It always has the same value as `id`.")
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The identifier the Bundle Target had. */
        fun bundleTargetId(bundleTargetId: String) = bundleTargetId(JsonField.of(bundleTargetId))

        /**
         * Sets [Builder.bundleTargetId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleTargetId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun bundleTargetId(bundleTargetId: JsonField<String>) = apply {
            this.bundleTargetId = bundleTargetId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_target_deleted")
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
         * Returns an immutable instance of [BetaClaudeTagDeletedBundleTarget].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .bundleTargetId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagDeletedBundleTarget =
            BetaClaudeTagDeletedBundleTarget(
                checkRequired("id", id),
                checkRequired("bundleTargetId", bundleTargetId),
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
    fun validate(): BetaClaudeTagDeletedBundleTarget = apply {
        if (validated) {
            return@apply
        }

        id()
        bundleTargetId()
        _type().let {
            if (it != JsonValue.from("bundle_target_deleted")) {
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
            (if (bundleTargetId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("bundle_target_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagDeletedBundleTarget &&
            id == other.id &&
            bundleTargetId == other.bundleTargetId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, bundleTargetId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagDeletedBundleTarget{id=$id, bundleTargetId=$bundleTargetId, type=$type, additionalProperties=$additionalProperties}"
}
