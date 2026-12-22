package com.anthropic.models.beta.messages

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
import kotlin.jvm.optionals.getOrNull

/** The response reached the server timeout. */
class BetaServerTimeoutStopDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val resumption: JsonField<BetaStopDetailsResumption>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("resumption")
        @ExcludeMissing
        resumption: JsonField<BetaStopDetailsResumption> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(resumption, type, mutableMapOf())

    /**
     * Whether this stop has a token.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun resumption(): BetaStopDetailsResumption = resumption.getRequired("resumption")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("server_timeout")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [resumption].
     *
     * Unlike [resumption], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resumption")
    @ExcludeMissing
    fun _resumption(): JsonField<BetaStopDetailsResumption> = resumption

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
         * Returns a mutable builder for constructing an instance of [BetaServerTimeoutStopDetails].
         *
         * The following fields are required:
         * ```java
         * .resumption()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaServerTimeoutStopDetails] with the required
         * [resumption] set to the given value.
         */
        @JvmStatic
        fun of(resumption: BetaStopDetailsResumption) = builder().resumption(resumption).build()

        /** Alias for calling [of] with `BetaStopDetailsResumption.ofAvailable(available)`. */
        @JvmStatic
        fun of(available: BetaResumptionAvailable) =
            of(BetaStopDetailsResumption.ofAvailable(available))

        /** Alias for calling [of] with `BetaStopDetailsResumption.ofUnavailable(unavailable)`. */
        @JvmStatic
        fun of(unavailable: BetaResumptionUnavailable) =
            of(BetaStopDetailsResumption.ofUnavailable(unavailable))
    }

    /** A builder for [BetaServerTimeoutStopDetails]. */
    class Builder internal constructor() {

        private var resumption: JsonField<BetaStopDetailsResumption>? = null
        private var type: JsonValue = JsonValue.from("server_timeout")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaServerTimeoutStopDetails: BetaServerTimeoutStopDetails) = apply {
            resumption = betaServerTimeoutStopDetails.resumption
            type = betaServerTimeoutStopDetails.type
            additionalProperties = betaServerTimeoutStopDetails.additionalProperties.toMutableMap()
        }

        /** Whether this stop has a token. */
        fun resumption(resumption: BetaStopDetailsResumption) = resumption(JsonField.of(resumption))

        /**
         * Sets [Builder.resumption] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resumption] with a well-typed
         * [BetaStopDetailsResumption] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun resumption(resumption: JsonField<BetaStopDetailsResumption>) = apply {
            this.resumption = resumption
        }

        /**
         * Alias for calling [resumption] with `BetaStopDetailsResumption.ofAvailable(available)`.
         */
        fun resumption(available: BetaResumptionAvailable) =
            resumption(BetaStopDetailsResumption.ofAvailable(available))

        /**
         * Alias for calling [resumption] with the following:
         * ```java
         * BetaResumptionAvailable.builder()
         *     .token(token)
         *     .build()
         * ```
         */
        fun availableResumption(token: String) =
            resumption(BetaResumptionAvailable.builder().token(token).build())

        /**
         * Alias for calling [resumption] with
         * `BetaStopDetailsResumption.ofUnavailable(unavailable)`.
         */
        fun resumption(unavailable: BetaResumptionUnavailable) =
            resumption(BetaStopDetailsResumption.ofUnavailable(unavailable))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("server_timeout")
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
         * Returns an immutable instance of [BetaServerTimeoutStopDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .resumption()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaServerTimeoutStopDetails =
            BetaServerTimeoutStopDetails(
                checkRequired("resumption", resumption),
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
    fun validate(): BetaServerTimeoutStopDetails = apply {
        if (validated) {
            return@apply
        }

        resumption().validate()
        _type().let {
            if (it != JsonValue.from("server_timeout")) {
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
        (resumption.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("server_timeout")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaServerTimeoutStopDetails &&
            resumption == other.resumption &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(resumption, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaServerTimeoutStopDetails{resumption=$resumption, type=$type, additionalProperties=$additionalProperties}"
}
