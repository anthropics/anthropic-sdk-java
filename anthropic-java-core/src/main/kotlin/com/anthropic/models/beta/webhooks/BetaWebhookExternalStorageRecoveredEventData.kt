package com.anthropic.models.beta.webhooks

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

class BetaWebhookExternalStorageRecoveredEventData
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val externalStorageId: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("external_storage_id")
        @ExcludeMissing
        externalStorageId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, externalStorageId, organizationId, type, mutableMapOf())

    /**
     * ID of the resource named by the prefix of `type`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated(
        "Use the field named for the event's resource instead, such as `session_id` on a session event."
    )
    fun id(): String = id.getRequired("id")

    /**
     * ID (`estrg_...`) of the External Storage whose bucket failed Anthropic's check or passes it
     * again.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun externalStorageId(): String = externalStorageId.getRequired("external_storage_id")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): String = organizationId.getRequired("organization_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("external_storage.recovered")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated(
        "Use the field named for the event's resource instead, such as `session_id` on a session event."
    )
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [externalStorageId].
     *
     * Unlike [externalStorageId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("external_storage_id")
    @ExcludeMissing
    fun _externalStorageId(): JsonField<String> = externalStorageId

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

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
         * [BetaWebhookExternalStorageRecoveredEventData].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .externalStorageId()
         * .organizationId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaWebhookExternalStorageRecoveredEventData]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var externalStorageId: JsonField<String>? = null
        private var organizationId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("external_storage.recovered")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaWebhookExternalStorageRecoveredEventData:
                BetaWebhookExternalStorageRecoveredEventData
        ) = apply {
            id = betaWebhookExternalStorageRecoveredEventData.id
            externalStorageId = betaWebhookExternalStorageRecoveredEventData.externalStorageId
            organizationId = betaWebhookExternalStorageRecoveredEventData.organizationId
            type = betaWebhookExternalStorageRecoveredEventData.type
            additionalProperties =
                betaWebhookExternalStorageRecoveredEventData.additionalProperties.toMutableMap()
        }

        /** ID of the resource named by the prefix of `type`. */
        @Deprecated(
            "Use the field named for the event's resource instead, such as `session_id` on a session event."
        )
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated(
            "Use the field named for the event's resource instead, such as `session_id` on a session event."
        )
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * ID (`estrg_...`) of the External Storage whose bucket failed Anthropic's check or passes
         * it again.
         */
        fun externalStorageId(externalStorageId: String) =
            externalStorageId(JsonField.of(externalStorageId))

        /**
         * Sets [Builder.externalStorageId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalStorageId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun externalStorageId(externalStorageId: JsonField<String>) = apply {
            this.externalStorageId = externalStorageId
        }

        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("external_storage.recovered")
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
         * Returns an immutable instance of [BetaWebhookExternalStorageRecoveredEventData].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .externalStorageId()
         * .organizationId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaWebhookExternalStorageRecoveredEventData =
            BetaWebhookExternalStorageRecoveredEventData(
                checkRequired("id", id),
                checkRequired("externalStorageId", externalStorageId),
                checkRequired("organizationId", organizationId),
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
    fun validate(): BetaWebhookExternalStorageRecoveredEventData = apply {
        if (validated) {
            return@apply
        }

        id()
        externalStorageId()
        organizationId()
        _type().let {
            if (it != JsonValue.from("external_storage.recovered")) {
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (externalStorageId.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("external_storage.recovered")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaWebhookExternalStorageRecoveredEventData &&
            id == other.id &&
            externalStorageId == other.externalStorageId &&
            organizationId == other.organizationId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, externalStorageId, organizationId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaWebhookExternalStorageRecoveredEventData{id=$id, externalStorageId=$externalStorageId, organizationId=$organizationId, type=$type, additionalProperties=$additionalProperties}"
}
