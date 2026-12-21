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

/** This refusal has a token for another model. */
class BetaResumptionAvailableOnOtherModel
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val token: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(token, type, mutableMapOf())

    /**
     * Opaque token that lets another model take over the turn. Send the request again with `model`
     * set to a permitted fallback target of the model that refused, without `fallbacks`, and with
     * `resumption` set to `{"type": "enabled", "token": "..."}`, using this value as the token. To
     * continue the turn, end `messages` in all of the complete blocks of the turn. To start again,
     * send none of them. The token expires 5 minutes after the refusal.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun token(): String = token.getRequired("token")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("available_on_other_model")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [token].
     *
     * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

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
         * [BetaResumptionAvailableOnOtherModel].
         *
         * The following fields are required:
         * ```java
         * .token()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaResumptionAvailableOnOtherModel] with the required
         * [token] set to the given value.
         */
        @JvmStatic fun of(token: String) = builder().token(token).build()
    }

    /** A builder for [BetaResumptionAvailableOnOtherModel]. */
    class Builder internal constructor() {

        private var token: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("available_on_other_model")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaResumptionAvailableOnOtherModel: BetaResumptionAvailableOnOtherModel
        ) = apply {
            token = betaResumptionAvailableOnOtherModel.token
            type = betaResumptionAvailableOnOtherModel.type
            additionalProperties =
                betaResumptionAvailableOnOtherModel.additionalProperties.toMutableMap()
        }

        /**
         * Opaque token that lets another model take over the turn. Send the request again with
         * `model` set to a permitted fallback target of the model that refused, without
         * `fallbacks`, and with `resumption` set to `{"type": "enabled", "token": "..."}`, using
         * this value as the token. To continue the turn, end `messages` in all of the complete
         * blocks of the turn. To start again, send none of them. The token expires 5 minutes after
         * the refusal.
         */
        fun token(token: String) = token(JsonField.of(token))

        /**
         * Sets [Builder.token] to an arbitrary JSON value.
         *
         * You should usually call [Builder.token] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun token(token: JsonField<String>) = apply { this.token = token }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("available_on_other_model")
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
         * Returns an immutable instance of [BetaResumptionAvailableOnOtherModel].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .token()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaResumptionAvailableOnOtherModel =
            BetaResumptionAvailableOnOtherModel(
                checkRequired("token", token),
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
    fun validate(): BetaResumptionAvailableOnOtherModel = apply {
        if (validated) {
            return@apply
        }

        token()
        _type().let {
            if (it != JsonValue.from("available_on_other_model")) {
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
        (if (token.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("available_on_other_model")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaResumptionAvailableOnOtherModel &&
            token == other.token &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(token, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaResumptionAvailableOnOtherModel{token=$token, type=$type, additionalProperties=$additionalProperties}"
}
