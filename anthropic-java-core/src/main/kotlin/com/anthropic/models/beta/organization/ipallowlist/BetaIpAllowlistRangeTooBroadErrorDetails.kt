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

/** A range the request adds is broader than the API accepts. */
class BetaIpAllowlistRangeTooBroadErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val ipRange: JsonField<String>,
    private val minPrefixLength: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("ip_range") @ExcludeMissing ipRange: JsonField<String> = JsonMissing.of(),
        @JsonProperty("min_prefix_length")
        @ExcludeMissing
        minPrefixLength: JsonField<Long> = JsonMissing.of(),
    ) : this(errorCode, ipRange, minPrefixLength, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist_range_too_broad")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The range, normalized.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRange(): String = ipRange.getRequired("ip_range")

    /**
     * The shortest prefix accepted for the range's IP version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun minPrefixLength(): Long = minPrefixLength.getRequired("min_prefix_length")

    /**
     * Returns the raw JSON value of [ipRange].
     *
     * Unlike [ipRange], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ip_range") @ExcludeMissing fun _ipRange(): JsonField<String> = ipRange

    /**
     * Returns the raw JSON value of [minPrefixLength].
     *
     * Unlike [minPrefixLength], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("min_prefix_length")
    @ExcludeMissing
    fun _minPrefixLength(): JsonField<Long> = minPrefixLength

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
         * [BetaIpAllowlistRangeTooBroadErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .ipRange()
         * .minPrefixLength()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaIpAllowlistRangeTooBroadErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("ip_allowlist_range_too_broad")
        private var ipRange: JsonField<String>? = null
        private var minPrefixLength: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaIpAllowlistRangeTooBroadErrorDetails: BetaIpAllowlistRangeTooBroadErrorDetails
        ) = apply {
            errorCode = betaIpAllowlistRangeTooBroadErrorDetails.errorCode
            ipRange = betaIpAllowlistRangeTooBroadErrorDetails.ipRange
            minPrefixLength = betaIpAllowlistRangeTooBroadErrorDetails.minPrefixLength
            additionalProperties =
                betaIpAllowlistRangeTooBroadErrorDetails.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist_range_too_broad")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /** The range, normalized. */
        fun ipRange(ipRange: String) = ipRange(JsonField.of(ipRange))

        /**
         * Sets [Builder.ipRange] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRange] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ipRange(ipRange: JsonField<String>) = apply { this.ipRange = ipRange }

        /** The shortest prefix accepted for the range's IP version. */
        fun minPrefixLength(minPrefixLength: Long) = minPrefixLength(JsonField.of(minPrefixLength))

        /**
         * Sets [Builder.minPrefixLength] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minPrefixLength] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun minPrefixLength(minPrefixLength: JsonField<Long>) = apply {
            this.minPrefixLength = minPrefixLength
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
         * Returns an immutable instance of [BetaIpAllowlistRangeTooBroadErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .ipRange()
         * .minPrefixLength()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistRangeTooBroadErrorDetails =
            BetaIpAllowlistRangeTooBroadErrorDetails(
                errorCode,
                checkRequired("ipRange", ipRange),
                checkRequired("minPrefixLength", minPrefixLength),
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
    fun validate(): BetaIpAllowlistRangeTooBroadErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("ip_allowlist_range_too_broad")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        ipRange()
        minPrefixLength()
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
        errorCode.let { if (it == JsonValue.from("ip_allowlist_range_too_broad")) 1 else 0 } +
            (if (ipRange.asKnown().isPresent) 1 else 0) +
            (if (minPrefixLength.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistRangeTooBroadErrorDetails &&
            errorCode == other.errorCode &&
            ipRange == other.ipRange &&
            minPrefixLength == other.minPrefixLength &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(errorCode, ipRange, minPrefixLength, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistRangeTooBroadErrorDetails{errorCode=$errorCode, ipRange=$ipRange, minPrefixLength=$minPrefixLength, additionalProperties=$additionalProperties}"
}
