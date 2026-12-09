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

/** The list is enforced, and the new list leaves out the address the request came from. */
class BetaIpAllowlistWouldLockOutErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val currentIp: JsonField<String>,
    private val errorCode: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("current_ip") @ExcludeMissing currentIp: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
    ) : this(currentIp, errorCode, mutableMapOf())

    /**
     * The address the request came from.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currentIp(): String = currentIp.getRequired("current_ip")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist_would_lock_out")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Returns the raw JSON value of [currentIp].
     *
     * Unlike [currentIp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("current_ip") @ExcludeMissing fun _currentIp(): JsonField<String> = currentIp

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
         * [BetaIpAllowlistWouldLockOutErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .currentIp()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaIpAllowlistWouldLockOutErrorDetails] with the
         * required [currentIp] set to the given value.
         */
        @JvmStatic fun of(currentIp: String) = builder().currentIp(currentIp).build()
    }

    /** A builder for [BetaIpAllowlistWouldLockOutErrorDetails]. */
    class Builder internal constructor() {

        private var currentIp: JsonField<String>? = null
        private var errorCode: JsonValue = JsonValue.from("ip_allowlist_would_lock_out")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaIpAllowlistWouldLockOutErrorDetails: BetaIpAllowlistWouldLockOutErrorDetails
        ) = apply {
            currentIp = betaIpAllowlistWouldLockOutErrorDetails.currentIp
            errorCode = betaIpAllowlistWouldLockOutErrorDetails.errorCode
            additionalProperties =
                betaIpAllowlistWouldLockOutErrorDetails.additionalProperties.toMutableMap()
        }

        /** The address the request came from. */
        fun currentIp(currentIp: String) = currentIp(JsonField.of(currentIp))

        /**
         * Sets [Builder.currentIp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currentIp] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currentIp(currentIp: JsonField<String>) = apply { this.currentIp = currentIp }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist_would_lock_out")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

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
         * Returns an immutable instance of [BetaIpAllowlistWouldLockOutErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .currentIp()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistWouldLockOutErrorDetails =
            BetaIpAllowlistWouldLockOutErrorDetails(
                checkRequired("currentIp", currentIp),
                errorCode,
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
    fun validate(): BetaIpAllowlistWouldLockOutErrorDetails = apply {
        if (validated) {
            return@apply
        }

        currentIp()
        _errorCode().let {
            if (it != JsonValue.from("ip_allowlist_would_lock_out")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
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
        (if (currentIp.asKnown().isPresent) 1 else 0) +
            errorCode.let { if (it == JsonValue.from("ip_allowlist_would_lock_out")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistWouldLockOutErrorDetails &&
            currentIp == other.currentIp &&
            errorCode == other.errorCode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(currentIp, errorCode, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistWouldLockOutErrorDetails{currentIp=$currentIp, errorCode=$errorCode, additionalProperties=$additionalProperties}"
}
