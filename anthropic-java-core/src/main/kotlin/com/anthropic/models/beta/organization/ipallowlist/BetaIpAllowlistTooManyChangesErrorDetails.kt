package com.anthropic.models.beta.organization.ipallowlist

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
 * The request adds and removes more ranges than one request can. Make the change over several
 * requests.
 */
class BetaIpAllowlistTooManyChangesErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val added: JsonField<Long>,
    private val errorCode: JsonValue,
    private val maxChanges: JsonField<Long>,
    private val removed: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("added") @ExcludeMissing added: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("max_changes") @ExcludeMissing maxChanges: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("removed") @ExcludeMissing removed: JsonField<Long> = JsonMissing.of(),
    ) : this(added, errorCode, maxChanges, removed, mutableMapOf())

    /**
     * The number of ranges the request adds.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun added(): Long = added.getRequired("added")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist_too_many_changes")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The most changes one request can make.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxChanges(): Long = maxChanges.getRequired("max_changes")

    /**
     * The number of ranges the request removes.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun removed(): Long = removed.getRequired("removed")

    /**
     * Returns the raw JSON value of [added].
     *
     * Unlike [added], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("added") @ExcludeMissing fun _added(): JsonField<Long> = added

    /**
     * Returns the raw JSON value of [maxChanges].
     *
     * Unlike [maxChanges], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_changes") @ExcludeMissing fun _maxChanges(): JsonField<Long> = maxChanges

    /**
     * Returns the raw JSON value of [removed].
     *
     * Unlike [removed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("removed") @ExcludeMissing fun _removed(): JsonField<Long> = removed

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
         * [BetaIpAllowlistTooManyChangesErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .added()
         * .maxChanges()
         * .removed()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaIpAllowlistTooManyChangesErrorDetails]. */
    class Builder internal constructor() {

        private var added: JsonField<Long>? = null
        private var errorCode: JsonValue = JsonValue.from("ip_allowlist_too_many_changes")
        private var maxChanges: JsonField<Long>? = null
        private var removed: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaIpAllowlistTooManyChangesErrorDetails: BetaIpAllowlistTooManyChangesErrorDetails
        ) = apply {
            added = betaIpAllowlistTooManyChangesErrorDetails.added
            errorCode = betaIpAllowlistTooManyChangesErrorDetails.errorCode
            maxChanges = betaIpAllowlistTooManyChangesErrorDetails.maxChanges
            removed = betaIpAllowlistTooManyChangesErrorDetails.removed
            additionalProperties =
                betaIpAllowlistTooManyChangesErrorDetails.additionalProperties.toMutableMap()
        }

        /** The number of ranges the request adds. */
        fun added(added: Long) = added(JsonField.of(added))

        /**
         * Sets [Builder.added] to an arbitrary JSON value.
         *
         * You should usually call [Builder.added] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun added(added: JsonField<Long>) = apply { this.added = added }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist_too_many_changes")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /** The most changes one request can make. */
        fun maxChanges(maxChanges: Long) = maxChanges(JsonField.of(maxChanges))

        /**
         * Sets [Builder.maxChanges] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxChanges] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxChanges(maxChanges: JsonField<Long>) = apply { this.maxChanges = maxChanges }

        /** The number of ranges the request removes. */
        fun removed(removed: Long) = removed(JsonField.of(removed))

        /**
         * Sets [Builder.removed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.removed] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun removed(removed: JsonField<Long>) = apply { this.removed = removed }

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
         * Returns an immutable instance of [BetaIpAllowlistTooManyChangesErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .added()
         * .maxChanges()
         * .removed()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistTooManyChangesErrorDetails =
            BetaIpAllowlistTooManyChangesErrorDetails(
                checkRequired("added", added),
                errorCode,
                checkRequired("maxChanges", maxChanges),
                checkRequired("removed", removed),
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
    fun validate(): BetaIpAllowlistTooManyChangesErrorDetails = apply {
        if (validated) {
            return@apply
        }

        added()
        _errorCode().let {
            if (it != JsonValue.from("ip_allowlist_too_many_changes")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        maxChanges()
        removed()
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
        (if (added.asKnown().isPresent) 1 else 0) +
            errorCode.let { if (it == JsonValue.from("ip_allowlist_too_many_changes")) 1 else 0 } +
            (if (maxChanges.asKnown().isPresent) 1 else 0) +
            (if (removed.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistTooManyChangesErrorDetails &&
            added == other.added &&
            errorCode == other.errorCode &&
            maxChanges == other.maxChanges &&
            removed == other.removed &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(added, errorCode, maxChanges, removed, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistTooManyChangesErrorDetails{added=$added, errorCode=$errorCode, maxChanges=$maxChanges, removed=$removed, additionalProperties=$additionalProperties}"
}
