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

/** Two elements of `ip_ranges` are the same network. */
class BetaIpAllowlistDuplicateRangeErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val ipRange: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("ip_range") @ExcludeMissing ipRange: JsonField<String> = JsonMissing.of(),
    ) : this(errorCode, ipRange, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist_duplicate_range")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The network, normalized.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRange(): String = ipRange.getRequired("ip_range")

    /**
     * Returns the raw JSON value of [ipRange].
     *
     * Unlike [ipRange], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ip_range") @ExcludeMissing fun _ipRange(): JsonField<String> = ipRange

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
         * [BetaIpAllowlistDuplicateRangeErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .ipRange()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaIpAllowlistDuplicateRangeErrorDetails] with the
         * required [ipRange] set to the given value.
         */
        @JvmStatic fun of(ipRange: String) = builder().ipRange(ipRange).build()
    }

    /** A builder for [BetaIpAllowlistDuplicateRangeErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("ip_allowlist_duplicate_range")
        private var ipRange: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaIpAllowlistDuplicateRangeErrorDetails: BetaIpAllowlistDuplicateRangeErrorDetails
        ) = apply {
            errorCode = betaIpAllowlistDuplicateRangeErrorDetails.errorCode
            ipRange = betaIpAllowlistDuplicateRangeErrorDetails.ipRange
            additionalProperties =
                betaIpAllowlistDuplicateRangeErrorDetails.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist_duplicate_range")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /** The network, normalized. */
        fun ipRange(ipRange: String) = ipRange(JsonField.of(ipRange))

        /**
         * Sets [Builder.ipRange] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRange] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ipRange(ipRange: JsonField<String>) = apply { this.ipRange = ipRange }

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
         * Returns an immutable instance of [BetaIpAllowlistDuplicateRangeErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .ipRange()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistDuplicateRangeErrorDetails =
            BetaIpAllowlistDuplicateRangeErrorDetails(
                errorCode,
                checkRequired("ipRange", ipRange),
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
    fun validate(): BetaIpAllowlistDuplicateRangeErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("ip_allowlist_duplicate_range")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        ipRange()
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
        errorCode.let { if (it == JsonValue.from("ip_allowlist_duplicate_range")) 1 else 0 } +
            (if (ipRange.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistDuplicateRangeErrorDetails &&
            errorCode == other.errorCode &&
            ipRange == other.ipRange &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(errorCode, ipRange, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistDuplicateRangeErrorDetails{errorCode=$errorCode, ipRange=$ipRange, additionalProperties=$additionalProperties}"
}
