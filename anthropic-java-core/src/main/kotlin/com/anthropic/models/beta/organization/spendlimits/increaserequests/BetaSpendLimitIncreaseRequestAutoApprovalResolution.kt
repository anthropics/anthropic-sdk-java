package com.anthropic.models.beta.organization.spendlimits.increaserequests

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
 * The request was approved automatically under the organization's auto-approval setting. The
 * member's per-user limit for the request's `period` was raised by a fixed amount for the rest of
 * that period. While the raise is in place, that limit's `auto_raise` field says when it expires.
 */
class BetaSpendLimitIncreaseRequestAutoApprovalResolution
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val amount: JsonField<String>,
    private val currency: JsonField<String>,
    private val increaseAmount: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("amount") @ExcludeMissing amount: JsonField<String> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<String> = JsonMissing.of(),
        @JsonProperty("increase_amount")
        @ExcludeMissing
        increaseAmount: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(amount, currency, increaseAmount, type, mutableMapOf())

    /**
     * The per-user limit the approval set, as a non-negative integer decimal string in the minor
     * unit of `currency`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun amount(): String = amount.getRequired("amount")

    /**
     * ISO 4217 code of the currency of `amount` and `increase_amount`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currency(): String = currency.getRequired("currency")

    /**
     * What the approval added to the limit that stopped the member, as a non-negative integer
     * decimal string in the minor unit of `currency`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun increaseAmount(): String = increaseAmount.getRequired("increase_amount")

    /**
     * Always `auto_approval` for this variant.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("auto_approval")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [amount].
     *
     * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

    /**
     * Returns the raw JSON value of [increaseAmount].
     *
     * Unlike [increaseAmount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("increase_amount")
    @ExcludeMissing
    fun _increaseAmount(): JsonField<String> = increaseAmount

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
         * [BetaSpendLimitIncreaseRequestAutoApprovalResolution].
         *
         * The following fields are required:
         * ```java
         * .amount()
         * .currency()
         * .increaseAmount()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaSpendLimitIncreaseRequestAutoApprovalResolution]. */
    class Builder internal constructor() {

        private var amount: JsonField<String>? = null
        private var currency: JsonField<String>? = null
        private var increaseAmount: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("auto_approval")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaSpendLimitIncreaseRequestAutoApprovalResolution:
                BetaSpendLimitIncreaseRequestAutoApprovalResolution
        ) = apply {
            amount = betaSpendLimitIncreaseRequestAutoApprovalResolution.amount
            currency = betaSpendLimitIncreaseRequestAutoApprovalResolution.currency
            increaseAmount = betaSpendLimitIncreaseRequestAutoApprovalResolution.increaseAmount
            type = betaSpendLimitIncreaseRequestAutoApprovalResolution.type
            additionalProperties =
                betaSpendLimitIncreaseRequestAutoApprovalResolution.additionalProperties
                    .toMutableMap()
        }

        /**
         * The per-user limit the approval set, as a non-negative integer decimal string in the
         * minor unit of `currency`.
         */
        fun amount(amount: String) = amount(JsonField.of(amount))

        /**
         * Sets [Builder.amount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.amount] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun amount(amount: JsonField<String>) = apply { this.amount = amount }

        /** ISO 4217 code of the currency of `amount` and `increase_amount`. */
        fun currency(currency: String) = currency(JsonField.of(currency))

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun currency(currency: JsonField<String>) = apply { this.currency = currency }

        /**
         * What the approval added to the limit that stopped the member, as a non-negative integer
         * decimal string in the minor unit of `currency`.
         */
        fun increaseAmount(increaseAmount: String) = increaseAmount(JsonField.of(increaseAmount))

        /**
         * Sets [Builder.increaseAmount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.increaseAmount] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun increaseAmount(increaseAmount: JsonField<String>) = apply {
            this.increaseAmount = increaseAmount
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("auto_approval")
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
         * Returns an immutable instance of [BetaSpendLimitIncreaseRequestAutoApprovalResolution].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .amount()
         * .currency()
         * .increaseAmount()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaSpendLimitIncreaseRequestAutoApprovalResolution =
            BetaSpendLimitIncreaseRequestAutoApprovalResolution(
                checkRequired("amount", amount),
                checkRequired("currency", currency),
                checkRequired("increaseAmount", increaseAmount),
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
    fun validate(): BetaSpendLimitIncreaseRequestAutoApprovalResolution = apply {
        if (validated) {
            return@apply
        }

        amount()
        currency()
        increaseAmount()
        _type().let {
            if (it != JsonValue.from("auto_approval")) {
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
        (if (amount.asKnown().isPresent) 1 else 0) +
            (if (currency.asKnown().isPresent) 1 else 0) +
            (if (increaseAmount.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("auto_approval")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaSpendLimitIncreaseRequestAutoApprovalResolution &&
            amount == other.amount &&
            currency == other.currency &&
            increaseAmount == other.increaseAmount &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(amount, currency, increaseAmount, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaSpendLimitIncreaseRequestAutoApprovalResolution{amount=$amount, currency=$currency, increaseAmount=$increaseAmount, type=$type, additionalProperties=$additionalProperties}"
}
