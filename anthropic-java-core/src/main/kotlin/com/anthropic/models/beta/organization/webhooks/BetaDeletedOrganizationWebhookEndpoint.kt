package com.anthropic.models.beta.organization.webhooks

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

/** A deleted organization webhook endpoint. */
class BetaDeletedOrganizationWebhookEndpoint
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val type: JsonValue,
    private val webhookEndpointId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("webhook_endpoint_id")
        @ExcludeMissing
        webhookEndpointId: JsonField<String> = JsonMissing.of(),
    ) : this(id, type, webhookEndpointId, mutableMapOf())

    /**
     * ID of the deleted webhook endpoint.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("Use `webhook_endpoint_id` instead; `id` always has the same value.")
    fun id(): String = id.getRequired("id")

    /**
     * Always `webhook_endpoint_deleted`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("webhook_endpoint_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * ID of the deleted webhook endpoint.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun webhookEndpointId(): String = webhookEndpointId.getRequired("webhook_endpoint_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("Use `webhook_endpoint_id` instead; `id` always has the same value.")
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [webhookEndpointId].
     *
     * Unlike [webhookEndpointId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("webhook_endpoint_id")
    @ExcludeMissing
    fun _webhookEndpointId(): JsonField<String> = webhookEndpointId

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
         * [BetaDeletedOrganizationWebhookEndpoint].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .webhookEndpointId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaDeletedOrganizationWebhookEndpoint]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("webhook_endpoint_deleted")
        private var webhookEndpointId: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaDeletedOrganizationWebhookEndpoint: BetaDeletedOrganizationWebhookEndpoint
        ) = apply {
            id = betaDeletedOrganizationWebhookEndpoint.id
            type = betaDeletedOrganizationWebhookEndpoint.type
            webhookEndpointId = betaDeletedOrganizationWebhookEndpoint.webhookEndpointId
            additionalProperties =
                betaDeletedOrganizationWebhookEndpoint.additionalProperties.toMutableMap()
        }

        /** ID of the deleted webhook endpoint. */
        @Deprecated("Use `webhook_endpoint_id` instead; `id` always has the same value.")
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("Use `webhook_endpoint_id` instead; `id` always has the same value.")
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("webhook_endpoint_deleted")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** ID of the deleted webhook endpoint. */
        fun webhookEndpointId(webhookEndpointId: String) =
            webhookEndpointId(JsonField.of(webhookEndpointId))

        /**
         * Sets [Builder.webhookEndpointId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookEndpointId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun webhookEndpointId(webhookEndpointId: JsonField<String>) = apply {
            this.webhookEndpointId = webhookEndpointId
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
         * Returns an immutable instance of [BetaDeletedOrganizationWebhookEndpoint].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .webhookEndpointId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaDeletedOrganizationWebhookEndpoint =
            BetaDeletedOrganizationWebhookEndpoint(
                checkRequired("id", id),
                type,
                checkRequired("webhookEndpointId", webhookEndpointId),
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
    fun validate(): BetaDeletedOrganizationWebhookEndpoint = apply {
        if (validated) {
            return@apply
        }

        id()
        _type().let {
            if (it != JsonValue.from("webhook_endpoint_deleted")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        webhookEndpointId()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("webhook_endpoint_deleted")) 1 else 0 } +
            (if (webhookEndpointId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaDeletedOrganizationWebhookEndpoint &&
            id == other.id &&
            type == other.type &&
            webhookEndpointId == other.webhookEndpointId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, type, webhookEndpointId, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaDeletedOrganizationWebhookEndpoint{id=$id, type=$type, webhookEndpointId=$webhookEndpointId, additionalProperties=$additionalProperties}"
}
