package com.anthropic.models.beta.sessions.events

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
 * The client already approved this version of the MCP skill in this session. The agent can read the
 * skill, and evaluated_permission is "allow".
 */
class BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val confirmationId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("confirmation_id")
        @ExcludeMissing
        confirmationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(confirmationId, type, mutableMapOf())

    /**
     * The id of the `user.mcp_skill_confirmation` event that gave the approval.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun confirmationId(): String = confirmationId.getRequired("confirmation_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("previously_confirmed")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [confirmationId].
     *
     * Unlike [confirmationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("confirmation_id")
    @ExcludeMissing
    fun _confirmationId(): JsonField<String> = confirmationId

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
         * [BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed].
         *
         * The following fields are required:
         * ```java
         * .confirmationId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of
         * [BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed] with the required
         * [confirmationId] set to the given value.
         */
        @JvmStatic fun of(confirmationId: String) = builder().confirmationId(confirmationId).build()
    }

    /** A builder for [BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed]. */
    class Builder internal constructor() {

        private var confirmationId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("previously_confirmed")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed:
                BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed
        ) = apply {
            confirmationId = betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.confirmationId
            type = betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.type
            additionalProperties =
                betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.additionalProperties
                    .toMutableMap()
        }

        /** The id of the `user.mcp_skill_confirmation` event that gave the approval. */
        fun confirmationId(confirmationId: String) = confirmationId(JsonField.of(confirmationId))

        /**
         * Sets [Builder.confirmationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.confirmationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun confirmationId(confirmationId: JsonField<String>) = apply {
            this.confirmationId = confirmationId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("previously_confirmed")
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
         * Returns an immutable instance of
         * [BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .confirmationId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed =
            BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed(
                checkRequired("confirmationId", confirmationId),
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
    fun validate(): BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed = apply {
        if (validated) {
            return@apply
        }

        confirmationId()
        _type().let {
            if (it != JsonValue.from("previously_confirmed")) {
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
        (if (confirmationId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("previously_confirmed")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed &&
            confirmationId == other.confirmationId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(confirmationId, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed{confirmationId=$confirmationId, type=$type, additionalProperties=$additionalProperties}"
}
