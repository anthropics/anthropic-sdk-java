package com.anthropic.models.beta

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

/** Another credential of the Bundle has the same `allowed_hosts` and `path_prefixes`. */
class BetaCredentialAlreadyExistsErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val credentialId: JsonField<String>,
    private val errorCode: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("credential_id")
        @ExcludeMissing
        credentialId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
    ) : this(credentialId, errorCode, mutableMapOf())

    /**
     * That credential's identifier, starting with `apc_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun credentialId(): String = credentialId.getRequired("credential_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("credential_already_exists")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Returns the raw JSON value of [credentialId].
     *
     * Unlike [credentialId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("credential_id")
    @ExcludeMissing
    fun _credentialId(): JsonField<String> = credentialId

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
         * [BetaCredentialAlreadyExistsErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .credentialId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaCredentialAlreadyExistsErrorDetails] with the
         * required [credentialId] set to the given value.
         */
        @JvmStatic fun of(credentialId: String) = builder().credentialId(credentialId).build()
    }

    /** A builder for [BetaCredentialAlreadyExistsErrorDetails]. */
    class Builder internal constructor() {

        private var credentialId: JsonField<String>? = null
        private var errorCode: JsonValue = JsonValue.from("credential_already_exists")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaCredentialAlreadyExistsErrorDetails: BetaCredentialAlreadyExistsErrorDetails
        ) = apply {
            credentialId = betaCredentialAlreadyExistsErrorDetails.credentialId
            errorCode = betaCredentialAlreadyExistsErrorDetails.errorCode
            additionalProperties =
                betaCredentialAlreadyExistsErrorDetails.additionalProperties.toMutableMap()
        }

        /** That credential's identifier, starting with `apc_`. */
        fun credentialId(credentialId: String) = credentialId(JsonField.of(credentialId))

        /**
         * Sets [Builder.credentialId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.credentialId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun credentialId(credentialId: JsonField<String>) = apply {
            this.credentialId = credentialId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("credential_already_exists")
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
         * Returns an immutable instance of [BetaCredentialAlreadyExistsErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .credentialId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaCredentialAlreadyExistsErrorDetails =
            BetaCredentialAlreadyExistsErrorDetails(
                checkRequired("credentialId", credentialId),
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
    fun validate(): BetaCredentialAlreadyExistsErrorDetails = apply {
        if (validated) {
            return@apply
        }

        credentialId()
        _errorCode().let {
            if (it != JsonValue.from("credential_already_exists")) {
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
        (if (credentialId.asKnown().isPresent) 1 else 0) +
            errorCode.let { if (it == JsonValue.from("credential_already_exists")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaCredentialAlreadyExistsErrorDetails &&
            credentialId == other.credentialId &&
            errorCode == other.errorCode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(credentialId, errorCode, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaCredentialAlreadyExistsErrorDetails{credentialId=$credentialId, errorCode=$errorCode, additionalProperties=$additionalProperties}"
}
