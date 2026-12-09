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

/** The list would grow past the most ranges it can hold. */
class BetaIpAllowlistTooManyRangesErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val maxRanges: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("max_ranges") @ExcludeMissing maxRanges: JsonField<Long> = JsonMissing.of(),
    ) : this(errorCode, maxRanges, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist_too_many_ranges")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The most ranges the list can hold.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxRanges(): Long = maxRanges.getRequired("max_ranges")

    /**
     * Returns the raw JSON value of [maxRanges].
     *
     * Unlike [maxRanges], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_ranges") @ExcludeMissing fun _maxRanges(): JsonField<Long> = maxRanges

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
         * [BetaIpAllowlistTooManyRangesErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .maxRanges()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaIpAllowlistTooManyRangesErrorDetails] with the
         * required [maxRanges] set to the given value.
         */
        @JvmStatic fun of(maxRanges: Long) = builder().maxRanges(maxRanges).build()
    }

    /** A builder for [BetaIpAllowlistTooManyRangesErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("ip_allowlist_too_many_ranges")
        private var maxRanges: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaIpAllowlistTooManyRangesErrorDetails: BetaIpAllowlistTooManyRangesErrorDetails
        ) = apply {
            errorCode = betaIpAllowlistTooManyRangesErrorDetails.errorCode
            maxRanges = betaIpAllowlistTooManyRangesErrorDetails.maxRanges
            additionalProperties =
                betaIpAllowlistTooManyRangesErrorDetails.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist_too_many_ranges")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /** The most ranges the list can hold. */
        fun maxRanges(maxRanges: Long) = maxRanges(JsonField.of(maxRanges))

        /**
         * Sets [Builder.maxRanges] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxRanges] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxRanges(maxRanges: JsonField<Long>) = apply { this.maxRanges = maxRanges }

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
         * Returns an immutable instance of [BetaIpAllowlistTooManyRangesErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .maxRanges()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistTooManyRangesErrorDetails =
            BetaIpAllowlistTooManyRangesErrorDetails(
                errorCode,
                checkRequired("maxRanges", maxRanges),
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
    fun validate(): BetaIpAllowlistTooManyRangesErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("ip_allowlist_too_many_ranges")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        maxRanges()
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
        errorCode.let { if (it == JsonValue.from("ip_allowlist_too_many_ranges")) 1 else 0 } +
            (if (maxRanges.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistTooManyRangesErrorDetails &&
            errorCode == other.errorCode &&
            maxRanges == other.maxRanges &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(errorCode, maxRanges, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistTooManyRangesErrorDetails{errorCode=$errorCode, maxRanges=$maxRanges, additionalProperties=$additionalProperties}"
}
