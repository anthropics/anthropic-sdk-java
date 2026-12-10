package com.anthropic.models.beta.organization.spendlimits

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
 * An automatic raise on a per-user limit, set when a member's spend-limit increase request was
 * approved automatically. Anthropic reverts the limit some time after `expires_at`, unless it is
 * set to a different amount first.
 */
class BetaSpendLimitAutoRaise
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val expiresAt: JsonField<OffsetDateTime>,
    private val revertsTo: JsonField<BetaSpendLimitAutoRaiseRevertsTo>,
    private val spendLimitIncreaseRequestId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("expires_at")
        @ExcludeMissing
        expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("reverts_to")
        @ExcludeMissing
        revertsTo: JsonField<BetaSpendLimitAutoRaiseRevertsTo> = JsonMissing.of(),
        @JsonProperty("spend_limit_increase_request_id")
        @ExcludeMissing
        spendLimitIncreaseRequestId: JsonField<String> = JsonMissing.of(),
    ) : this(expiresAt, revertsTo, spendLimitIncreaseRequestId, mutableMapOf())

    /**
     * RFC 3339 datetime at which the raise expires: the start of the limit's next period. The limit
     * keeps the raised amount until Anthropic reverts it some time later, so this can be in the
     * past.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun expiresAt(): OffsetDateTime = expiresAt.getRequired("expires_at")

    /**
     * What the revert does: restore the member's earlier per-user amount, or remove this limit so
     * an inherited one applies again.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun revertsTo(): BetaSpendLimitAutoRaiseRevertsTo = revertsTo.getRequired("reverts_to")

    /**
     * Tagged ID (`slir_...`) of the spend-limit increase request whose automatic approval set this
     * limit.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun spendLimitIncreaseRequestId(): String =
        spendLimitIncreaseRequestId.getRequired("spend_limit_increase_request_id")

    /**
     * Returns the raw JSON value of [expiresAt].
     *
     * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expires_at")
    @ExcludeMissing
    fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

    /**
     * Returns the raw JSON value of [revertsTo].
     *
     * Unlike [revertsTo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reverts_to")
    @ExcludeMissing
    fun _revertsTo(): JsonField<BetaSpendLimitAutoRaiseRevertsTo> = revertsTo

    /**
     * Returns the raw JSON value of [spendLimitIncreaseRequestId].
     *
     * Unlike [spendLimitIncreaseRequestId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("spend_limit_increase_request_id")
    @ExcludeMissing
    fun _spendLimitIncreaseRequestId(): JsonField<String> = spendLimitIncreaseRequestId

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
         * Returns a mutable builder for constructing an instance of [BetaSpendLimitAutoRaise].
         *
         * The following fields are required:
         * ```java
         * .expiresAt()
         * .revertsTo()
         * .spendLimitIncreaseRequestId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaSpendLimitAutoRaise]. */
    class Builder internal constructor() {

        private var expiresAt: JsonField<OffsetDateTime>? = null
        private var revertsTo: JsonField<BetaSpendLimitAutoRaiseRevertsTo>? = null
        private var spendLimitIncreaseRequestId: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaSpendLimitAutoRaise: BetaSpendLimitAutoRaise) = apply {
            expiresAt = betaSpendLimitAutoRaise.expiresAt
            revertsTo = betaSpendLimitAutoRaise.revertsTo
            spendLimitIncreaseRequestId = betaSpendLimitAutoRaise.spendLimitIncreaseRequestId
            additionalProperties = betaSpendLimitAutoRaise.additionalProperties.toMutableMap()
        }

        /**
         * RFC 3339 datetime at which the raise expires: the start of the limit's next period. The
         * limit keeps the raised amount until Anthropic reverts it some time later, so this can be
         * in the past.
         */
        fun expiresAt(expiresAt: OffsetDateTime) = expiresAt(JsonField.of(expiresAt))

        /**
         * Sets [Builder.expiresAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply { this.expiresAt = expiresAt }

        /**
         * What the revert does: restore the member's earlier per-user amount, or remove this limit
         * so an inherited one applies again.
         */
        fun revertsTo(revertsTo: BetaSpendLimitAutoRaiseRevertsTo) =
            revertsTo(JsonField.of(revertsTo))

        /**
         * Sets [Builder.revertsTo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.revertsTo] with a well-typed
         * [BetaSpendLimitAutoRaiseRevertsTo] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun revertsTo(revertsTo: JsonField<BetaSpendLimitAutoRaiseRevertsTo>) = apply {
            this.revertsTo = revertsTo
        }

        /**
         * Alias for calling [revertsTo] with `BetaSpendLimitAutoRaiseRevertsTo.ofAmount(amount)`.
         */
        fun revertsTo(amount: BetaSpendLimitAutoRaiseRevertsToAmount) =
            revertsTo(BetaSpendLimitAutoRaiseRevertsTo.ofAmount(amount))

        /**
         * Alias for calling [revertsTo] with the following:
         * ```java
         * BetaSpendLimitAutoRaiseRevertsToAmount.builder()
         *     .amount(amount)
         *     .build()
         * ```
         */
        fun amountRevertsTo(amount: String) =
            revertsTo(BetaSpendLimitAutoRaiseRevertsToAmount.builder().amount(amount).build())

        /**
         * Alias for calling [revertsTo] with
         * `BetaSpendLimitAutoRaiseRevertsTo.ofInherited(inherited)`.
         */
        fun revertsTo(inherited: BetaSpendLimitAutoRaiseRevertsToInherited) =
            revertsTo(BetaSpendLimitAutoRaiseRevertsTo.ofInherited(inherited))

        /**
         * Tagged ID (`slir_...`) of the spend-limit increase request whose automatic approval set
         * this limit.
         */
        fun spendLimitIncreaseRequestId(spendLimitIncreaseRequestId: String) =
            spendLimitIncreaseRequestId(JsonField.of(spendLimitIncreaseRequestId))

        /**
         * Sets [Builder.spendLimitIncreaseRequestId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendLimitIncreaseRequestId] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun spendLimitIncreaseRequestId(spendLimitIncreaseRequestId: JsonField<String>) = apply {
            this.spendLimitIncreaseRequestId = spendLimitIncreaseRequestId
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
         * Returns an immutable instance of [BetaSpendLimitAutoRaise].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .expiresAt()
         * .revertsTo()
         * .spendLimitIncreaseRequestId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaSpendLimitAutoRaise =
            BetaSpendLimitAutoRaise(
                checkRequired("expiresAt", expiresAt),
                checkRequired("revertsTo", revertsTo),
                checkRequired("spendLimitIncreaseRequestId", spendLimitIncreaseRequestId),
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
    fun validate(): BetaSpendLimitAutoRaise = apply {
        if (validated) {
            return@apply
        }

        expiresAt()
        revertsTo().validate()
        spendLimitIncreaseRequestId()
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
        (if (expiresAt.asKnown().isPresent) 1 else 0) +
            (revertsTo.asKnown().getOrNull()?.validity() ?: 0) +
            (if (spendLimitIncreaseRequestId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaSpendLimitAutoRaise &&
            expiresAt == other.expiresAt &&
            revertsTo == other.revertsTo &&
            spendLimitIncreaseRequestId == other.spendLimitIncreaseRequestId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(expiresAt, revertsTo, spendLimitIncreaseRequestId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaSpendLimitAutoRaise{expiresAt=$expiresAt, revertsTo=$revertsTo, spendLimitIncreaseRequestId=$spendLimitIncreaseRequestId, additionalProperties=$additionalProperties}"
}
