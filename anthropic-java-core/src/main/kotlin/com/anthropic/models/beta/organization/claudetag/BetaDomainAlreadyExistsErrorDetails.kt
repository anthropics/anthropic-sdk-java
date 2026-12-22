package com.anthropic.models.beta.organization.claudetag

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

/** Another Bundle Domain of the Bundle has the same `match` and `action`. */
class BetaDomainAlreadyExistsErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val domainId: JsonField<String>,
    private val errorCode: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("domain_id") @ExcludeMissing domainId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
    ) : this(domainId, errorCode, mutableMapOf())

    /**
     * That Bundle Domain's identifier, starting with `apr_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun domainId(): String = domainId.getRequired("domain_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("domain_already_exists")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Returns the raw JSON value of [domainId].
     *
     * Unlike [domainId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("domain_id") @ExcludeMissing fun _domainId(): JsonField<String> = domainId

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
         * [BetaDomainAlreadyExistsErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .domainId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaDomainAlreadyExistsErrorDetails] with the required
         * [domainId] set to the given value.
         */
        @JvmStatic fun of(domainId: String) = builder().domainId(domainId).build()
    }

    /** A builder for [BetaDomainAlreadyExistsErrorDetails]. */
    class Builder internal constructor() {

        private var domainId: JsonField<String>? = null
        private var errorCode: JsonValue = JsonValue.from("domain_already_exists")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaDomainAlreadyExistsErrorDetails: BetaDomainAlreadyExistsErrorDetails
        ) = apply {
            domainId = betaDomainAlreadyExistsErrorDetails.domainId
            errorCode = betaDomainAlreadyExistsErrorDetails.errorCode
            additionalProperties =
                betaDomainAlreadyExistsErrorDetails.additionalProperties.toMutableMap()
        }

        /** That Bundle Domain's identifier, starting with `apr_`. */
        fun domainId(domainId: String) = domainId(JsonField.of(domainId))

        /**
         * Sets [Builder.domainId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.domainId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun domainId(domainId: JsonField<String>) = apply { this.domainId = domainId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("domain_already_exists")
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
         * Returns an immutable instance of [BetaDomainAlreadyExistsErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .domainId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaDomainAlreadyExistsErrorDetails =
            BetaDomainAlreadyExistsErrorDetails(
                checkRequired("domainId", domainId),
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
    fun validate(): BetaDomainAlreadyExistsErrorDetails = apply {
        if (validated) {
            return@apply
        }

        domainId()
        _errorCode().let {
            if (it != JsonValue.from("domain_already_exists")) {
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
        (if (domainId.asKnown().isPresent) 1 else 0) +
            errorCode.let { if (it == JsonValue.from("domain_already_exists")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaDomainAlreadyExistsErrorDetails &&
            domainId == other.domainId &&
            errorCode == other.errorCode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(domainId, errorCode, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaDomainAlreadyExistsErrorDetails{domainId=$domainId, errorCode=$errorCode, additionalProperties=$additionalProperties}"
}
